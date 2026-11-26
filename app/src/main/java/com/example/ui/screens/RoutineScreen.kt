package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.catalog.AthleteRoutineGenerator
import com.example.catalog.RoutinesCatalog
import com.example.model.AthleteProfile
import com.example.model.PlayerPosition
import com.example.model.RoutineDayNote
import com.example.model.WeeklyRoutineDay
import com.example.model.WeeklyRoutinePlan
import com.example.ui.components.EditorialSectionCard
import com.example.ui.components.LabeledInfoBlock
import com.example.ui.components.MetadataBadge

private val allDayCodes = listOf("SEG", "TER", "QUA", "QUI", "SEX", "SAB", "DOM")

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RoutineScreen(
    profile: AthleteProfile?,
    dayNotes: List<RoutineDayNote>,
    isSaving: Boolean,
    onSaveProfile: (AthleteProfile) -> Unit,
    onSaveDayNote: (dayKey: String, status: String, customNote: String, adjustedForRainOrNoField: Boolean) -> Unit,
    onAskCoachForRoutine: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showProfileEditor by remember { mutableStateOf(false) }
    var editingDay by remember { mutableStateOf<WeeklyRoutineDay?>(null) }
    var selectedTemplate by remember { mutableStateOf<WeeklyRoutinePlan?>(null) }

    val notesMap = remember(dayNotes) { dayNotes.associateBy { it.dayKey.uppercase() } }
    val personalizedPlan = remember(profile, notesMap) {
        AthleteRoutineGenerator.buildPersonalizedSchedule(profile, notesMap)
    }

    if (showProfileEditor) {
        AthleteProfileEditorDialog(
            initialProfile = profile ?: AthleteProfile(),
            isSaving = isSaving,
            onDismiss = { showProfileEditor = false },
            onSave = { updated ->
                onSaveProfile(updated)
                showProfileEditor = false
            }
        )
    }

    editingDay?.let { day ->
        val existing = notesMap[day.dayKey]
        RoutineDayAdjustDialog(
            day = day,
            existingNote = existing,
            isSaving = isSaving,
            onDismiss = { editingDay = null },
            onSave = { status, noteText, rainOrNoField ->
                onSaveDayNote(day.dayKey, status, noteText, rainOrNoField)
                editingDay = null
            }
        )
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Minha Rotina") },
                modifier = Modifier.testTag("routine_tab_mine")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("10 Modelos") },
                modifier = Modifier.testTag("routine_tab_templates")
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxSize()
            ) {
                if (selectedTab == 0) {
                    item {
                        EditorialSectionCard(
                            title = personalizedPlan.title,
                            subtitle = personalizedPlan.targetProfile
                        ) {
                            Text(
                                text = "Objetivo: ${personalizedPlan.objective}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = personalizedPlan.daysOrganizationSummary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { showProfileEditor = true },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("edit_routine_profile_button")
                                ) {
                                    Text("Configurar Rotina")
                                }
                                OutlinedButton(
                                    onClick = onAskCoachForRoutine,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("routine_ask_ai_button")
                                ) {
                                    Text("Ajustar com AI")
                                }
                            }
                        }
                    }

                    item {
                        EditorialSectionCard(
                            title = "Pilares de Equilíbrio, Saúde e Escola",
                            subtitle = "Proteção explícita de descanso, sono e tempo livre",
                            accentColor = MaterialTheme.colorScheme.secondary
                        ) {
                            LabeledInfoBlock("•", "Hidratação", personalizedPlan.hydrationRule)
                            LabeledInfoBlock("•", "Alimentação Equilibrada", personalizedPlan.balancedNutritionRule)
                            LabeledInfoBlock("•", "Sono", personalizedPlan.sleepRule)
                            LabeledInfoBlock(
                                "•",
                                "Tempo Livre Protegido",
                                "O futebol nunca deve ocupar todas as suas horas vagas. Mantemos ao menos 2 dias de descanso e horários escolares preservados."
                            )
                        }
                    }

                    items(personalizedPlan.days, key = { it.dayKey }) { day ->
                        val note = notesMap[day.dayKey]
                        RoutineDayCard(
                            day = day,
                            note = note,
                            onAdjustClick = { editingDay = day }
                        )
                    }
                } else {
                    if (selectedTemplate != null) {
                        val plan = selectedTemplate!!
                        item {
                            OutlinedButton(
                                onClick = { selectedTemplate = null },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Voltar para os 10 Modelos Semanais")
                            }
                        }
                        item {
                            EditorialSectionCard(
                                title = plan.title,
                                subtitle = plan.targetProfile
                            ) {
                                LabeledInfoBlock("1", "Objetivo semanal", plan.objective)
                                LabeledInfoBlock("2", "Organização dos dias", plan.daysOrganizationSummary)
                                LabeledInfoBlock("3", "Hidratação", plan.hydrationRule)
                                LabeledInfoBlock("4", "Alimentação equilibrada", plan.balancedNutritionRule)
                                LabeledInfoBlock("5", "Sono", plan.sleepRule)
                            }
                        }
                        items(plan.days, key = { "${plan.id}_${it.dayKey}" }) { day ->
                            RoutineDayCard(day = day, note = null, onAdjustClick = null)
                        }
                    } else {
                        items(RoutinesCatalog.templates, key = { it.id }) { tpl ->
                            EditorialSectionCard(
                                title = tpl.title,
                                subtitle = tpl.targetProfile
                            ) {
                                Text(text = tpl.objective, style = MaterialTheme.typography.bodyMedium)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = tpl.daysOrganizationSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { selectedTemplate = tpl },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("open_routine_template_${tpl.id}")
                                ) {
                                    Text("Abrir Rotina Completa (7 Dias e 20 Pontos)")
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RoutineDayCard(
    day: WeeklyRoutineDay,
    note: RoutineDayNote?,
    onAdjustClick: (() -> Unit)?
) {
    var expanded by remember { mutableStateOf(false) }

    EditorialSectionCard(
        title = "${day.dayName} — ${day.suggestedWindow}",
        subtitle = day.focusTitle,
        accentColor = if (day.isRestDay) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            MetadataBadge(
                text = if (day.isRestDay) "Descanso / Livre" else "${day.estimatedMinutes} min"
            )
            if (note != null) {
                MetadataBadge(
                    text = "Status: ${note.status}",
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
            if (note?.adjustedForRainOrNoField == true) {
                MetadataBadge(
                    text = "Modo Chuva/Sem Campo",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = day.scheduledTraining, style = MaterialTheme.typography.bodyMedium)
        if (!note?.customNote.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Anotação pessoal: ${note?.customNote}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))
            LabeledInfoBlock("•", "Escola e compromissos", day.schoolAndCommitments)
            LabeledInfoBlock("•", "Descanso e recuperação", day.restAndRecovery)
            LabeledInfoBlock("•", "Alimentação e hidratação", day.nutritionAndHydration)
            LabeledInfoBlock("•", "Sono", day.sleepTarget)
            LabeledInfoBlock("•", "Preparação pré-treino", day.preTrainingPrep)
            LabeledInfoBlock("•", "Materiais", day.materialsOrg)
            LabeledInfoBlock("•", "Tempo livre", day.freeTimeNote)
            LabeledInfoBlock("•", "Atividade alternativa", day.alternativeActivity)
            LabeledInfoBlock("•", "Ajuste p/ dia ocupado", day.busyDayAdjustment)
            LabeledInfoBlock("•", "Ajuste p/ sem campo", day.noFieldAdjustment)
            LabeledInfoBlock("•", "Ajuste p/ chuva", day.rainAdjustment)
            LabeledInfoBlock("•", "Se perder o treino", day.missedSessionReorg)
        }

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { expanded = !expanded },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (expanded) "Ocultar detalhes" else "Ver 20 orientações")
            }
            if (onAdjustClick != null) {
                Button(
                    onClick = onAdjustClick,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("adjust_day_${day.dayKey}")
                ) {
                    Text("Ajustar / Status")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AthleteProfileEditorDialog(
    initialProfile: AthleteProfile,
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onSave: (AthleteProfile) -> Unit
) {
    var displayName by remember { mutableStateOf(initialProfile.displayName) }
    var ageText by remember { mutableStateOf(initialProfile.age.toString()) }
    var experience by remember { mutableStateOf(initialProfile.experienceLevel) }
    var position by remember { mutableStateOf(initialProfile.primaryPosition) }
    val selectedDays = remember {
        mutableStateListOf<String>().apply { addAll(initialProfile.trainingDays) }
    }
    var preferredTime by remember { mutableStateOf(initialProfile.preferredTime) }
    var schoolSchedule by remember { mutableStateOf(initialProfile.schoolSchedule) }
    var otherCommitments by remember { mutableStateOf(initialProfile.otherCommitments) }
    var location by remember { mutableStateOf(initialProfile.availableLocation) }
    var commuteText by remember { mutableStateOf(initialProfile.commuteMinutes.toString()) }
    var hasBall by remember { mutableStateOf(initialProfile.hasBall) }
    var hasEquipment by remember { mutableStateOf(initialProfile.hasEquipment) }
    var mainGoal by remember { mutableStateOf(initialProfile.mainGoal) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Configurar Minha Rotina", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = { Text("Nome ou apelido do atleta") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = ageText,
                        onValueChange = { ageText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Idade") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = commuteText,
                        onValueChange = { commuteText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Deslocamento (min)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                Text("Nível de experiência:", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("INICIANTE", "INTERMEDIARIO", "AVANCADO").forEach { tier ->
                        FilterChip(
                            selected = experience == tier,
                            onClick = { experience = tier },
                            label = { Text(tier) }
                        )
                    }
                }
                Text("Posição principal:", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    PlayerPosition.entries.forEach { pos ->
                        FilterChip(
                            selected = position == pos.code,
                            onClick = { position = pos.code },
                            label = { Text(pos.displayName) }
                        )
                    }
                }
                Text("Dias de treino (máx. 5 para proteger descanso):", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allDayCodes.forEach { dayCode ->
                        val active = selectedDays.contains(dayCode)
                        FilterChip(
                            selected = active,
                            onClick = {
                                if (active) selectedDays.remove(dayCode)
                                else if (selectedDays.size < 5) selectedDays.add(dayCode)
                            },
                            label = { Text(dayCode) }
                        )
                    }
                }
                OutlinedTextField(
                    value = preferredTime,
                    onValueChange = { preferredTime = it },
                    label = { Text("Horário preferido de treino") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = schoolSchedule,
                    onValueChange = { schoolSchedule = it },
                    label = { Text("Horário escolar / estudos") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = otherCommitments,
                    onValueChange = { otherCommitments = it },
                    label = { Text("Outros compromissos (curso, trabalho, família)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Local disponível:", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("CASA", "QUINTAL", "QUADRA", "CAMPO").forEach { loc ->
                        FilterChip(
                            selected = location == loc,
                            onClick = { location = loc },
                            label = { Text(loc) }
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Checkbox(checked = hasBall, onCheckedChange = { hasBall = it })
                    Text("Tenho bola disponível", style = MaterialTheme.typography.bodyMedium)
                }
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Checkbox(checked = hasEquipment, onCheckedChange = { hasEquipment = it })
                    Text("Tenho cones / pratos / escada", style = MaterialTheme.typography.bodyMedium)
                }
                OutlinedTextField(
                    value = mainGoal,
                    onValueChange = { mainGoal = it },
                    label = { Text("Objetivo principal") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        initialProfile.copy(
                            displayName = displayName,
                            age = ageText.toLongOrNull()?.coerceIn(6L, 65L) ?: 15L,
                            experienceLevel = experience,
                            primaryPosition = position,
                            trainingDays = selectedDays.toList().ifEmpty { listOf("SEG", "QUA", "SEX") },
                            preferredTime = preferredTime,
                            schoolSchedule = schoolSchedule,
                            otherCommitments = otherCommitments,
                            availableLocation = location,
                            commuteMinutes = commuteText.toLongOrNull()?.coerceIn(0L, 180L) ?: 15L,
                            hasBall = hasBall,
                            hasEquipment = hasEquipment,
                            mainGoal = mainGoal
                        )
                    )
                },
                enabled = !isSaving,
                modifier = Modifier.testTag("save_routine_profile_button")
            ) {
                Text(if (isSaving) "Salvando..." else "Salvar Rotina")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RoutineDayAdjustDialog(
    day: WeeklyRoutineDay,
    existingNote: RoutineDayNote?,
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onSave: (status: String, noteText: String, rainOrNoField: Boolean) -> Unit
) {
    var status by remember { mutableStateOf(existingNote?.status ?: "PLANEJADO") }
    var customNote by remember { mutableStateOf(existingNote?.customNote ?: "") }
    var rainOrNoField by remember { mutableStateOf(existingNote?.adjustedForRainOrNoField ?: false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ajustar ${day.dayName}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Status do dia:", style = MaterialTheme.typography.labelMedium)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("PLANEJADO", "CONCLUIDO", "REORGANIZADO", "DESCANSO").forEach { st ->
                        FilterChip(
                            selected = status == st,
                            onClick = { status = st },
                            label = { Text(st) }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Adaptar para chuva / sem campo",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Switch(
                        checked = rainOrNoField,
                        onCheckedChange = { rainOrNoField = it }
                    )
                }
                OutlinedTextField(
                    value = customNote,
                    onValueChange = { customNote = it },
                    label = { Text("Anotação (ex.: provas hoje, transferido p/ quinta)") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(status, customNote, rainOrNoField) },
                enabled = !isSaving,
                modifier = Modifier.testTag("confirm_day_adjust_button")
            ) {
                Text(if (isSaving) "Salvando..." else "Salvar")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
