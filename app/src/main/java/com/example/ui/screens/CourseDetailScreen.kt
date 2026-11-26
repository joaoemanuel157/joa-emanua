package com.example.ui.screens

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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.ExercisesRepository
import com.example.model.BookmarkItem
import com.example.model.CourseModule
import com.example.ui.components.ActivityLogDialog
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.LabeledInfoBlock
import com.example.ui.components.MetadataBadge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    course: CourseModule,
    bookmark: BookmarkItem?,
    isSaving: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleSaved: () -> Unit,
    onOpenExercise: (String) -> Unit,
    onLogCourseCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit
) {
    val selectedQuizAnswers = remember(course.id) { mutableStateMapOf<Int, Int>() }
    var showLogDialog by remember { mutableStateOf(false) }

    if (showLogDialog) {
        ActivityLogDialog(
            title = "Curso ${course.number}: ${course.title}",
            defaultDurationMinutes = 25,
            defaultDifficulty = "INTERMEDIARIO",
            isSaving = isSaving,
            onDismiss = { showLogDialog = false },
            onConfirmSave = { duration, effort, comprehension, difficulty, notes ->
                onLogCourseCompletion(duration, effort, comprehension, difficulty, notes)
                showLogDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Curso ${course.number}: ${course.title}", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("course_back_button")) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                actions = {
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (bookmark?.favorite == true) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favoritar curso",
                            tint = if (bookmark?.favorite == true) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = onToggleSaved) {
                        Icon(
                            imageVector = if (bookmark?.savedForLater == true) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Salvar curso",
                            tint = if (bookmark?.savedForLater == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
            ) {
                item {
                    EditorialSectionCard(
                        title = course.title,
                        subtitle = "Apresentação, objetivos e tópicos do módulo"
                    ) {
                        Text(course.presentation, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        LabeledInfoBlock("•", "Objetivos de aprendizagem", course.objectives.joinToString("\n• ", prefix = "• "))
                        LabeledInfoBlock("•", "Tópicos abordados", course.topics.joinToString("\n• ", prefix = "• "))
                    }
                }

                itemsIndexed(course.lessons) { idx, lesson ->
                    EditorialSectionCard(
                        title = lesson.title,
                        subtitle = lesson.levelLabel
                    ) {
                        LabeledInfoBlock("${idx + 1}.1", "Explicação Técnica", lesson.explanation)
                        LabeledInfoBlock("${idx + 1}.2", "Exemplo Real de Jogo", lesson.realGameExample)
                        LabeledInfoBlock("${idx + 1}.3", "Atividade Prática", lesson.practicalActivity)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Revisão e Desafio Prático",
                        accentColor = MaterialTheme.colorScheme.secondary
                    ) {
                        LabeledInfoBlock("R", "Resumo de Revisão", course.reviewSummary)
                        LabeledInfoBlock("D", "Desafio Prático", course.practicalChallenge)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Exercícios vinculados ao curso:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        course.linkedExerciseIds.forEach { exId ->
                            val ex = ExercisesRepository.findById(exId)
                            if (ex != null) {
                                OutlinedButton(
                                    onClick = { onOpenExercise(ex.id) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 6.dp)
                                ) {
                                    Text("Praticar: ${ex.fullName}")
                                }
                            }
                        }
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Quiz de Fixação",
                        subtitle = "Teste sua leitura de jogo e veja a explicação técnica imediata",
                        accentColor = MaterialTheme.colorScheme.tertiary
                    ) {
                        course.quiz.forEachIndexed { qIdx, q ->
                            Text(
                                text = "${qIdx + 1}. ${q.question}",
                                style = MaterialTheme.typography.titleSmall,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            val chosen = selectedQuizAnswers[qIdx]
                            q.options.forEachIndexed { optIdx, optionText ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(
                                        selected = chosen == optIdx,
                                        onClick = { selectedQuizAnswers[qIdx] = optIdx }
                                    )
                                    Text(optionText, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                            if (chosen != null) {
                                val isCorrect = chosen == q.correctIndex
                                Surface(
                                    shape = MaterialTheme.shapes.medium,
                                    color = if (isCorrect) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.tertiaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        MetadataBadge(
                                            text = if (isCorrect) "Resposta Correta" else "Revise o Conceito"
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Button(
                        onClick = { showLogDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("complete_course_button")
                    ) {
                        Text("Registrar Conclusão do Curso")
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
