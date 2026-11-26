package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.ExercisesRepository
import com.example.model.BookmarkItem
import com.example.model.ExerciseDetail
import kotlinx.coroutines.launch

private val exerciseSectionLabels = listOf(
    "Diagrama",
    "1-11 Entenda",
    "12-20 Preparação",
    "21-32 Execução",
    "33-36 Correções",
    "37-41 Variações",
    "42-43 Em Jogo",
    "44-50 Avaliação"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailScreen(
    exercise: ExerciseDetail,
    bookmark: BookmarkItem?,
    isSaving: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleSaved: () -> Unit,
    onAskAi: (ExerciseDetail) -> Unit,
    onSelectNextExercise: (String) -> Unit,
    onLogCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = exercise.category,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("exercise_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.testTag("exercise_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (bookmark?.favorite == true) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favoritar exercício",
                            tint = if (bookmark?.favorite == true) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onToggleSaved,
                        modifier = Modifier.testTag("exercise_save_button")
                    ) {
                        Icon(
                            imageVector = if (bookmark?.savedForLater == true) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Salvar exercício para depois",
                            tint = if (bookmark?.savedForLater == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        ExerciseDetailContent(
            exercise = exercise,
            bookmark = bookmark,
            isSaving = isSaving,
            onToggleFavorite = onToggleFavorite,
            onToggleSaved = onToggleSaved,
            onAskAi = onAskAi,
            onSelectNextExercise = onSelectNextExercise,
            onLogCompletion = onLogCompletion,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailSheet(
    exercise: ExerciseDetail,
    bookmark: BookmarkItem?,
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleSaved: () -> Unit,
    onAskAi: (ExerciseDetail) -> Unit,
    onSelectNextExercise: (String) -> Unit,
    onLogCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit
) {
    BackHandler(onBack = onDismiss)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ficha Completa do Exercício (50 Partes)",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_exercise_sheet_button")
                ) {
                    Text("Voltar ao Treino")
                }
            }
            ExerciseDetailContent(
                exercise = exercise,
                bookmark = bookmark,
                isSaving = isSaving,
                onToggleFavorite = onToggleFavorite,
                onToggleSaved = onToggleSaved,
                onAskAi = onAskAi,
                onSelectNextExercise = onSelectNextExercise,
                onLogCompletion = onLogCompletion,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExerciseDetailContent(
    exercise: ExerciseDetail,
    bookmark: BookmarkItem?,
    isSaving: Boolean,
    onToggleFavorite: () -> Unit,
    onToggleSaved: () -> Unit,
    onAskAi: (ExerciseDetail) -> Unit,
    onSelectNextExercise: (String) -> Unit,
    onLogCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var showLogDialog by remember { mutableStateOf(false) }
    val checklistStates = remember(exercise.id) {
        mutableStateListOf<Boolean>().apply {
            repeat(exercise.completionChecklist.size) { add(false) }
        }
    }

    if (showLogDialog) {
        ActivityLogDialog(
            title = exercise.fullName,
            defaultDurationMinutes = exercise.estimatedMinutes,
            defaultDifficulty = exercise.recommendedLevel.name,
            isSaving = isSaving,
            onDismiss = { showLogDialog = false },
            onConfirmSave = { duration, effort, comprehension, difficulty, notes ->
                onLogCompletion(duration, effort, comprehension, difficulty, notes)
                showLogDialog = false
            }
        )
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Horizontal section index
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp)
        ) {
            itemsIndexed(exerciseSectionLabels) { index, label ->
                FilterChip(
                    selected = false,
                    onClick = {
                        // Index + 1 because index 0 in LazyColumn is the hero summary header
                        scope.launch { listState.animateScrollToItem(index + 1) }
                    },
                    label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("exercise_jump_chip_$index")
                )
            }
        }

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize()
        ) {
            // Item 0: Editorial Hero Header
            item {
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            MetadataBadge(text = exercise.equipmentMode.label)
                            MetadataBadge(
                                text = exercise.recommendedLevel.label,
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            MetadataBadge(
                                text = "${exercise.estimatedMinutes} min",
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            if (exercise.canDoWithoutBall) {
                                MetadataBadge(
                                    text = "Possível sem bola",
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "1. ${exercise.fullName}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "2. Categoria: ${exercise.category} • 3. Fundamento: ${exercise.fundamental}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { showLogDialog = true },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("log_exercise_completion_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Registrar exercício",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Registrar Treino")
                            }
                            OutlinedButton(
                                onClick = { onAskAi(exercise) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("ask_ai_about_exercise_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = "Perguntar ao Elite Coach AI",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Elite Coach AI")
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = onToggleFavorite,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (bookmark?.favorite == true) "Nos Favoritos" else "Favoritar")
                            }
                            OutlinedButton(
                                onClick = onToggleSaved,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (bookmark?.savedForLater == true) "Salvo p/ Depois" else "Salvar p/ Depois")
                            }
                        }
                    }
                }
            }

            // Item 1: Interactive Tactical Diagram
            item {
                TacticalDiagramCanvas(diagram = exercise.diagram)
            }

            // Item 2: Sections 4–11 (Entendimento)
            item {
                EditorialSectionCard(
                    title = "Entenda o Exercício (Itens 4–11)",
                    subtitle = "O que você desenvolve e por que isso importa em jogo"
                ) {
                    LabeledInfoBlock("4", "Objetivo principal", exercise.primaryObjective)
                    LabeledInfoBlock("5", "Objetivos secundários", exercise.secondaryObjectives.joinToString("\n• ", prefix = "• "))
                    LabeledInfoBlock("6", "Explicação geral", exercise.generalExplanation)
                    LabeledInfoBlock("7", "Importância para o futebol", exercise.footballImportance)
                    LabeledInfoBlock("8", "Relação com situações reais de jogo", exercise.realGameRelation)
                    LabeledInfoBlock("9", "Posições que podem se beneficiar", exercise.targetPositions.joinToString(", "))
                    LabeledInfoBlock("10", "Nível recomendado", exercise.recommendedLevel.label)
                    LabeledInfoBlock("11", "Conhecimentos necessários antes de começar", exercise.prerequisites)
                }
            }

            // Item 3: Sections 12–20 (Preparação)
            item {
                EditorialSectionCard(
                    title = "Preparação e Postura Inicial (Itens 12–20)",
                    subtitle = "Espaço, materiais, alternativa acessível e alinhamento corporal"
                ) {
                    LabeledInfoBlock("12", "Materiais necessários", exercise.requiredMaterials)
                    LabeledInfoBlock("13", "Alternativa sem equipamentos", exercise.noEquipmentAlternative)
                    LabeledInfoBlock("14", "Espaço necessário", exercise.requiredSpace)
                    LabeledInfoBlock("15", "Preparação do ambiente", exercise.environmentPrep)
                    LabeledInfoBlock("16", "Organização inicial", exercise.initialOrganization)
                    LabeledInfoBlock("17", "Posição inicial do corpo", exercise.initialBodyPosition)
                    LabeledInfoBlock("18", "Posicionamento dos pés", exercise.footPlacement)
                    LabeledInfoBlock("19", "Posicionamento da bola", exercise.ballPlacement)
                    LabeledInfoBlock("20", "Orientação do olhar", exercise.gazeOrientation)
                }
            }

            // Item 4: Sections 21–32 (Execução)
            item {
                EditorialSectionCard(
                    title = "Execução Passo a Passo e Segurança (Itens 21–32)",
                    subtitle = "Etapas práticas, ritmo, pausas e cuidados"
                ) {
                    LabeledInfoBlock("21", "Primeira etapa da execução", exercise.step1)
                    LabeledInfoBlock("22", "Segunda etapa da execução", exercise.step2)
                    LabeledInfoBlock("23", "Terceira etapa da execução", exercise.step3)
                    LabeledInfoBlock("24", "Quarta etapa da execução", exercise.step4)
                    LabeledInfoBlock("25", "Quinta etapa da execução", exercise.step5)
                    LabeledInfoBlock("26", "Continuação do movimento", exercise.movementContinuation)
                    LabeledInfoBlock("27", "Finalização da atividade", exercise.activityCompletion)
                    LabeledInfoBlock("28", "Tempo estimado", "${exercise.estimatedMinutes} minutos")
                    LabeledInfoBlock("29", "Quantidade recomendada de repetições", exercise.recommendedReps)
                    LabeledInfoBlock("30", "Intervalos e pausas", exercise.intervalsAndPauses)
                    LabeledInfoBlock("31", "Ritmo de execução", exercise.executionRhythm)
                    LabeledInfoBlock("32", "Cuidados durante a atividade", exercise.safetyPrecautions)
                }
            }

            // Item 5: Sections 33–36 (Erros, Identificação, Correções e Dicas)
            item {
                EditorialSectionCard(
                    title = "Correções e Dicas Técnicas (Itens 33–36)",
                    subtitle = "Diagnóstico prático para evoluir sem vícios",
                    accentColor = MaterialTheme.colorScheme.tertiary
                ) {
                    LabeledInfoBlock("33", "Erros mais comuns", exercise.commonErrors.joinToString("\n• ", prefix = "• "))
                    LabeledInfoBlock("34", "Como identificar cada erro", exercise.howToIdentifyErrors.joinToString("\n• ", prefix = "• "))
                    LabeledInfoBlock("35", "Como corrigir cada erro", exercise.howToCorrectErrors.joinToString("\n• ", prefix = "• "))
                    LabeledInfoBlock("36", "Dicas técnicas", exercise.technicalTips.joinToString("\n• ", prefix = "• "))
                }
            }

            // Item 6: Sections 37–41 (Variações)
            item {
                EditorialSectionCard(
                    title = "Variações e Adaptações (Itens 37–41)",
                    subtitle = "Progressões por nível e tamanho de espaço"
                ) {
                    LabeledInfoBlock("37", "Variação para iniciantes", exercise.beginnerVariation)
                    LabeledInfoBlock("38", "Variação intermediária", exercise.intermediateVariation)
                    LabeledInfoBlock("39", "Variação avançada", exercise.advancedVariation)
                    LabeledInfoBlock("40", "Alternativa para espaços pequenos", exercise.smallSpaceAlternative)
                    LabeledInfoBlock("41", "Alternativa para espaços maiores", exercise.largeSpaceAlternative)
                }
            }

            // Item 7: Sections 42–43 (Aplicação em Jogo)
            item {
                EditorialSectionCard(
                    title = "Aplicação na Partida (Itens 42–43)",
                    subtitle = "Como isso aparece no jogo real"
                ) {
                    LabeledInfoBlock("42", "Aplicação durante uma partida", exercise.matchApplication)
                    LabeledInfoBlock("43", "Exemplo de situação de jogo", exercise.gameSituationExample)
                }
            }

            // Item 8: Sections 44–50 (Avaliação, Registro e Continuidade)
            item {
                val nextExercise = remember(exercise.nextRecommendedExerciseId) {
                    ExercisesRepository.findById(exercise.nextRecommendedExerciseId)
                }
                EditorialSectionCard(
                    title = "Autoavaliação, Registro e Próximo Passo (Itens 44–50)",
                    subtitle = "Acompanhe sua evolução real",
                    accentColor = MaterialTheme.colorScheme.secondary
                ) {
                    LabeledInfoBlock("44", "Como avaliar a própria execução", exercise.selfEvaluationGuide)
                    LabeledInfoBlock("45", "O que observar durante a atividade", exercise.whatToObserve)
                    LabeledInfoBlock("46", "Como registrar o exercício", exercise.howToRecord)
                    LabeledInfoBlock("47", "Como acompanhar o aprendizado", exercise.howToTrackProgress)
                    LabeledInfoBlock(
                        "48",
                        "Próximo exercício recomendado",
                        nextExercise?.fullName ?: exercise.nextRecommendedExerciseId
                    )
                    if (nextExercise != null) {
                        OutlinedButton(
                            onClick = { onSelectNextExercise(nextExercise.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .testTag("next_recommended_exercise_button")
                        ) {
                            Text("Abrir: ${nextExercise.fullName}")
                        }
                    }
                    LabeledInfoBlock("49", "Resumo dos principais ensinamentos", exercise.keyTakeawaysSummary)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "50. Checklist de conclusão",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    exercise.completionChecklist.forEachIndexed { idx, itemText ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = checklistStates.getOrElse(idx) { false },
                                onCheckedChange = { checked ->
                                    if (idx < checklistStates.size) checklistStates[idx] = checked
                                }
                            )
                            Text(
                                text = itemText,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { showLogDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Concluir e Salvar no Histórico")
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
