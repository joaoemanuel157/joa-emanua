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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.EnglishFootballLesson
import com.example.ui.components.ActivityLogDialog
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.LabeledInfoBlock
import com.example.ui.components.MetadataBadge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishLessonDetailScreen(
    lesson: EnglishFootballLesson,
    isSaving: Boolean,
    onBack: () -> Unit,
    onLogLessonCompletion: (duration: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit
) {
    var selectedQuizOption by remember(lesson.id) { mutableStateOf<Int?>(null) }
    var showLogDialog by remember { mutableStateOf(false) }

    if (showLogDialog) {
        ActivityLogDialog(
            title = "Inglês ${lesson.number}: ${lesson.titlePt}",
            defaultDurationMinutes = 15,
            defaultDifficulty = "INICIAL",
            isSaving = isSaving,
            onDismiss = { showLogDialog = false },
            onConfirmSave = { duration, effort, comprehension, difficulty, notes ->
                onLogLessonCompletion(duration, effort, comprehension, difficulty, notes)
                showLogDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("English ${lesson.number}: ${lesson.titleEn}", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("english_back_button")) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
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
                        title = "${lesson.titlePt} (${lesson.titleEn})",
                        subtitle = lesson.category
                    ) {
                        Text(lesson.objective, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Vocabulário-Chave e Pronúncia Aproximada",
                        subtitle = "Pratique falando em voz alta"
                    ) {
                        lesson.keyTerms.forEach { (term, pronunciation, explanation) ->
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(term, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                                        MetadataBadge(text = "/$pronunciation/")
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(explanation, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Diálogo Real de Campo e Contexto Tático",
                        accentColor = MaterialTheme.colorScheme.secondary
                    ) {
                        LabeledInfoBlock("1", "Diálogo no gramado", lesson.pitchDialogue)
                        LabeledInfoBlock("2", "Contexto tático", lesson.tacticalContext)
                        LabeledInfoBlock("3", "Atividade prática", lesson.practicalExercise)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Mini-Quiz de Inglês do Futebol",
                        accentColor = MaterialTheme.colorScheme.tertiary
                    ) {
                        Text(lesson.quiz.question, style = MaterialTheme.typography.titleSmall)
                        lesson.quiz.options.forEachIndexed { idx, opt ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(
                                    selected = selectedQuizOption == idx,
                                    onClick = { selectedQuizOption = idx }
                                )
                                Text(opt, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        selectedQuizOption?.let { chosen ->
                            val ok = chosen == lesson.quiz.correctIndex
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = if (ok) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.tertiaryContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    MetadataBadge(text = if (ok) "Correto!" else "Confira o termo certo")
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(lesson.quiz.explanation, style = MaterialTheme.typography.bodySmall)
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
                            .testTag("complete_english_lesson_button")
                    ) {
                        Text("Concluir Aula de Inglês")
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
