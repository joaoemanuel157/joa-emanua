package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.AssessmentsCatalog
import com.example.catalog.CoursesRepository
import com.example.catalog.EnglishLessonsRepository
import com.example.catalog.ExercisesRepository
import com.example.catalog.PositionsCatalog
import com.example.catalog.SessionsRepository
import com.example.model.EquipmentMode
import com.example.model.PlayerPosition
import com.example.ui.components.MetadataBadge

private val libraryTabs = listOf(
    "Exercícios (44)",
    "Treinos (10)",
    "Cursos (15)",
    "Inglês (15)",
    "Posições (7)",
    "Avaliações (5)"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LibraryScreen(
    initialEquipmentFilter: EquipmentMode?,
    onConsumeInitialFilter: () -> Unit,
    onOpenExercise: (String) -> Unit,
    onOpenSession: (String) -> Unit,
    onOpenCourse: (String) -> Unit,
    onOpenEnglishLesson: (String) -> Unit,
    onOpenPosition: (String) -> Unit,
    onOpenAssessment: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var equipmentFilter by remember { mutableStateOf<EquipmentMode?>(initialEquipmentFilter) }
    var selectedPositionFilter by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(initialEquipmentFilter) {
        if (initialEquipmentFilter != null) {
            selectedTab = 0
            equipmentFilter = initialEquipmentFilter
            onConsumeInitialFilter()
        }
    }

    val filteredExercises = remember(equipmentFilter, selectedPositionFilter) {
        ExercisesRepository.allExercises.filter { ex ->
            val matchEquip = when (equipmentFilter) {
                null -> true
                EquipmentMode.SEM_BOLA -> ex.canDoWithoutBall
                else -> ex.equipmentMode == equipmentFilter
            }
            val matchPos = selectedPositionFilter == null ||
                ex.targetPositions.any { it.equals(selectedPositionFilter, ignoreCase = true) }
            matchEquip && matchPos
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            libraryTabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, style = MaterialTheme.typography.labelLarge) },
                    modifier = Modifier.testTag("library_tab_$index")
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
                when (selectedTab) {
                    0 -> {
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Filtrar por equipamentos e local:", style = MaterialTheme.typography.labelMedium)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    item {
                                        FilterChip(
                                            selected = equipmentFilter == null,
                                            onClick = { equipmentFilter = null },
                                            label = { Text("Todos (${ExercisesRepository.allExercises.size})") }
                                        )
                                    }
                                    items(EquipmentMode.entries) { mode ->
                                        FilterChip(
                                            selected = equipmentFilter == mode,
                                            onClick = {
                                                equipmentFilter = if (equipmentFilter == mode) null else mode
                                            },
                                            label = { Text(mode.label) }
                                        )
                                    }
                                }
                                Text("Filtrar por posição:", style = MaterialTheme.typography.labelMedium)
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    item {
                                        FilterChip(
                                            selected = selectedPositionFilter == null,
                                            onClick = { selectedPositionFilter = null },
                                            label = { Text("Todas") }
                                        )
                                    }
                                    items(PlayerPosition.entries) { pos ->
                                        FilterChip(
                                            selected = selectedPositionFilter == pos.displayName,
                                            onClick = {
                                                selectedPositionFilter =
                                                    if (selectedPositionFilter == pos.displayName) null else pos.displayName
                                            },
                                            label = { Text(pos.displayName) }
                                        )
                                    }
                                }
                                if (equipmentFilter == EquipmentMode.SEM_BOLA) {
                                    Surface(
                                        shape = MaterialTheme.shapes.medium,
                                        color = MaterialTheme.colorScheme.tertiaryContainer
                                    ) {
                                        Text(
                                            text = "Modo Sem Bola: desenvolve mobilidade, equilíbrio, reação cognitiva, postura defensiva e mecânica corporal. Fundamentos de toque na bola exigem prática complementar com bola assim que disponível.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                        items(filteredExercises, key = { it.id }) { ex ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenExercise(ex.id) }
                                    .testTag("library_exercise_${ex.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(15.dp)) {
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        MetadataBadge(text = ex.equipmentMode.label)
                                        MetadataBadge(
                                            text = ex.recommendedLevel.label,
                                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                        MetadataBadge(
                                            text = "${ex.estimatedMinutes} min",
                                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(ex.fullName, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "${ex.category} • ${ex.fundamental}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = ex.primaryObjective,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2
                                    )
                                }
                            }
                        }
                    }

                    1 -> {
                        items(SessionsRepository.allSessions, key = { it.id }) { session ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenSession(session.id) }
                                    .testTag("library_session_${session.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        MetadataBadge(text = session.internalCode)
                                        MetadataBadge(
                                            text = session.equipmentMode.label,
                                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                        MetadataBadge(
                                            text = "${session.estimatedDurationMinutes} min",
                                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(session.name, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "100 pontos educativos • ${session.involvedFundamentals}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = session.generalDescription,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3
                                    )
                                }
                            }
                        }
                    }

                    2 -> {
                        items(CoursesRepository.allCourses, key = { it.id }) { course ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenCourse(course.id) }
                                    .testTag("library_course_${course.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    MetadataBadge(text = "Curso ${course.number} • ${course.lessons.size} aulas + Quiz")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(course.title, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = course.presentation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    3 -> {
                        items(EnglishLessonsRepository.allLessons, key = { it.id }) { lesson ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenEnglishLesson(lesson.id) }
                                    .testTag("library_english_${lesson.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    MetadataBadge(text = "English ${lesson.number} • ${lesson.category}")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("${lesson.titlePt} — ${lesson.titleEn}", style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = lesson.objective,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    4 -> {
                        items(PositionsCatalog.allPositions, key = { it.position.code }) { plan ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenPosition(plan.position.code) }
                                    .testTag("library_position_${plan.position.code}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    MetadataBadge(text = "Plano Completo por Posição (16 Seções)")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(plan.position.displayName, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = plan.presentation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    5 -> {
                        items(AssessmentsCatalog.allAssessments, key = { it.id }) { guide ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenAssessment(guide.id) }
                                    .testTag("library_assessment_${guide.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    MetadataBadge(text = guide.analyzedFundamental)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(guide.name, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = guide.objective,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
