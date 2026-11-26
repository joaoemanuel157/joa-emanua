package com.example.model

enum class EquipmentMode(val label: String) {
    SEM_EQUIPAMENTOS("Sem Equipamentos"),
    SEM_BOLA("Sem Bola"),
    COM_EQUIPAMENTOS("Com Equipamentos")
}

enum class DifficultyTier(val label: String) {
    INICIAL("Inicial"),
    INTERMEDIARIO("Intermediário"),
    AVANCADO("Avançado")
}

enum class TrainingLocation(val label: String) {
    CASA("Em casa"),
    QUINTAL("Quintal"),
    QUADRA("Quadra"),
    CAMPO("Campo")
}

enum class PlayerPosition(val code: String, val displayName: String) {
    GOLEIRO("GOLEIRO", "Goleiro"),
    ZAGUEIRO("ZAGUEIRO", "Zagueiro"),
    LATERAL("LATERAL", "Lateral"),
    VOLANTE("VOLANTE", "Volante"),
    MEIA("MEIA", "Meia"),
    PONTA("PONTA", "Ponta"),
    ATACANTE("ATACANTE", "Atacante")
}

data class DiagramMarker(
    val id: String,
    val label: String,
    val x: Float, // 0f..1f
    val y: Float, // 0f..1f
    val kind: MarkerKind
)

enum class MarkerKind {
    PLAYER_PRIMARY,
    PLAYER_SUPPORT,
    DEFENDER,
    CONE,
    GOAL,
    WALL
}

data class DiagramStep(
    val stepTitle: String,
    val ballStartX: Float,
    val ballStartY: Float,
    val ballEndX: Float,
    val ballEndY: Float,
    val playerMoveFromX: Float? = null,
    val playerMoveFromY: Float? = null,
    val playerMoveToX: Float? = null,
    val playerMoveToY: Float? = null,
    val caption: String
)

data class TacticalDiagramSpec(
    val title: String,
    val pitchMode: String = "HALF_PITCH",
    val markers: List<DiagramMarker>,
    val steps: List<DiagramStep>
)

// 50-Part Complete Exercise Model (Requirement 2 & 13)
data class ExerciseDetail(
    val id: String,
    // 1-11: Identificação & Entendimento
    val fullName: String,                   // 1. Nome completo
    val category: String,                   // 2. Categoria
    val fundamental: String,                // 3. Fundamento trabalhado
    val primaryObjective: String,           // 4. Objetivo principal
    val secondaryObjectives: List<String>,  // 5. Objetivos secundários
    val generalExplanation: String,         // 6. Explicação geral
    val footballImportance: String,         // 7. Importância para o futebol
    val realGameRelation: String,           // 8. Relação com situações reais de jogo
    val targetPositions: List<String>,      // 9. Posições que podem se beneficiar
    val recommendedLevel: DifficultyTier,   // 10. Nível recomendado
    val prerequisites: String,              // 11. Conhecimentos necessários antes de começar
    // 12-20: Preparação
    val requiredMaterials: String,          // 12. Materiais necessários
    val noEquipmentAlternative: String,     // 13. Alternativa sem equipamentos
    val requiredSpace: String,              // 14. Espaço necessário
    val environmentPrep: String,            // 15. Preparação do ambiente
    val initialOrganization: String,        // 16. Organização inicial
    val initialBodyPosition: String,        // 17. Posição inicial do corpo
    val footPlacement: String,              // 18. Posicionamento dos pés
    val ballPlacement: String,              // 19. Posicionamento da bola
    val gazeOrientation: String,            // 20. Orientação do olhar
    // 21-32: Execução & Carga
    val step1: String,                      // 21. Primeira etapa da execução
    val step2: String,                      // 22. Segunda etapa da execução
    val step3: String,                      // 23. Terceira etapa da execução
    val step4: String,                      // 24. Quarta etapa da execução
    val step5: String,                      // 25. Quinta etapa da execução
    val movementContinuation: String,       // 26. Continuação do movimento
    val activityCompletion: String,         // 27. Finalização da atividade
    val estimatedMinutes: Int,              // 28. Tempo estimado
    val recommendedReps: String,            // 29. Quantidade recomendada de repetições
    val intervalsAndPauses: String,         // 30. Intervalos e pausas
    val executionRhythm: String,            // 31. Ritmo de execução
    val safetyPrecautions: String,          // 32. Cuidados durante a atividade
    // 33-36: Correções & Dicas
    val commonErrors: List<String>,         // 33. Erros mais comuns
    val howToIdentifyErrors: List<String>,  // 34. Como identificar cada erro
    val howToCorrectErrors: List<String>,   // 35. Como corrigir cada erro
    val technicalTips: List<String>,        // 36. Dicas técnicas
    // 37-41: Variações
    val beginnerVariation: String,          // 37. Variação para iniciantes
    val intermediateVariation: String,      // 38. Variação intermediária
    val advancedVariation: String,          // 39. Variação avançada
    val smallSpaceAlternative: String,      // 40. Alternativa para espaços pequenos
    val largeSpaceAlternative: String,      // 41. Alternativa para espaços maiores
    // 42-43: Aplicação em Jogo
    val matchApplication: String,           // 42. Aplicação durante uma partida
    val gameSituationExample: String,       // 43. Exemplo de situação de jogo
    // 44-50: Avaliação, Registro & Continuidade
    val selfEvaluationGuide: String,        // 44. Como avaliar a própria execução
    val whatToObserve: String,              // 45. O que observar durante a atividade
    val howToRecord: String,                // 46. Como registrar o exercício
    val howToTrackProgress: String,         // 47. Como acompanhar o aprendizado
    val nextRecommendedExerciseId: String,  // 48. Próximo exercício recomendado
    val keyTakeawaysSummary: String,        // 49. Resumo dos principais ensinamentos
    val completionChecklist: List<String>,  // 50. Checklist de conclusão
    // Metadata & Visuals
    val equipmentMode: EquipmentMode,
    val supportedLocations: List<TrainingLocation>,
    val canDoWithoutBall: Boolean,
    val diagram: TacticalDiagramSpec
)

