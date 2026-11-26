package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.ExercisesRepository
import com.example.model.PositionPlan
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.LabeledInfoBlock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PositionDetailScreen(
    plan: PositionPlan,
    onBack: () -> Unit,
    onOpenExercise: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Plano: ${plan.position.displayName}") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("position_back_button")) {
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
                        title = "${plan.position.displayName} — Visão Completa (1–8)",
                        subtitle = "Funções, responsabilidades, técnica e leitura tática"
                    ) {
                        LabeledInfoBlock("1", "Apresentação da posição", plan.presentation)
                        LabeledInfoBlock("2", "Funções em campo", plan.fieldFunctions)
                        LabeledInfoBlock("3", "Responsabilidades", plan.responsibilities)
                        LabeledInfoBlock("4", "Fundamentos principais", plan.keyFundamentals.joinToString(", "))
                        LabeledInfoBlock("5", "Habilidades técnicas", plan.technicalSkills)
                        LabeledInfoBlock("6", "Conhecimentos táticos", plan.tacticalKnowledge)
                        LabeledInfoBlock("7", "Movimentação sem bola", plan.offBallMovement)
                        LabeledInfoBlock("8", "Posicionamento", plan.positioning)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "Decisões, Erros, Treino e Evolução (9–16)",
                        accentColor = MaterialTheme.colorScheme.secondary
                    ) {
                        LabeledInfoBlock("9", "Tomada de decisão", plan.decisionMaking)
                        LabeledInfoBlock("10", "Erros comuns", plan.commonErrors.joinToString("\n• ", prefix = "• "))
                        LabeledInfoBlock("11", "Como aprender a posição", plan.howToLearnRole)
                        LabeledInfoBlock("13", "Treinos semanais sugeridos", plan.weeklyTrainingFocus)
                        LabeledInfoBlock("14", "Situações reais de jogo", plan.gameSituations)
                        LabeledInfoBlock("15", "Avaliações educativas", plan.educationalEvaluations)
                        LabeledInfoBlock("16", "Plano de evolução", plan.evolutionPlan)
                    }
                }

                item {
                    EditorialSectionCard(
                        title = "12. Exercícios Recomendados para ${plan.position.displayName}",
                        subtitle = "Toque para abrir as 50 partes e diagrama de cada exercício"
                    ) {
                        plan.recommendedExerciseIds.forEach { exId ->
                            val ex = ExercisesRepository.findById(exId)
                            if (ex != null) {
                                OutlinedButton(
                                    onClick = { onOpenExercise(ex.id) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                ) {
                                    Text(ex.fullName)
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
