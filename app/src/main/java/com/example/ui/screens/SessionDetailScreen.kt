package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.ExercisesRepository
import com.example.model.BookmarkItem
import com.example.model.ExerciseDetail
import com.example.model.TrainingSessionDetail
import com.example.ui.components.ActivityLogDialog
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.ExerciseDetailSheet
import com.example.ui.components.LabeledInfoBlock
import com.example.ui.components.MetadataBadge

private val sessionStageTabs = listOf(
    "A. Identificação",
    "B. Preparação",
    "C. Aquecimento",
    "D. Parte Principal",
    "E. Aprendizagem",
    "F. Recuperação",
    "G. Avaliação",
    "H. Continuidade",
    "I. Encerramento"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SessionDetailScreen(
    session: TrainingSessionDetail,
    bookmark: BookmarkItem?,
    bookmarksById: Map<String, BookmarkItem>,
    isSaving: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleSaved: () -> Unit,
    onToggleExerciseBookmark: (ExerciseDetail, Boolean, Boolean) -> Unit,
    onAskAiAboutExercise: (ExerciseDetail) -> Unit,
    onLogSessionCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit,
    onLogExerciseCompletion: (ExerciseDetail, Long, Long, Long, String, String) -> Unit,
    onOpenRelatedSession: (String) -> Unit
) {
    var selectedStage by remember { mutableIntStateOf(0) }
    var inspectExercise by remember(session.id) { mutableStateOf<ExerciseDetail?>(null) }
    var showLogDialog by remember { mutableStateOf(false) }

    if (showLogDialog) {
        ActivityLogDialog(
            title = session.name,
            defaultDurationMinutes = session.estimatedDurationMinutes,
            defaultDifficulty = session.recommendedLevel.name,
            isSaving = isSaving,
            onDismiss = { showLogDialog = false },
            onConfirmSave = { duration, effort, comprehension, difficulty, notes ->
                onLogSessionCompletion(duration, effort, comprehension, difficulty, notes)
                showLogDialog = false
            }
        )
    }

    inspectExercise?.let { ex ->
        ExerciseDetailSheet(
            exercise = ex,
            bookmark = bookmarksById[ex.id],
            isSaving = isSaving,
            onDismiss = { inspectExercise = null },
            onToggleFavorite = { onToggleExerciseBookmark(ex, true, false) },
            onToggleSaved = { onToggleExerciseBookmark(ex, false, true) },
            onAskAi = {
                inspectExercise = null
                onAskAiAboutExercise(it)
            },
            onSelectNextExercise = { nextId ->
                ExercisesRepository.findById(nextId)?.let { inspectExercise = it }
            },
            onLogCompletion = { duration, effort, comprehension, difficulty, notes ->
                onLogExerciseCompletion(ex, duration, effort, comprehension, difficulty, notes)
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(session.internalCode, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("session_back_button")) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (bookmark?.favorite == true) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favoritar treino",
                            tint = if (bookmark?.favorite == true) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = onToggleSaved) {
                        Icon(
                            imageVector = if (bookmark?.savedForLater == true) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Salvar treino",
                            tint = if (bookmark?.savedForLater == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetadataBadge(text = session.equipmentMode.label)
                        MetadataBadge(
                            text = "${session.estimatedDurationMinutes} min",
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(session.name, style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { showLogDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("log_session_button")
                    ) {
                        Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = "Registrar sessão")
                        Text("  Concluir e Registrar Sessão")
                    }
                }
            }

            ScrollableTabRow(
                selectedTabIndex = selectedStage,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                sessionStageTabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedStage == idx,
                        onClick = { selectedStage = idx },
                        text = { Text(label) },
                        modifier = Modifier.testTag("session_stage_tab_$idx")
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxSize()
                ) {
                    when (selectedStage) {
                        0 -> item {
                            EditorialSectionCard(title = "Etapa A — Identificação do Treino (1–10)") {
                                LabeledInfoBlock("1", "Nome do treino", session.name)
                                LabeledInfoBlock("2", "Código interno", session.internalCode)
                                LabeledInfoBlock("3", "Categoria", session.category)
                                LabeledInfoBlock("4", "Objetivo principal", session.primaryObjective)
                                LabeledInfoBlock("5", "Objetivos secundários", session.secondaryObjectives)
                                LabeledInfoBlock("6", "Posição relacionada", session.relatedPosition)
                                LabeledInfoBlock("7", "Nível recomendado", session.recommendedLevel.label)
                                LabeledInfoBlock("8", "Faixa etária adequada", session.ageRange)
                                LabeledInfoBlock("9", "Experiência recomendada", session.recommendedExperience)
                                LabeledInfoBlock("10", "Duração estimada", "${session.estimatedDurationMinutes} minutos")
                            }
                        }

                        1 -> item {
                            EditorialSectionCard(title = "Etapa B — Preparação (11–20)") {
                                LabeledInfoBlock("11", "Descrição geral", session.generalDescription)
                                LabeledInfoBlock("12", "Importância da sessão", session.sessionImportance)
                                LabeledInfoBlock("13", "Fundamentos envolvidos", session.involvedFundamentals)
                                LabeledInfoBlock("14", "Habilidades trabalhadas", session.workedSkills)
                                LabeledInfoBlock("15", "Materiais necessários", session.requiredMaterials)
                                LabeledInfoBlock("16", "Alternativas de materiais", session.materialAlternatives)
                                LabeledInfoBlock("17", "Espaço necessário", session.requiredSpace)
                                LabeledInfoBlock("18", "Organização do espaço", session.spaceOrganization)
                                LabeledInfoBlock("19", "Quantidade de participantes", session.participantsCount)
                                LabeledInfoBlock("20", "Cuidados iniciais", session.initialPrecautions)
                            }
                        }

                        2 -> item {
                            EditorialSectionCard(title = "Etapa C — Aquecimento (21–30)") {
                                LabeledInfoBlock("21", "Objetivo do aquecimento", session.warmupObjective)
                                LabeledInfoBlock("22", "Organização", session.warmupOrganization)
                                LabeledInfoBlock("23", "Primeira atividade", session.warmupActivity1)
                                LabeledInfoBlock("24", "Segunda atividade", session.warmupActivity2)
                                LabeledInfoBlock("25", "Terceira atividade", session.warmupActivity3)
                                LabeledInfoBlock("26", "Instruções de execução", session.warmupInstructions)
                                LabeledInfoBlock("27", "Duração estimada", session.warmupDuration)
                                LabeledInfoBlock("28", "Transição para a parte principal", session.transitionToMain)
                                LabeledInfoBlock("29", "Cuidados", session.warmupPrecautions)
                                LabeledInfoBlock("30", "Como identificar se está preparado", session.readinessCheck)
                            }
                        }

                        3 -> {
                            item {
                                EditorialSectionCard(
                                    title = "Etapa D — Parte Principal (31–50)",
                                    subtitle = "Toque em qualquer exercício para abrir suas 50 partes sem sair da sessão"
                                ) {
                                    SessionExerciseBlock(
                                        numberRange = "31–33",
                                        label = "Primeiro Exercício",
                                        exerciseId = session.mainExercise1Id,
                                        objective = session.mainExercise1Objective,
                                        instructions = session.mainExercise1Instructions,
                                        onInspect = { inspectExercise = it }
                                    )
                                    SessionExerciseBlock(
                                        numberRange = "34–36",
                                        label = "Segundo Exercício",
                                        exerciseId = session.mainExercise2Id,
                                        objective = session.mainExercise2Objective,
                                        instructions = session.mainExercise2Instructions,
                                        onInspect = { inspectExercise = it }
                                    )
                                    SessionExerciseBlock(
                                        numberRange = "37–39",
                                        label = "Terceiro Exercício",
                                        exerciseId = session.mainExercise3Id,
                                        objective = session.mainExercise3Objective,
                                        instructions = session.mainExercise3Instructions,
                                        onInspect = { inspectExercise = it }
                                    )
                                    if (!session.mainExercise4Id.isNullOrBlank()) {
                                        SessionExerciseBlock(
                                            numberRange = "40–42",
                                            label = "Quarto Exercício",
                                            exerciseId = session.mainExercise4Id,
                                            objective = session.mainExercise4Objective.orEmpty(),
                                            instructions = session.mainExercise4Instructions.orEmpty(),
                                            onInspect = { inspectExercise = it }
                                        )
                                    }
                                    LabeledInfoBlock("43", "Ordem das atividades", session.activityOrder)
                                    LabeledInfoBlock("44", "Tempo de cada atividade", session.activityTimings)
                                    LabeledInfoBlock("45", "Pausas", session.pausesGuidance)
                                    LabeledInfoBlock("46", "Progressão", session.progressionGuidance)
                                    LabeledInfoBlock("47", "Variações", session.variationsGuidance)
                                    LabeledInfoBlock("48", "Erros comuns", session.commonSessionErrors)
                                    LabeledInfoBlock("49", "Correções", session.sessionCorrections)
                                    LabeledInfoBlock("50", "Critérios para encerrar uma atividade", session.stopActivityCriteria)
                                }
                            }
                        }

                        4 -> item {
                            EditorialSectionCard(title = "Etapa E — Aprendizagem e Aplicação (51–60)") {
                                LabeledInfoBlock("51", "Fundamento principal aprendido", session.primaryLearnedFundamental)
                                LabeledInfoBlock("52", "Fundamentos secundários", session.secondaryLearnedFundamentals)
                                LabeledInfoBlock("53", "Relação com posição", session.positionRelation)
                                LabeledInfoBlock("54", "Relação com situação de jogo", session.matchSituationRelation)
                                LabeledInfoBlock("55", "Exemplos práticos", session.practicalExamples)
                                LabeledInfoBlock("56", "Foco na tomada de decisão", session.decisionMakingFocus)
                                LabeledInfoBlock("57", "Percepção espacial", session.spatialPerceptionFocus)
                                LabeledInfoBlock("58", "Controle corporal", session.bodyControlFocus)
                                LabeledInfoBlock("59", "Coordenação", session.coordinationFocus)
                                LabeledInfoBlock("60", "Aplicação em jogo reduzido", session.smallSidedApplication)
                            }
                        }

                        5 -> item {
                            EditorialSectionCard(title = "Etapa F — Cuidados e Recuperação (61–70)") {
                                LabeledInfoBlock("61", "Orientações de segurança", session.safetyGuidelines)
                                LabeledInfoBlock("62", "Necessidade de pausas", session.pauseNeeds)
                                LabeledInfoBlock("63", "Hidratação", session.hydrationGuidance)
                                LabeledInfoBlock("64", "Sinais de parada imediata", session.stopSignals)
                                LabeledInfoBlock("65", "Cuidados com o ambiente", session.environmentSafety)
                                LabeledInfoBlock("66", "Desaceleração", session.cooldownGuidance)
                                LabeledInfoBlock("67", "Alongamento/mobilidade leve", session.lightMobility)
                                LabeledInfoBlock("68", "Relaxamento pós-atividade", session.postActivityRelaxation)
                                LabeledInfoBlock("69", "Orientações de recuperação", session.recoveryGuidance)
                                LabeledInfoBlock("70", "Próximo descanso", session.nextRestGuidance)
                            }
                        }

                        6 -> item {
                            EditorialSectionCard(title = "Etapa G — Avaliação do Treino (71–80)") {
                                LabeledInfoBlock("71", "Como registrar conclusão", session.howToRecordCompletion)
                                LabeledInfoBlock("72", "Registrar exercícios concluídos", session.howToRecordExercises)
                                LabeledInfoBlock("73", "Registrar tempo dedicado", session.howToRecordTime)
                                LabeledInfoBlock("74", "Registrar esforço percebido", session.howToRecordEffort)
                                LabeledInfoBlock("75", "Avaliar compreensão", session.howToEvaluateComprehension)
                                LabeledInfoBlock("76", "Identificar dificuldades", session.howToIdentifyDifficulties)
                                LabeledInfoBlock("77", "Registrar observações", session.howToRecordObservations)
                                LabeledInfoBlock("78", "Comparar com sessões anteriores", session.howToCompareSessions)
                                LabeledInfoBlock("79", "Acompanhar evolução", session.howToTrackSessionProgress)
                                LabeledInfoBlock("80", "Quando repetir o conteúdo", session.whenToRepeatContent)
                            }
                        }

                        7 -> item {
                            val compEx = ExercisesRepository.findById(session.complementaryExerciseId)
                            EditorialSectionCard(title = "Etapa H — Continuidade (81–90)") {
                                LabeledInfoBlock("81", "Exercício complementar", compEx?.fullName ?: session.complementaryExerciseId)
                                if (compEx != null) {
                                    OutlinedButton(
                                        onClick = { inspectExercise = compEx },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Abrir Exercício Complementar no Sheet")
                                    }
                                }
                                LabeledInfoBlock("82", "Treino relacionado", session.relatedSessionId)
                                OutlinedButton(
                                    onClick = { onOpenRelatedSession(session.relatedSessionId) },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Ir para Sessão Relacionada")
                                }
                                LabeledInfoBlock("83", "Próximo fundamento recomendado", session.nextRecommendedFundamental)
                                LabeledInfoBlock("84", "Sugestão de aprendizagem", session.learningSuggestion)
                                LabeledInfoBlock("85", "Alternativa mais simples", session.simplerAlternative)
                                LabeledInfoBlock("86", "Alternativa mais complexa", session.moreComplexAlternative)
                                LabeledInfoBlock("87", "Adaptação para pouco espaço", session.smallSpaceAdaptation)
                                LabeledInfoBlock("88", "Adaptação sem equipamentos", session.noEquipmentAdaptation)
                                LabeledInfoBlock("89", "Relação com próxima sessão", session.relationToNextSession)
                                LabeledInfoBlock("90", "Recomendação de continuidade", session.continuityRecommendation)
                            }
                        }

                        8 -> item {
                            EditorialSectionCard(title = "Etapa I — Encerramento (91–100)") {
                                LabeledInfoBlock("91", "Resumo da sessão", session.sessionSummary)
                                LabeledInfoBlock("92", "Principais aprendizados", session.mainLearnings)
                                LabeledInfoBlock("93", "Fundamento prioritário", session.priorityFundamental)
                                LabeledInfoBlock("94", "Dificuldade esperada", session.expectedDifficultyNote)
                                LabeledInfoBlock("95", "Ponto de atenção", session.attentionPoint)
                                LabeledInfoBlock("96", "Meta de aprendizagem", session.learningGoal)
                                LabeledInfoBlock("97", "Próxima atividade recomendada", session.nextActivityTitle)
                                LabeledInfoBlock("98", "Registro no histórico", session.historyLogNote)
                                LabeledInfoBlock("99", "Atualização do progresso", session.dashboardUpdateNote)
                                LabeledInfoBlock("100", "Confirmação de conclusão", session.completionConfirmationPrompt)
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { showLogDialog = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Confirmar Conclusão da Sessão")
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(20.dp)) }
                }
            }
        }
    }
}

@Composable
private fun SessionExerciseBlock(
    numberRange: String,
    label: String,
    exerciseId: String,
    objective: String,
    instructions: String,
    onInspect: (ExerciseDetail) -> Unit
) {
    val exercise = remember(exerciseId) { ExercisesRepository.findById(exerciseId) }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "$numberRange • $label",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = exercise?.fullName ?: exerciseId,
                style = MaterialTheme.typography.titleSmall
            )
            Text(text = "Objetivo: $objective", style = MaterialTheme.typography.bodySmall)
            Text(text = "Execução: $instructions", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (exercise != null) {
                OutlinedButton(
                    onClick = { onInspect(exercise) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .testTag("inspect_session_exercise_${exercise.id}")
                ) {
                    Text("Ver Guia Completo (50 Partes + Diagrama)")
                }
            }
        }
    }
}