// 100-Point Training Session Model (Requirement 3 & 14)
data class TrainingSessionDetail(
    val id: String,
    // A. Identificação (1-10)
    val name: String,
    val internalCode: String,
    val category: String,
    val primaryObjective: String,
    val secondaryObjectives: String,
    val relatedPosition: String,
    val recommendedLevel: DifficultyTier,
    val ageRange: String,
    val recommendedExperience: String,
    val estimatedDurationMinutes: Int,
    // B. Preparação (11-20)
    val generalDescription: String,
    val sessionImportance: String,
    val involvedFundamentals: String,
    val workedSkills: String,
    val requiredMaterials: String,
    val materialAlternatives: String,
    val requiredSpace: String,
    val spaceOrganization: String,
    val participantsCount: String,
    val initialPrecautions: String,
    // C. Aquecimento (21-30)
    val warmupObjective: String,
    val warmupOrganization: String,
    val warmupActivity1: String,
    val warmupActivity2: String,
    val warmupActivity3: String,
    val warmupInstructions: String,
    val warmupDuration: String,
    val transitionToMain: String,
    val warmupPrecautions: String,
    val readinessCheck: String,
    // D. Parte Principal (31-50)
    val mainExercise1Id: String,
    val mainExercise1Objective: String,
    val mainExercise1Instructions: String,
    val mainExercise2Id: String,
    val mainExercise2Objective: String,
    val mainExercise2Instructions: String,
    val mainExercise3Id: String,
    val mainExercise3Objective: String,
    val mainExercise3Instructions: String,
    val mainExercise4Id: String?,
    val mainExercise4Objective: String?,
    val mainExercise4Instructions: String?,
    val activityOrder: String,
    val activityTimings: String,
    val pausesGuidance: String,
    val progressionGuidance: String,
    val variationsGuidance: String,
    val commonSessionErrors: String,
    val sessionCorrections: String,
    val stopActivityCriteria: String,
    // E. Aprendizagem e Aplicação (51-60)
    val primaryLearnedFundamental: String,
    val secondaryLearnedFundamentals: String,
    val positionRelation: String,
    val matchSituationRelation: String,
    val practicalExamples: String,
    val decisionMakingFocus: String,
    val spatialPerceptionFocus: String,
    val bodyControlFocus: String,
    val coordinationFocus: String,
    val smallSidedApplication: String,
    // F. Cuidados e Recuperação (61-70)
    val safetyGuidelines: String,
    val pauseNeeds: String,
    val hydrationGuidance: String,
    val stopSignals: String,
    val environmentSafety: String,
    val cooldownGuidance: String,
    val lightMobility: String,
    val postActivityRelaxation: String,
    val recoveryGuidance: String,
    val nextRestGuidance: String,
    // G. Avaliação do Treino (71-80)
    val howToRecordCompletion: String,
    val howToRecordExercises: String,
    val howToRecordTime: String,
    val howToRecordEffort: String,
    val howToEvaluateComprehension: String,
    val howToIdentifyDifficulties: String,
    val howToRecordObservations: String,
    val howToCompareSessions: String,
    val howToTrackSessionProgress: String,
    val whenToRepeatContent: String,
    // H. Continuidade (81-90)
    val complementaryExerciseId: String,
    val relatedSessionId: String,
    val nextRecommendedFundamental: String,
    val learningSuggestion: String,
    val simplerAlternative: String,
    val moreComplexAlternative: String,
    val smallSpaceAdaptation: String,
    val noEquipmentAdaptation: String,
    val relationToNextSession: String,
    val continuityRecommendation: String,
    // I. Encerramento (91-100)
    val sessionSummary: String,
    val mainLearnings: String,
    val priorityFundamental: String,
    val expectedDifficultyNote: String,
    val attentionPoint: String,
    val learningGoal: String,
    val nextActivityTitle: String,
    val historyLogNote: String,
    val dashboardUpdateNote: String,
    val completionConfirmationPrompt: String,
    // Filter metadata
    val equipmentMode: EquipmentMode
)

