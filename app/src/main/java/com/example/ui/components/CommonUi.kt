package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun EditorialSectionCard(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = accentColor
            )
            if (!subtitle.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
fun LabeledInfoBlock(
    numberLabel: String,
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(
            text = "$numberLabel. $title",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun MetadataBadge(
    text: String,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = containerColor
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
fun ErrorRetryCard(
    message: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ErrorOutline,
                contentDescription = "Erro",
                tint = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ActivityLogDialog(
    title: String,
    defaultDurationMinutes: Int,
    defaultDifficulty: String,
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onConfirmSave: (durationMin: Long, effort: Long, comprehension: Long, difficulty: String, notes: String) -> Unit
) {
    var durationSlider by remember { mutableFloatStateOf(defaultDurationMinutes.coerceIn(5, 120).toFloat()) }
    var effortSlider by remember { mutableFloatStateOf(5f) }
    var comprehensionSlider by remember { mutableFloatStateOf(4f) }
    var selectedDifficulty by remember { mutableStateOf(defaultDifficulty) }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = "Registrar conclusão",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = "Registrar Conclusão",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Tempo real dedicado: ${durationSlider.roundToInt()} min",
                    style = MaterialTheme.typography.bodyMedium
                )
                Slider(
                    value = durationSlider,
                    onValueChange = { durationSlider = it },
                    valueRange = 5f..120f,
                    modifier = Modifier.testTag("log_duration_slider")
                )

                Text(
                    text = "Esforço percebido: ${effortSlider.roundToInt()}/10",
                    style = MaterialTheme.typography.bodyMedium
                )
                Slider(
                    value = effortSlider,
                    onValueChange = { effortSlider = it },
                    valueRange = 1f..10f,
                    steps = 8,
                    modifier = Modifier.testTag("log_effort_slider")
                )

                Text(
                    text = "Compreensão técnica: ${comprehensionSlider.roundToInt()}/5",
                    style = MaterialTheme.typography.bodyMedium
                )
                Slider(
                    value = comprehensionSlider,
                    onValueChange = { comprehensionSlider = it },
                    valueRange = 1f..5f,
                    steps = 3,
                    modifier = Modifier.testTag("log_comprehension_slider")
                )

                Text(
                    text = "Nível percebido:",
                    style = MaterialTheme.typography.labelMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("INICIAL", "INTERMEDIARIO", "AVANCADO").forEach { tier ->
                        FilterChip(
                            selected = selectedDifficulty == tier,
                            onClick = { selectedDifficulty = tier },
                            label = {
                                Text(
                                    text = when (tier) {
                                        "INICIAL" -> "Inicial"
                                        "INTERMEDIARIO" -> "Interm."
                                        else -> "Avanç."
                                    },
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        )
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Observações reais (acertos, dificuldades, sensação)") },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("log_notes_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirmSave(
                        durationSlider.roundToInt().toLong(),
                        effortSlider.roundToInt().toLong(),
                        comprehensionSlider.roundToInt().toLong(),
                        selectedDifficulty,
                        notes
                    )
                },
                enabled = !isSaving,
                modifier = Modifier.testTag("confirm_log_button")
            ) {
                Text(if (isSaving) "Salvando..." else "Salvar no Histórico")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
