package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class AthleteProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val age: Long = 15L,
    val experienceLevel: String = "INTERMEDIARIO",
    val primaryPosition: String = "MEIA",
    val trainingDays: List<String> = listOf("SEG", "QUA", "SEX"),
    val preferredTime: String = "17:30 - 19:00",
    val schoolSchedule: String = "Manhã (07:30 - 12:30)",
    val otherCommitments: String = "",
    val availableLocation: String = "CAMPO",
    val commuteMinutes: Long = 15L,
    val hasBall: Boolean = true,
    val hasEquipment: Boolean = false,
    val mainGoal: String = "Evoluir controle orientado, passe e leitura de jogo",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toCreateMap(uid: String): Map<String, Any> {
        val raw = mutableMapOf<String, Any?>(
            "userId" to uid,
            "displayName" to displayName.trim().take(80).ifBlank { "Atleta" },
            "age" to age.coerceIn(6L, 65L),
            "experienceLevel" to experienceLevel,
            "primaryPosition" to primaryPosition,
            "trainingDays" to trainingDays.take(7),
            "preferredTime" to preferredTime.trim().take(40).ifBlank { "17:30 - 19:00" },
            "schoolSchedule" to schoolSchedule.trim().take(80),
            "otherCommitments" to otherCommitments.trim().take(120),
            "availableLocation" to availableLocation,
            "commuteMinutes" to commuteMinutes.coerceIn(0L, 180L),
            "hasBall" to hasBall,
            "hasEquipment" to hasEquipment,
            "mainGoal" to mainGoal.trim().take(120).ifBlank { "Desenvolvimento técnico" },
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
        @Suppress("UNCHECKED_CAST")
        return raw.filterValues { it != null } as Map<String, Any>
    }

    fun toUpdateMap(): Map<String, Any> {
        return mapOf(
            "displayName" to displayName.trim().take(80).ifBlank { "Atleta" },
            "age" to age.coerceIn(6L, 65L),
            "experienceLevel" to experienceLevel,
            "primaryPosition" to primaryPosition,
            "trainingDays" to trainingDays.take(7),
            "preferredTime" to preferredTime.trim().take(40).ifBlank { "17:30 - 19:00" },
            "schoolSchedule" to schoolSchedule.trim().take(80),
            "otherCommitments" to otherCommitments.trim().take(120),
            "availableLocation" to availableLocation,
            "commuteMinutes" to commuteMinutes.coerceIn(0L, 180L),
            "hasBall" to hasBall,
            "hasEquipment" to hasEquipment,
            "mainGoal" to mainGoal.trim().take(120).ifBlank { "Desenvolvimento técnico" },
            "updatedAt" to FieldValue.serverTimestamp()
        )
    }
}

@Keep
@IgnoreExtraProperties
data class TrainingLog(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = "EXERCISE",
    val title: String = "",
    val fundamental: String = "",
    val durationMinutes: Long = 15L,
    val perceivedEffort: Long = 5L,
    val comprehensionRating: Long = 4L,
    val difficultyLevel: String = "INICIAL",
    val notes: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toCreateMap(uid: String): Map<String, Any> = mapOf(
        "userId" to uid,
        "itemId" to itemId.take(80),
        "itemType" to itemType,
        "title" to title.take(120),
        "fundamental" to fundamental.take(60),
        "durationMinutes" to durationMinutes.coerceIn(1L, 240L),
        "perceivedEffort" to perceivedEffort.coerceIn(1L, 10L),
        "comprehensionRating" to comprehensionRating.coerceIn(1L, 5L),
        "difficultyLevel" to difficultyLevel,
        "notes" to notes.trim().take(500),
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp()
    )
}

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val contentId: String = "",
    val contentType: String = "EXERCISE",
    val title: String = "",
    val favorite: Boolean = false,
    val savedForLater: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AssessmentRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val assessmentId: String = "",
    val assessmentTitle: String = "",
    val evaluationMode: String = "AUTOAVALIACAO",
    val fundamental: String = "",
    val scoreLabel: String = "",
    val observations: String = "",
    val nextStep: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toCreateMap(uid: String): Map<String, Any> = mapOf(
        "userId" to uid,
        "assessmentId" to assessmentId.take(80),
        "assessmentTitle" to assessmentTitle.take(120),
        "evaluationMode" to evaluationMode,
        "fundamental" to fundamental.take(60),
        "scoreLabel" to scoreLabel.take(60),
        "observations" to observations.trim().take(600),
        "nextStep" to nextStep.trim().take(200),
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp()
    )
}

@Keep
@IgnoreExtraProperties
data class RoutineDayNote(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dayKey: String = "SEG",
    val status: String = "PLANEJADO",
    val customNote: String = "",
    val adjustedForRainOrNoField: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
