package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.catalog.CoursesRepository
import com.example.catalog.ExercisesRepository
import com.example.catalog.SessionsRepository
import com.example.catalog.SmartSearchEngine
import com.example.model.AthleteProfile
import com.example.model.EquipmentMode
import com.example.model.TrainingLog
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.MetadataBadge

@Composable
fun HomeScreen(
    profile: AthleteProfile?,
    logs: List<TrainingLog>,
    onOpenExercise: (String) -> Unit,
    onOpenSession: (String) -> Unit,
    onOpenCourse: (String) -> Unit,
    onOpenPosition: (String) -> Unit,
    onOpenEnglishLesson: (String) -> Unit,
    onOpenLibraryFiltered: (EquipmentMode?) -> Unit,
    onNavigateToRoutine: () -> Unit,
    onNavigateToCoachAi: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val searchResults = remember(searchQuery) { SmartSearchEngine.search(searchQuery) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize()
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                        .clip(MaterialTheme.shapes.extraLarge)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_stadium),
                        contentDescription = "Campo de treinamento iluminado",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0x330A120E), Color(0xE00A120E))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "FOOTBALL ELITE PRO",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Olá, ${profile?.displayName?.ifBlank { "Atleta" } ?: "Atleta"}!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = "${logs.size} atividades registradas • ${logs.sumOf { it.durationMinutes }} min acumulados",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFD1FAE5)
                        )
                    }
                }
            }

            // Smart Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Buscar fundamento, erro comum, dica, curso ou posição...") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Filled.Search, contentDescription = "Buscar")
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(imageVector = Icons.Filled.Close, contentDescription = "Limpar busca")
                            }
                        }
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("smart_search_input")
                )
            }

            // Quick search hints
            if (searchQuery.isBlank()) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(
                            listOf(
                                "melhorar passe",
                                "controle orientado",
                                "sem bola",
                                "goleiro",
                                "finalização",
                                "scanning"
                            )
                        ) { hint ->
                            SuggestionChip(
                                onClick = { searchQuery = hint },
                                label = { Text(hint, style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
            }

            // Smart Search Results Section
            if (searchQuery.trim().length >= 2) {
                item {
                    EditorialSectionCard(
                        title = "Busca Inteligente: \"${searchResults.query}\"",
                        subtitle = if (searchResults.isEmpty) {
                            "Nenhum resultado direto encontrado. Tente palavras como 'passe', 'drible', 'sem bola' ou 'goleiro'."
                        } else {
                            "${searchResults.exercises.size} exercícios • ${searchResults.courses.size} cursos • ${searchResults.sessions.size} treinos • ${searchResults.matchedErrorsAndTips.size} erros/dicas"
                        }
                    ) {
                        if (searchResults.exercises.isNotEmpty()) {
                            Text("Exercícios (50 partes)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            searchResults.exercises.take(5).forEach { ex ->
                                SearchResultRow(
                                    title = ex.fullName,
                                    subtitle = "${ex.category} • ${ex.equipmentMode.label} • ${ex.estimatedMinutes} min",
                                    onClick = { onOpenExercise(ex.id) }
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                        if (searchResults.matchedErrorsAndTips.isNotEmpty()) {
                            Text("Erros Comuns e Dicas Relacionadas", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.tertiary)
                            searchResults.matchedErrorsAndTips.take(4).forEach { (ex, snippet) ->
                                SearchResultRow(
                                    title = ex.fullName,
                                    subtitle = snippet,
                                    onClick = { onOpenExercise(ex.id) }
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                        if (searchResults.courses.isNotEmpty()) {
                            Text("Cursos Completos", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            searchResults.courses.take(4).forEach { course ->
                                SearchResultRow(
                                    title = "Curso ${course.number}: ${course.title}",
                                    subtitle = "${course.lessons.size} aulas + quiz + desafio prático",
                                    onClick = { onOpenCourse(course.id) }
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                        if (searchResults.sessions.isNotEmpty()) {
                            Text("Treinos Completos (100 pontos)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            searchResults.sessions.take(4).forEach { s ->
                                SearchResultRow(
                                    title = s.name,
                                    subtitle = "${s.category} • ${s.estimatedDurationMinutes} min",
                                    onClick = { onOpenSession(s.id) }
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                        if (searchResults.positions.isNotEmpty()) {
                            Text("Planos por Posição", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            searchResults.positions.forEach { p ->
                                SearchResultRow(
                                    title = "Plano: ${p.position.displayName}",
                                    subtitle = p.keyFundamentals.take(3).joinToString(" • "),
                                    onClick = { onOpenPosition(p.position.code) }
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                        if (searchResults.englishLessons.isNotEmpty()) {
                            Text("Aulas de Futebol em Inglês", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            searchResults.englishLessons.take(3).forEach { en ->
                                SearchResultRow(
                                    title = "Aula ${en.number}: ${en.titlePt} (${en.titleEn})",
                                    subtitle = en.category,
                                    onClick = { onOpenEnglishLesson(en.id) }
                                )
                            }
                        }
                    }
                }
            } else {
                // Quick Actions Row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onNavigateToRoutine,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_open_routine_button")
                        ) {
                            Text("Minha Rotina")
                        }
                        OutlinedButton(
                            onClick = onNavigateToCoachAi,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_open_ai_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = "Elite Coach AI",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Coach AI")
                        }
                    }
                }

                // Equipment / Environment Access Cards
                item {
                    EditorialSectionCard(
                        title = "Treine no Seu Cenário Real",
                        subtitle = "Categorias adaptadas a casa, quintal, quadra ou campo"
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ModeHighlightCard(
                                title = "Sem Equip.",
                                detail = "${ExercisesRepository.allExercises.count { it.equipmentMode == EquipmentMode.SEM_EQUIPAMENTOS }} exercícios",
                                onClick = { onOpenLibraryFiltered(EquipmentMode.SEM_EQUIPAMENTOS) },
                                modifier = Modifier.weight(1f)
                            )
                            ModeHighlightCard(
                                title = "Sem Bola",
                                detail = "${ExercisesRepository.allExercises.count { it.canDoWithoutBall }} exercícios",
                                onClick = { onOpenLibraryFiltered(EquipmentMode.SEM_BOLA) },
                                modifier = Modifier.weight(1f)
                            )
                            ModeHighlightCard(
                                title = "Com Equip.",
                                detail = "${ExercisesRepository.allExercises.count { it.equipmentMode == EquipmentMode.COM_EQUIPAMENTOS }} exercícios",
                                onClick = { onOpenLibraryFiltered(EquipmentMode.COM_EQUIPAMENTOS) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Featured 100-Point Sessions
                item {
                    Text(
                        text = "Sessões Completas em Destaque (100 Pontos)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                items(SessionsRepository.allSessions.take(4)) { session ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenSession(session.id) }
                            .testTag("home_session_${session.id}"),
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                MetadataBadge(text = session.internalCode)
                                MetadataBadge(
                                    text = "${session.estimatedDurationMinutes} min",
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = session.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = session.primaryObjective,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Featured Courses Preview
                item {
                    Text(
                        text = "Trilha de Cursos Técnicos e Táticos",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(CoursesRepository.allCourses.take(6)) { course ->
                            Surface(
                                modifier = Modifier
                                    .width(235.dp)
                                    .clickable { onOpenCourse(course.id) }
                                    .testTag("home_course_${course.id}"),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.SportsSoccer,
                                            contentDescription = "Curso",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "CURSO ${course.number}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = course.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = course.presentation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3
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

@Composable
private fun ModeHighlightCard(
    title: String,
    detail: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SearchResultRow(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