data class PositionPlan(
    val position: PlayerPosition,
    val presentation: String,
    val fieldFunctions: String,
    val responsibilities: String,
    val keyFundamentals: List<String>,
    val technicalSkills: String,
    val tacticalKnowledge: String,
    val offBallMovement: String,
    val positioning: String,
    val decisionMaking: String,
    val commonErrors: List<String>,
    val howToLearnRole: String,
    val recommendedExerciseIds: List<String>,
    val weeklyTrainingFocus: String,
    val gameSituations: String,
    val educationalEvaluations: String,
    val evolutionPlan: String
)

data class CourseQuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class CourseLesson(
    val title: String,
    val levelLabel: String,
    val explanation: String,
    val realGameExample: String,
    val practicalActivity: String
)

data class CourseModule(
    val id: String,
    val number: Int,
    val title: String,
    val presentation: String,
    val objectives: List<String>,
    val topics: List<String>,
    val lessons: List<CourseLesson>,
    val reviewSummary: String,
    val quiz: List<CourseQuizQuestion>,
    val practicalChallenge: String,
    val linkedExerciseIds: List<String>
)

data class AssessmentGuide(
    val id: String,
    val name: String,
    val objective: String,
    val analyzedFundamental: String,
    val description: String,
    val materials: String,
    val preparation: String,
    val instructions: String,
    val steps: List<String>,
    val precautions: String,
    val observationCriteria: List<String>,
    val recordingFormat: String,
    val interpretation: String,
    val limitations: String,
    val historyNote: String,
    val educationalSuggestions: String,
    val supportedModes: List<String>
)

data class EnglishFootballLesson(
    val id: String,
    val number: Int,
    val titlePt: String,
    val titleEn: String,
    val category: String,
    val objective: String,
    val keyTerms: List<Triple<String, String, String>>, // Term, Pronunciation hint, PT explanation
    val pitchDialogue: String,
    val tacticalContext: String,
    val practicalExercise: String,
    val quiz: CourseQuizQuestion
)

data class WeeklyRoutineDay(
    val dayKey: String,
    val dayName: String,
    val suggestedWindow: String,
    val focusTitle: String,
    val estimatedMinutes: Int,
    val scheduledTraining: String,
    val schoolAndCommitments: String,
    val restAndRecovery: String,
    val nutritionAndHydration: String,
    val sleepTarget: String,
    val preTrainingPrep: String,
    val materialsOrg: String,
    val freeTimeNote: String,
    val alternativeActivity: String,
    val busyDayAdjustment: String,
    val noFieldAdjustment: String,
    val rainAdjustment: String,
    val missedSessionReorg: String,
    val isRestDay: Boolean
)

data class WeeklyRoutinePlan(
    val id: String,
    val title: String,
    val targetProfile: String,
    val objective: String,
    val daysOrganizationSummary: String,
    val hydrationRule: String,
    val balancedNutritionRule: String,
    val sleepRule: String,
    val days: List<WeeklyRoutineDay>
)

data class ExerciseQualityAudit(
    val exerciseId: String,
    val exerciseName: String,
    val hasObjective: Boolean,
    val hasMaterials: Boolean,
    val hasExecution: Boolean,
    val hasErrors: Boolean,
    val hasCorrections: Boolean,
    val hasVariations: Boolean,
    val hasPrecautions: Boolean,
    val hasGameApplication: Boolean,
    val hasRecordingEnabled: Boolean
) {
    val passedChecks: Int
        get() = listOf(
            hasObjective, hasMaterials, hasExecution, hasErrors,
            hasCorrections, hasVariations, hasPrecautions,
            hasGameApplication, hasRecordingEnabled
        ).count { it }
    val isComplete: Boolean get() = passedChecks == 9
}

object ContentQualityAuditor {
    fun audit(ex: ExerciseDetail): ExerciseQualityAudit {
        return ExerciseQualityAudit(
            exerciseId = ex.id,
            exerciseName = ex.fullName,
            hasObjective = ex.primaryObjective.isNotBlank() && ex.secondaryObjectives.isNotEmpty(),
            hasMaterials = ex.requiredMaterials.isNotBlank() && ex.noEquipmentAlternative.isNotBlank(),
            hasExecution = ex.step1.isNotBlank() && ex.step2.isNotBlank() && ex.step3.isNotBlank() && ex.step4.isNotBlank() && ex.step5.isNotBlank(),
            hasErrors = ex.commonErrors.isNotEmpty() && ex.howToIdentifyErrors.isNotEmpty(),
            hasCorrections = ex.howToCorrectErrors.isNotEmpty() && ex.technicalTips.isNotEmpty(),
            hasVariations = ex.beginnerVariation.isNotBlank() && ex.intermediateVariation.isNotBlank() && ex.advancedVariation.isNotBlank(),
            hasPrecautions = ex.safetyPrecautions.isNotBlank(),
            hasGameApplication = ex.matchApplication.isNotBlank() && ex.gameSituationExample.isNotBlank(),
            hasRecordingEnabled = ex.howToRecord.isNotBlank() && ex.completionChecklist.isNotEmpty()
        )
    }
}
