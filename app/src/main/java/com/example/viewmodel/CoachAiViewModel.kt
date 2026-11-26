package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AiExplanationDepth
import com.example.data.EliteCoachAiRepository
import com.example.model.AthleteProfile
import com.example.model.ExerciseDetail
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CoachChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val depthLabel: String? = null
)

class CoachAiViewModel(
    private val aiRepository: EliteCoachAiRepository = EliteCoachAiRepository()
) : ViewModel() {

    private val _messages = MutableStateFlow<List<CoachChatMessage>>(
        listOf(
            CoachChatMessage(
                id = "welcome",
                isUser = false,
                text = "Bem-vindo ao Elite Coach AI! Escolha o nível de profundidade (Resumo, Explicação Completa ou Avançada) e pergunte sobre qualquer exercício em 14 seções, monte uma sessão de treino adaptada ao seu espaço ou peça ajuda para organizar sua rotina escolar e esportiva."
            )
        )
    )
    val messages: StateFlow<List<CoachChatMessage>> = _messages.asStateFlow()

    private val _selectedDepth = MutableStateFlow(AiExplanationDepth.COMPLETA)
    val selectedDepth: StateFlow<AiExplanationDepth> = _selectedDepth.asStateFlow()

    private val _isStreaming = MutableStateFlow(false)
    val isStreaming: StateFlow<Boolean> = _isStreaming.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private var activeJob: Job? = null

    fun selectDepth(depth: AiExplanationDepth) {
        _selectedDepth.value = depth
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun askAboutExercise(exercise: ExerciseDetail, profile: AthleteProfile?) {
        val contextSnippet = """
            Exercício: ${exercise.fullName}
            Categoria: ${exercise.category} | Fundamento: ${exercise.fundamental}
            Objetivo principal: ${exercise.primaryObjective}
            Materiais: ${exercise.requiredMaterials} | Sem equipamentos: ${exercise.noEquipmentAlternative}
            Espaço: ${exercise.requiredSpace}
        """.trimIndent()
        sendQuestion(
            question = "Como faço o exercício '${exercise.fullName}' passo a passo? Estruture obrigatoriamente nas 14 seções.",
            profile = profile,
            contextSnippet = contextSnippet
        )
    }

    fun generateWorkoutRequest(focus: String, profile: AthleteProfile?) {
        sendQuestion(
            question = "Monte um treino completo e educativo focado em '$focus', respeitando meu local, materiais disponíveis, aquecimento, parte principal com pausas, erros comuns, volta à calma e registro.",
            profile = profile
        )
    }

    fun generateRoutineRequest(profile: AthleteProfile?) {
        sendQuestion(
            question = "Organize uma rotina semanal equilibrada para mim respeitando escola, sono, descanso obrigatório, hidratação e alternativas para chuva ou dia sem campo.",
            profile = profile
        )
    }

    fun sendQuestion(
        question: String,
        profile: AthleteProfile?,
        contextSnippet: String? = null
    ) {
        val trimmed = question.trim()
        if (trimmed.isBlank()) return

        activeJob?.cancel()
        _errorMessage.value = null

        val depth = _selectedDepth.value
        val userMsg = CoachChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isUser = true,
            text = trimmed,
            depthLabel = depth.label
        )
        val assistantMsgId = "a_${System.currentTimeMillis()}"
        val placeholderAiMsg = CoachChatMessage(
            id = assistantMsgId,
            isUser = false,
            text = "Analisando sua pergunta e preparando orientação...",
            depthLabel = depth.label
        )

        _messages.update { it + userMsg + placeholderAiMsg }
        _isStreaming.value = true

        activeJob = viewModelScope.launch {
            try {
                aiRepository.askCoachStream(
                    question = trimmed,
                    depth = depth,
                    profile = profile,
                    contextSnippet = contextSnippet
                ).collect { partial ->
                    _messages.update { list ->
                        list.map { msg ->
                            if (msg.id == assistantMsgId) msg.copy(text = partial) else msg
                        }
                    }
                }
            } catch (e: Exception) {
                val msgText = e.localizedMessage
                    ?: "Não foi possível obter resposta do Elite Coach AI. Verifique sua conexão e tente novamente."
                _errorMessage.value = msgText
                _messages.update { list ->
                    list.map { msg ->
                        if (msg.id == assistantMsgId) {
                            msg.copy(text = "Erro ao consultar o Elite Coach AI: $msgText")
                        } else msg
                    }
                }
            } finally {
                _isStreaming.value = false
            }
        }
    }

    class Factory(
        private val aiRepository: EliteCoachAiRepository = EliteCoachAiRepository()
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CoachAiViewModel(aiRepository) as T
        }
    }
}
