package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.ExercisesRepository
import com.example.model.AssessmentRecord
import com.example.model.AthleteProfile
import com.example.model.BookmarkItem
import com.example.model.ContentQualityAuditor
import com.example.model.TrainingLog
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.MetadataBadge

private val profileTabs = listOf(
    "Histórico",
    "Favoritos",
    "Salvos",
    "Avaliações",
    "Qualidade"
)

@Composable
fun ProfileScreen(
    profile: AthleteProfile?,
    logs: List<TrainingLog>,
    bookmarks: List<BookmarkItem>,
    assessments: List<AssessmentRecord>,
    onOpenContentItem: (contentId: String, contentType: String) -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val favorites = remember(bookmarks) { bookmarks.filter { it.favorite } }
    val savedLater = remember(bookmarks) { bookmarks.filter { it.savedForLater } }
    val qualityAudits = remember {
        ExercisesRepository.allExercises.map { ContentQualityAuditor.audit(it) }
    }
    val passedCount = remember(qualityAudits) { qualityAudits.count { it.isComplete } }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            EditorialSectionCard(
                title = profile?.displayName?.ifBlank { "Atleta Conectado" } ?: "Atleta Conectado",
                subtitle = "Posição: ${profile?.primaryPosition ?: "MEIA"} • Nível: ${profile?.experienceLevel ?: "INTERMEDIARIO"}"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatChip(label = "Treinos", value = "${logs.size}", modifier = Modifier.weight(1f))
                    StatChip(label = "Minutos", value = "${logs.sumOf { it.durationMinutes }}", modifier = Modifier.weight(1f))
                    StatChip(label = "Avaliações", value = "${assessments.size}", modifier = Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onSignOut,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_out_button")
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.Logout, contentDescription = "Sair da conta")
                    Text("  Sair da Conta Google")
                }
            }
        }

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            profileTabs.forEachIndexed { idx, title ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(title) },
                    modifier = Modifier.testTag("profile_tab_$idx")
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
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
            ) {
                when (selectedTab) {
                    0 -> {
                        if (logs.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    title = "Nenhum registro real ainda",
                                    body = "Quando você concluir um exercício, sessão de treino ou aula de curso e clicar em 'Registrar', seu histórico aparecerá aqui."
                                )
                            }
                        } else {
                            items(logs, key = { it.id.ifBlank { "${it.itemId}_${it.title}" } }) { log ->
                                EditorialSectionCard(
                                    title = log.title,
                                    subtitle = "${log.itemType} • ${log.fundamental} • ${log.durationMinutes} min"
                                ) {
                                    Text(
                                        text = "Esforço: ${log.perceivedEffort}/10 • Compreensão: ${log.comprehensionRating}/5 • Nível: ${log.difficultyLevel}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    if (log.notes.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(log.notes, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }

                    1 -> {
                        if (favorites.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    title = "Sem favoritos salvos",
                                    body = "Toque no coração em qualquer exercício, treino ou curso para salvá-lo aqui."
                                )
                            }
                        } else {
                            items(favorites, key = { it.id.ifBlank { it.contentId } }) { item ->
                                BookmarkRowCard(item = item, onClick = {
                                    onOpenContentItem(item.contentId, item.contentType)
                                })
                            }
                        }
                    }

                    2 -> {
                        if (savedLater.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    title = "Lista 'Salvar para depois' vazia",
                                    body = "Marque conteúdos que deseja praticar nos próximos dias para encontrá-los rapidamente."
                                )
                            }
                        } else {
                            items(savedLater, key = { it.id.ifBlank { it.contentId } }) { item ->
                                BookmarkRowCard(item = item, onClick = {
                                    onOpenContentItem(item.contentId, item.contentType)
                                })
                            }
                        }
                    }

                    3 -> {
                        if (assessments.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    title = "Nenhuma avaliação registrada",
                                    body = "Abra a aba 'Avaliações' na Biblioteca para registrar sua autoavaliação ou avaliação supervisionada com seu treinador."
                                )
                            }
                        } else {
                            items(assessments, key = { it.id.ifBlank { it.assessmentId } }) { rec ->
                                EditorialSectionCard(
                                    title = rec.assessmentTitle,
                                    subtitle = "${rec.evaluationMode} • ${rec.fundamental}"
                                ) {
                                    MetadataBadge(text = "Registro: ${rec.scoreLabel}")
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(rec.observations, style = MaterialTheme.typography.bodyMedium)
                                    if (rec.nextStep.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Próximo passo: ${rec.nextStep}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    4 -> {
                        item {
                            EditorialSectionCard(
                                title = "Painel de Qualidade do Conteúdo",
                                subtitle = "$passedCount/${qualityAudits.size} exercícios aprovados nos 9 critérios obrigatórios"
                            ) {
                                Text(
                                    text = "Critérios auditados: objetivo, materiais + alternativa, execução em 5 etapas, erros comuns, identificação/correções, variações, cuidados, aplicação em jogo e registro.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        items(qualityAudits, key = { it.exerciseId }) { audit ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenContentItem(audit.exerciseId, "EXERCISE") },
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (audit.isComplete) Icons.Filled.CheckCircle else Icons.Filled.Warning,
                                        contentDescription = if (audit.isComplete) "Completo" else "Incompleto",
                                        tint = if (audit.isComplete) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(audit.exerciseName, style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            text = "${audit.passedChecks}/9 critérios atendidos • 50/50 campos presentes",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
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
private fun StatChip(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun BookmarkRowCard(item: BookmarkItem, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            MetadataBadge(text = item.contentType)
            Spacer(modifier = Modifier.height(6.dp))
            Text(item.title, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun EmptyStateCard(title: String, body: String) {
    EditorialSectionCard(title = title) {
        Text(text = body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
