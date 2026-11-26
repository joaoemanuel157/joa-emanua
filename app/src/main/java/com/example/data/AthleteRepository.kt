package com.example.data

import android.content.Context
import com.example.R
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.example.model.AssessmentRecord
import com.example.model.AthleteProfile
import com.example.model.BookmarkItem
import com.example.model.RoutineDayNote
import com.example.model.TrainingLog
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class AthleteRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Usuário precisa estar conectado com Google antes de acessar o Firestore.")
    }

    private fun <T> wrapStreamError(
        flow: Flow<T>,
        operationType: OperationType,
        path: String,
        uid: String
    ): Flow<T> = flow.catch { error ->
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
        throw (firestoreError ?: error)
    }

    fun observeProfile(userId: String): Flow<AthleteProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            wrapStreamError(
                db.collection("users").document(userId)
                    .snapshots()
                    .map { snapshot ->
                        if (snapshot.exists()) {
                            snapshot.toObject(
                                AthleteProfile::class.java,
                                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                            )
                        } else null
                    },
                OperationType.GET,
                path,
                userId
            )
        )
    }

    fun observeTrainingLogs(userId: String): Flow<List<TrainingLog>> = flow {
        val path = "users/$userId/trainingLogs"
        emitAll(
            wrapStreamError(
                db.collection("users").document(userId).collection("trainingLogs")
                    .orderBy("createdAt", Query.Direction.DESCENDING)
                    .snapshots()
                    .map { snapshot ->
                        snapshot.toObjects(
                            TrainingLog::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    },
                OperationType.LIST,
                path,
                userId
            )
        )
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        val path = "users/$userId/bookmarks"
        emitAll(
            wrapStreamError(
                db.collection("users").document(userId).collection("bookmarks")
                    .snapshots()
                    .map { snapshot ->
                        snapshot.toObjects(
                            BookmarkItem::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    },
                OperationType.LIST,
                path,
                userId
            )
        )
    }

    fun observeAssessments(userId: String): Flow<List<AssessmentRecord>> = flow {
        val path = "users/$userId/assessments"
        emitAll(
            wrapStreamError(
                db.collection("users").document(userId).collection("assessments")
                    .orderBy("createdAt", Query.Direction.DESCENDING)
                    .snapshots()
                    .map { snapshot ->
                        snapshot.toObjects(
                            AssessmentRecord::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    },
                OperationType.LIST,
                path,
                userId
            )
        )
    }

    fun observeRoutineDays(userId: String): Flow<List<RoutineDayNote>> = flow {
        val path = "users/$userId/routineTasks"
        emitAll(
            wrapStreamError(
                db.collection("users").document(userId).collection("routineTasks")
                    .snapshots()
                    .map { snapshot ->
                        snapshot.toObjects(
                            RoutineDayNote::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    },
                OperationType.LIST,
                path,
                userId
            )
        )
    }

    suspend fun saveProfile(profile: AthleteProfile): Result<Unit> {
        var docPath = "users/unknown"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (snapshot.exists()) {
                docRef.update(profile.toUpdateMap()).await()
            } else {
                docRef.set(profile.toCreateMap(uid)).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addTrainingLog(log: TrainingLog): Result<Unit> {
        var docPath = "users/unknown/trainingLogs"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("trainingLogs").document()
            docPath = docRef.path
            docRef.set(log.toCreateMap(uid)).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleBookmark(
        contentId: String,
        contentType: String,
        title: String,
        toggleFavorite: Boolean,
        toggleSavedForLater: Boolean
    ): Result<Unit> {
        val safeDocId = contentId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
        var docPath = "users/unknown/bookmarks/$safeDocId"
        return try {
            val uid = requireUserId()
            require(safeDocId.isNotBlank()) { "ID de conteúdo inválido." }
            val docRef = db.collection("users").document(uid)
                .collection("bookmarks").document(safeDocId)
            docPath = docRef.path
            val existing = docRef.get().await()
            if (existing.exists()) {
                val curFav = existing.getBoolean("favorite") ?: false
                val curSaved = existing.getBoolean("savedForLater") ?: false
                val nextFav = if (toggleFavorite) !curFav else curFav
                val nextSaved = if (toggleSavedForLater) !curSaved else curSaved
                if (!nextFav && !nextSaved) {
                    docRef.delete().await()
                } else {
                    docRef.update(
                        mapOf(
                            "title" to title.take(120),
                            "favorite" to nextFav,
                            "savedForLater" to nextSaved,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "contentId" to contentId.take(80),
                        "contentType" to contentType,
                        "title" to title.take(120),
                        "favorite" to toggleFavorite,
                        "savedForLater" to toggleSavedForLater,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addAssessmentRecord(record: AssessmentRecord): Result<Unit> {
        var docPath = "users/unknown/assessments"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("assessments").document()
            docPath = docRef.path
            docRef.set(record.toCreateMap(uid)).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveRoutineDayNote(note: RoutineDayNote): Result<Unit> {
        val safeDayKey = note.dayKey.uppercase().take(3)
        var docPath = "users/unknown/routineTasks/$safeDayKey"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
                .collection("routineTasks").document(safeDayKey)
            docPath = docRef.path
            val existing = docRef.get().await()
            if (existing.exists()) {
                docRef.update(
                    mapOf(
                        "status" to note.status,
                        "customNote" to note.customNote.trim().take(300),
                        "adjustedForRainOrNoField" to note.adjustedForRainOrNoField,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "dayKey" to safeDayKey,
                        "status" to note.status,
                        "customNote" to note.customNote.trim().take(300),
                        "adjustedForRainOrNoField" to note.adjustedForRainOrNoField,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }
}
