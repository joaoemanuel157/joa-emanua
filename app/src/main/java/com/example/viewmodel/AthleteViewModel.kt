package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AthleteRepository
import com.example.model.AssessmentRecord
import com.example.model.AthleteProfile
import com.example.model.BookmarkItem
import com.example.model.RoutineDayNote
import com.example.model.TrainingLog
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String, val isRecoverable: Boolean = true) : UiState<Nothing>
}

class AthleteViewModel(
    private val repository: AthleteRepository,
    val userId: String
) : ViewModel() {

    private fun <T> Flow<T>.toUiStateFlow(): StateFlow<UiState<T>> {
        return map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val msg = when {
                    firestoreError?.code == FirebaseFirestoreException.Code.PERMISSION_DENIED ->
                        "Permissão negada ao acessar seus dados. Verifique se sua conta Google está conectada."
                    firestoreError != null ->
                        firestoreError.localizedMessage ?: "Erro ao sincronizar dados com a nuvem."
                    else ->
                        error.localizedMessage ?: "Erro inesperado ao carregar dados."
                }
                emit(UiState.Error(msg, isRecoverable = true))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000L),
                initialValue = UiState.Loading
            )
    }

    val profileState: StateFlow<UiState<AthleteProfile?>> =
        repository.observeProfile(userId).toUiStateFlow()

    val trainingLogsState: StateFlow<UiState<List<TrainingLog>>> =
        repository.observeTrainingLogs(userId).toUiStateFlow()

    val bookmarksState: StateFlow<UiState<List<BookmarkItem>>> =
        repository.observeBookmarks(userId).toUiStateFlow()

    val assessmentsState: StateFlow<UiState<List<AssessmentRecord>>> =
        repository.observeAssessments(userId).toUiStateFlow()

    val routineDaysState: StateFlow<UiState<List<RoutineDayNote>>> =
        repository.observeRoutineDays(userId).toUiStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun saveProfile(profile: AthleteProfile, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            _isSaving.value = true
            val result = repository.saveProfile(profile)
            _isSaving.value = false
            result.onSuccess {
                _statusMessage.value = "Perfil e rotina personalizada salvos na nuvem."
                onDone()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Não foi possível salvar seu perfil."
            }
        }
    }

    fun logTrainingCompletion(
        itemId: String,
        itemType: String,
        title: String,
        fundamental: String,
        durationMinutes: Long,
        perceivedEffort: Long,
        comprehensionRating: Long,
        difficultyLevel: String,
        notes: String,
        onDone: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _isSaving.value = true
            val log = TrainingLog(
                itemId = itemId,
                itemType = itemType,
                title = title,
                fundamental = fundamental,
                durationMinutes = durationMinutes,
                perceivedEffort = perceivedEffort,
                comprehensionRating = comprehensionRating,
                difficultyLevel = difficultyLevel,
                notes = notes
            )
            val result = repository.addTrainingLog(log)
            _isSaving.value = false
            result.onSuccess {
                _statusMessage.value = "Atividade registrada no seu histórico real!"
                onDone()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Falha ao salvar registro de atividade."
            }
        }
    }

    fun toggleBookmark(
        contentId: String,
        contentType: String,
        title: String,
        toggleFavorite: Boolean,
        toggleSavedForLater: Boolean
    ) {
        viewModelScope.launch {
            val result = repository.toggleBookmark(
                contentId = contentId,
                contentType = contentType,
                title = title,
                toggleFavorite = toggleFavorite,
                toggleSavedForLater = toggleSavedForLater
            )
            result.onSuccess {
                _statusMessage.value = if (toggleFavorite) {
                    "Lista de favoritos atualizada."
                } else {
                    "Lista 'Salvar para depois' atualizada."
                }
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Erro ao atualizar marcador."
            }
        }
    }

    fun saveAssessmentRecord(
        assessmentId: String,
        assessmentTitle: String,
        evaluationMode: String,
        fundamental: String,
        scoreLabel: String,
        observations: String,
        nextStep: String,
        onDone: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _isSaving.value = true
            val record = AssessmentRecord(
                assessmentId = assessmentId,
                assessmentTitle = assessmentTitle,
                evaluationMode = evaluationMode,
                fundamental = fundamental,
                scoreLabel = scoreLabel,
                observations = observations,
                nextStep = nextStep
            )
            val result = repository.addAssessmentRecord(record)
            _isSaving.value = false
            result.onSuccess {
                _statusMessage.value = "Registro de avaliação salvo no histórico."
                onDone()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Não foi possível salvar a avaliação."
            }
        }
    }

    fun saveRoutineDayNote(
        dayKey: String,
        status: String,
        customNote: String,
        adjustedForRainOrNoField: Boolean,
        onDone: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _isSaving.value = true
            val result = repository.saveRoutineDayNote(
                RoutineDayNote(
                    dayKey = dayKey,
                    status = status,
                    customNote = customNote,
                    adjustedForRainOrNoField = adjustedForRainOrNoField
                )
            )
            _isSaving.value = false
            result.onSuccess {
                _statusMessage.value = "Dia $dayKey atualizado na sua rotina."
                onDone()
            }.onFailure { err ->
                _statusMessage.value = err.localizedMessage ?: "Falha ao atualizar dia da rotina."
            }
        }
    }

    class Factory(
        private val repository: AthleteRepository,
        private val userId: String
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AthleteViewModel(repository, userId) as T
        }
    }
}
