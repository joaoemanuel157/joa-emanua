package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.example.model.AssessmentGuide
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.LabeledInfoBlock

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AssessmentDetailScreen(
    guide: AssessmentGuide,
    isSaving: Boolean,
    onBack: () -> Unit,
    onSaveRecord: (mode: String, scoreLabel: String, observations: String, nextStep: String) -> Unit
) {
    var selectedMode by remember(guide.id) { mutableStateOf(guide.supportedModes.firstOrNull() ?: "Autoavaliação") }
    var scoreLabel by remember(guide.id) { mutableStateOf("") }
    var observations by remember(guide.id) { mutableStateOf("") }
    var nextStep by remember(guide.id) { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Avaliação Educativa", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("assessment_back_button")) {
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
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Text(
                            text = "Transparência Metodológica: este sistema separa claramente Autoavaliação, Resultado de Atividade Registrada, Avaliação Supervisionada (treinador/professor) e Avaliação Profissional, sem pontuações científicas artificiais.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                item {
                    EditorialSectionCard(title = "Guia Completo da Avaliação (15 Pontos)") {
                        LabeledInfoBlock("1", "Nome da avaliação", guide.name)
                        LabeledInfoBlock("2", "Objetivo", guide.objective)
                        LabeledInfoBlock("3", "Fundamento analisado", guide.analyzedFundamental)
                        LabeledInfoBlock("4", "Descrição", guide.description)
                        LabeledInfoBlock("5", "Materiais", guide.materials)
                        LabeledInfoBlock("6", "Preparação", guide.preparation)
                        LabeledInfoBlock("7", "Instruções", guide.instructions)
                        LabeledInfoBlock("8", "Passo a passo", guide.steps.joinToString("\n"))
                        LabeledInfoBlock("9", "Cuidados", guide.precautions)
                        LabeledInfoBlock("10", "O que observar", guide.observationCriteria.joinToString("\n• ", prefix = "• "))
                        LabeledInfoBlock("11", "Como registrar", guide.recordingFormat)
                        LabeledInfoBlock("12", "Como interpretar", guide.interpretation)
                        LabeledInfoBlock("13", "Limitações", guide.limitations)
                        LabeledInfoBlock("14", "Histórico", guide.historyNote)
                        LabeledInfoBlock("15", "Sugestões educativas", guide.educationalSuggestions)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Registrar Resultado Real",
                        subtitle = "Salve seus dados observados para acompanhar evolução ao longo das semanas",
                        accentColor = MaterialTheme.colorScheme.secondary
                    ) {
                        Text("Tipo de avaliação realizada:", style = MaterialTheme.typography.labelMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            guide.supportedModes.forEach { mode ->
                                FilterChip(
                                    selected = selectedMode == mode,
                                    onClick = { selectedMode = mode },
                                    label = { Text(mode, style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = scoreLabel,
                            onValueChange = { scoreLabel = it },
                            label = { Text("Registro observado (ex.: Direita 8/10; Esquerda 5/10)") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("assessment_score_input")
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = observations,
                            onValueChange = { observations = it },
                            label = { Text("O que você (ou o supervisor) observou na execução?") },
                            minLines = 3,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("assessment_obs_input")
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = nextStep,
                            onValueChange = { nextStep = it },
                            label = { Text("Próximo foco prático escolhido") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                if (scoreLabel.isNotBlank() || observations.isNotBlank()) {
                                    onSaveRecord(
                                        selectedMode,
                                        scoreLabel.ifBlank { "Registrado" },
                                        observations.ifBlank { "Avaliação registrada conforme guia." },
                                        nextStep
                                    )
                                    scoreLabel = ""
                                    observations = ""
                                    nextStep = ""
                                }
                            },
                            enabled = !isSaving && (scoreLabel.isNotBlank() || observations.isNotBlank()),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("save_assessment_record_button")
                        ) {
                            Text(if (isSaving) "Salvando..." else "Salvar Registro de Avaliação")
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
