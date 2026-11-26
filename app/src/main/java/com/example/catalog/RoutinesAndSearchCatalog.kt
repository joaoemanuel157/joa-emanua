package com.example.catalog

import com.example.model.AthleteProfile
import com.example.model.CourseModule
import com.example.model.EnglishFootballLesson
import com.example.model.EquipmentMode
import com.example.model.ExerciseDetail
import com.example.model.PositionPlan
import com.example.model.RoutineDayNote
import com.example.model.TrainingSessionDetail
import com.example.model.WeeklyRoutineDay
import com.example.model.WeeklyRoutinePlan

object RoutinesCatalog {

    val templates: List<WeeklyRoutinePlan> = listOf(
        WeeklyRoutinePlan(
            id = "rotina_01_estudante_equilibrada",
            title = "Rotina 01 — Estudante Escolar Equilibrado (3x Semana)",
            targetProfile = "Jovens atletas em idade escolar (manhã na escola, 3 treinos + 2 dias livres)",
            objective = "Evoluir domínio, passe e visão de jogo sem prejudicar estudos, sono nem tempo livre de lazer.",
            daysOrganizationSummary = "Segunda, Quarta e Sexta com sessões de 35–45 min; Terça e Quinta dedicadas a estudo/lazer; Sábado jogo leve ou revisão; Domingo descanso total.",
            hydrationRule = "Manter garrafa de água acessível na escola e beber 150–200 ml a cada 20 minutos durante os treinos.",
            balancedNutritionRule = "Priorizar refeição leve 60–90 min antes do treino (ex.: fruta, pão integral ou arroz/feijão no almoço equilibrado) e evitar treinar em jejum.",
            sleepRule = "Meta de 8h30 a 9h30 de sono por noite para recuperar coordenação motora e atenção escolar.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 01: Base Técnica (Domínio & Passe)",
                terTitle = "Descanso Ativo + Estudos & Tempo Livre",
                quaTitle = "Sessão 04: Condução, Agilidade e Controle",
                quiTitle = "Descanso Físico + Leitura Tática (15 min opcionais)",
                sexTitle = "Sessão 07: Finalização e Controle Orientado",
                sabTitle = "Jogo Reduzido / Treino Livre Divertido",
                domTitle = "Descanso Total & Lazer com Família/Amigos"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_02_casa_sem_equipamentos",
            title = "Rotina 02 — Treino em Casa Sem Equipamentos (4x Curto)",
            targetProfile = "Atletas sem campo próximo ou em semanas chuvosas (sessões de 20–30 min)",
            objective = "Manter sensibilidade com bola (ou reação sem bola), equilíbrio e controle fino em espaço pequeno.",
            daysOrganizationSummary = "Segunda, Terça, Quinta e Sexta com treinos curtos seguros em casa; Quarta, Sábado e Domingo preservados para descanso e recuperação.",
            hydrationRule = "Água fresca por perto antes e após os blocos curtos; pausas de 45 s obrigatórias.",
            balancedNutritionRule = "Lanche leve equilibrado após as aulas antes de iniciar os 25 minutos de prática doméstica.",
            sleepRule = "Evitar treinar muito perto da hora de dormir; finalize ao menos 2h antes do sono.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 02: Fundamentos Sem Equipamentos em Casa",
                terTitle = "Controle Fino em 2x2m + Aula de Inglês",
                quaTitle = "Descanso Completo das Pernas & Estudos",
                quiTitle = "Sessão 03: Agilidade e Reação Sem Bola",
                sexTitle = "Passe Contínuo em Parede Segura + Curso",
                sabTitle = "Jogo Livre ou Passeio Ativo",
                domTitle = "Descanso Total e Organização da Semana"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_03_iniciante_fundamentos",
            title = "Rotina 03 — Iniciante: Construção dos 5 Fundamentos",
            targetProfile = "Iniciantes buscando segurança técnica gradual sem sobrecarga",
            objective = "Construir coordenação, passe rasteiro, domínio simples e condução com ambos os pés.",
            daysOrganizationSummary = "Treinos espaçados em Seg/Qua/Sab com foco qualitativo e 4 dias de descanso ou lazer leve.",
            hydrationRule = "Hidratação constante ao longo do dia e pequenas quantidades antes e durante a sessão.",
            balancedNutritionRule = "Alimentação variada com carboidratos simples e complexos, proteínas, frutas e verduras sem restrições radicais.",
            sleepRule = "Dormir 8h a 9h mantendo horário regular inclusive nos dias sem aula.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 01: Domínio Amortecido & Passe Curto",
                terTitle = "Descanso & Estudos Escolares",
                quaTitle = "Sessão 04: Condução Alternando Dois Pés",
                quiTitle = "Descanso & Lazer Livre",
                sexTitle = "Curso Interativo (Domínio/Passe) — 15 min",
                sabTitle = "Sessão 07: Finalização Colocada Segura",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_04_meia_volante_criativo",
            title = "Rotina 04 — Meio-Campo: Scanning, Giro e Passe Decisivo",
            targetProfile = "Volantes e meias intermediários/avançados",
            objective = "Acelerar leitura 360°, controle orientado entrelinhas e passes quebra-linha.",
            daysOrganizationSummary = "Segunda, Quarta e Sexta focadas no meio-campo; Terça de leitura tática/inglês; Sábado de coletivo; Quinta e Domingo livres.",
            hydrationRule = "200 ml antes do aquecimento + pausas a cada 15–20 min.",
            balancedNutritionRule = "Refeição equilibrada pós-treino combinando proteínas e carboidratos naturais para reposição.",
            sleepRule = "8h a 9h de sono profundo para consolidar decisões rápidas.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 09: Visão 360°, Giro e Transição",
                terTitle = "Descanso Físico + Curso de Visão de Jogo",
                quaTitle = "Sessão 05: Passe Quebra-Linha & Triângulos",
                quiTitle = "Descanso & Tempo Livre Garantido",
                sexTitle = "Sessão 10: Estação Completa de Integração",
                sabTitle = "Jogo Reduzido Aplicando Scanning",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_05_ponta_atacante_1x1",
            title = "Rotina 05 — Ataque: Drible 1x1, Pivô e Finalização",
            targetProfile = "Pontas e atacantes buscando poder de definição",
            objective = "Desenvolver finta corporal, cortes diagonais, jogo de pivô e finalizações variadas.",
            daysOrganizationSummary = "3 treinos específicos no campo/quadra com recuperação muscular entre eles para preservar explosão.",
            hydrationRule = "Repor água ao término de cada bloco de sprints e cortes.",
            balancedNutritionRule = "Frutas, fontes saudáveis de energia e hidratação ao longo de todo o dia.",
            sleepRule = "Descanso noturno completo após treinos com arrancadas curtas.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 06: Drible, Cortes e Condução Rápida",
                terTitle = "Descanso Muscular + Mobilidade Leve (10 min)",
                quaTitle = "Sessão 07: Finalização Colocada, Peito e 1º Toque",
                quiTitle = "Descanso & Estudos",
                sexTitle = "Pivô/Ponta 1x1 + Avaliação de Precisão",
                sabTitle = "Partida / Coletivo",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_06_defesa_lateral_zaga",
            title = "Rotina 06 — Setor Defensivo: Perfil, Cobertura e Saída",
            targetProfile = "Zagueiros e laterais",
            objective = "Consolidar postura defensiva em perfil, cabeceio seguro, cobertura e passe longo/cruzamento.",
            daysOrganizationSummary = "Equilíbrio entre treinos técnicos defensivos, apoios laterais e dias de recuperação.",
            hydrationRule = "Beber água antes de sentir sede em treinos ao ar livre.",
            balancedNutritionRule = "Almoço e lanche equilibrados garantindo energia sem desconforto gástrico antes do campo.",
            sleepRule = "8h a 9h de sono para manter atenção e tempo de reação.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 08: Contenção em Perfil, Cobertura & Saída",
                terTitle = "Descanso + Curso de Marcação/Posicionamento",
                quaTitle = "Lateral Apoio & Cruzamento + Passe Longo",
                quiTitle = "Descanso & Tempo Livre",
                sexTitle = "Sessão 04: Mobilidade, Escada & Passe Quebra-Linha",
                sabTitle = "Jogo Coletivo",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_07_goleiro_completo",
            title = "Rotina 07 — Goleiro: Pegada, Ângulo e Jogo com os Pés",
            targetProfile = "Goleiros em desenvolvimento técnico",
            objective = "Treinar recepção segura ('W' e cesta baixa), quedas progressivas sem impacto excessivo e passes curtos.",
            daysOrganizationSummary = "2 sessões específicas em gramado macio + 1 sessão dedicada ao jogo com os pés + descanso amplo de ombros/quadril.",
            hydrationRule = "Hidratação regular entre todas as séries de recepção e queda.",
            balancedNutritionRule = "Alimentação equilibrada evitando refeições pesadas próximo a exercícios de queda.",
            sleepRule = "Sono reparador de 8h–9h para reflexo e coordenação.",
            days = buildStandardWeekDays(
                segTitle = "Pegada em 'W', Cesta Baixa & Reposição",
                terTitle = "Descanso de Impacto + Aula de Inglês (Goleiro)",
                quaTitle = "Sessão 01: Jogo com os Pés (Domínio & Passe)",
                quiTitle = "Descanso & Estudos",
                sexTitle = "Cobertura Rasteira + Reação Cognitiva",
                sabTitle = "Jogo / Coletivo em Meta",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_08_pe_nao_dominante",
            title = "Rotina 08 — Projeto 4 Semanas: Pé Não Dominante",
            targetProfile = "Qualquer posição buscando tornar-se ambidestro funcional",
            objective = "Reduzir a diferença entre o pé forte e o pé não dominante em passes, domínios e chutes.",
            daysOrganizationSummary = "3 blocos semanais curtos e focados (70% das repetições com o pé mais fraco) sem exaustão.",
            hydrationRule = "Hidratação normal antes e durante os blocos técnicos.",
            balancedNutritionRule = "Refeições regulares equilibradas ao longo da rotina escolar/trabalho.",
            sleepRule = "Sono adequado consolida novos padrões motores no pé não dominante.",
            days = buildStandardWeekDays(
                segTitle = "Passe Contínuo 70% Pé Não Dominante",
                terTitle = "Descanso & Lazer",
                quaTitle = "Slalom Exclusivo de Pé Não Dominante",
                quiTitle = "Descanso & Curso Técnico",
                sexTitle = "Finalização Colocada com Pé Não Dominante",
                sabTitle = "Coletivo tentando usar o pé fraco 2x mais",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_09_semana_provas_pouco_tempo",
            title = "Rotina 09 — Semana de Provas / Agenda Apertada (Micro-Sessões)",
            targetProfile = "Estudantes ou trabalhadores com apenas 15–20 min livres por dia",
            objective = "Manter contato técnico e coordenação com zero estresse de deslocamento, priorizando escola e descanso.",
            daysOrganizationSummary = "Apenas 3 micro-sessões de 15–20 min em casa; foco prioritário nas provas, sono e bem-estar.",
            hydrationRule = "Manter água na mesa de estudos e beber antes/depois dos 15 min de atividade.",
            balancedNutritionRule = "Lanches nutritivos leves para manter energia mental nos estudos e nos micro-treinos.",
            sleepRule = "Prioridade absoluta: não trocar sono por treino em semana de provas.",
            days = buildStandardWeekDays(
                segTitle = "Micro-Sessão 15 min: Controle Fino em Casa",
                terTitle = "Foco Total nos Estudos + Descanso",
                quaTitle = "Micro-Sessão 15 min: Reação Sem Bola",
                quiTitle = "Foco Total nos Estudos + Descanso",
                sexTitle = "Micro-Sessão 20 min: Parede + Curso/Inglês",
                sabTitle = "Lazer Livre com Amigos / Família",
                domTitle = "Descanso Total"
            )
        ),
        WeeklyRoutinePlan(
            id = "rotina_10_pre_temporada_gradual",
            title = "Rotina 10 — Retorno Gradual Após Férias (Sem Lesões)",
            targetProfile = "Atletas voltando após 2+ semanas parados",
            objective = "Readaptar articulações, tornozelos e ritmo técnico com volume moderado e descanso garantido.",
            daysOrganizationSummary = "Início leve com 3 sessões curtas a moderadas evitando sprints máximos nas duas primeiras semanas.",
            hydrationRule = "Atenção extra à hidratação na retomada ao ar livre.",
            balancedNutritionRule = "Retomada regular de horários de alimentação balanceada.",
            sleepRule = "8h30+ para recuperação muscular inicial.",
            days = buildStandardWeekDays(
                segTitle = "Sessão 02: Mobilidade, Equilíbrio & Toque Leve",
                terTitle = "Descanso Completo",
                quaTitle = "Sessão 01: Base Técnica em Ritmo Confortável",
                quiTitle = "Descanso + Leitura do Curso de Tomada de Decisão",
                sexTitle = "Sessão 05: Passe Médio sem Sprints Máximos",
                sabTitle = "Jogo Reduzido Leve (30 min)",
                domTitle = "Descanso Total"
            )
        )
    )

    private fun buildStandardWeekDays(
        segTitle: String,
        terTitle: String,
        quaTitle: String,
        quiTitle: String,
        sexTitle: String,
        sabTitle: String,
        domTitle: String
    ): List<WeeklyRoutineDay> {
        return listOf(
            makeDay("SEG", "Segunda-feira", "17:30 - 18:15", segTitle, 40, false),
            makeDay("TER", "Terça-feira", "Livre / Estudos", terTitle, 0, true),
            makeDay("QUA", "Quarta-feira", "17:30 - 18:15", quaTitle, 40, false),
            makeDay("QUI", "Quinta-feira", "Livre / Estudos", quiTitle, 0, true),
            makeDay("SEX", "Sexta-feira", "17:30 - 18:15", sexTitle, 40, false),
            makeDay("SAB", "Sábado", "09:30 - 10:30", sabTitle, 50, false),
            makeDay("DOM", "Domingo", "Dia todo livre", domTitle, 0, true)
        )
    }

    private fun makeDay(
        key: String,
        name: String,
        window: String,
        title: String,
        minutes: Int,
        rest: Boolean
    ): WeeklyRoutineDay {
        return WeeklyRoutineDay(
            dayKey = key,
            dayName = name,
            suggestedWindow = window,
            focusTitle = title,
            estimatedMinutes = minutes,
            scheduledTraining = if (rest) {
                "Dia reservado para descanso físico, estudos e lazer sem carga de treino intenso."
            } else {
                "$title (~$minutes min incluindo aquecimento e volta à calma)."
            },
            schoolAndCommitments = "Horário escolar e tarefas escolares preservados antes do bloco esportivo.",
            restAndRecovery = if (rest) {
                "Recuperação completa das fibras musculares e redução de sobrecarga em tornozelos e joelhos."
            } else {
                "Respeite 40–60 s entre séries e finalize com 3 min de caminhada e mobilidade leve."
            },
            nutritionAndHydration = "Lanche leve 60 min antes (fruta + carboidrato leve); 150–200 ml de água a cada 20 min; refeição equilibrada após.",
            sleepTarget = "8h30 a 9h de sono de qualidade mantendo horário regular.",
            preTrainingPrep = if (rest) {
                "Organize mochila escolar e materiais do dia seguinte com calma."
            } else {
                "Separe chuteira/tênis, água e materiais 15 min antes; faça 6 min de mobilidade articular."
            },
            materialsOrg = if (rest) "Deixe a bola calibrada para o próximo treino." else "Bola, garrafa d'água e cones/chinelos checados no local seguro.",
            freeTimeNote = "Tempo livre garantido após o treino para família, amigos e descanso mental — futebol não deve ocupar todas as horas livres.",
            alternativeActivity = "Se estiver sem bola, faça 12 min de 'Reação Cognitiva Sem Bola' ou 1 lição do Curso Teórico/Inglês.",
            busyDayAdjustment = "Em dia corrido de trabalho/provas: reduza para uma micro-sessão de 15 min em casa ou transfira para o dia seguinte de reserva.",
            noFieldAdjustment = "Sem campo disponível: adapte o foco para controle fino e parede segura em espaço de 3x3 m.",
            rainAdjustment = "Dia de chuva: substitua campo aberto por treino indoor sem equipamentos (mobilidade + controle fino + aula tática).",
            missedSessionReorg = "Perdeu o treino hoje? Nunca dobre a carga amanhã! Apenas retome o ritmo normal no próximo dia disponível.",
            isRestDay = rest
        )
    }
}

object AthleteRoutineGenerator {

    private val orderedDays = listOf(
        "SEG" to "Segunda-feira",
        "TER" to "Terça-feira",
        "QUA" to "Quarta-feira",
        "QUI" to "Quinta-feira",
        "SEX" to "Sexta-feira",
        "SAB" to "Sábado",
        "DOM" to "Domingo"
    )

    fun buildPersonalizedSchedule(
        profile: AthleteProfile?,
        dayNotes: Map<String, RoutineDayNote>
    ): WeeklyRoutinePlan {
        val activeProfile = profile ?: AthleteProfile()
        // Protect rest days: cap active training days to max 5 even if user selects more, keeping at least 2 recovery/free days
        val requestedDays = activeProfile.trainingDays.map { it.uppercase() }.distinct()
        val activeTrainingDays = if (requestedDays.size > 5) requestedDays.take(5) else requestedDays.ifEmpty { listOf("SEG", "QUA", "SEX") }

        val posDisplay = when (activeProfile.primaryPosition.uppercase()) {
            "GOLEIRO" -> "Goleiro"
            "ZAGUEIRO" -> "Zagueiro"
            "LATERAL" -> "Lateral"
            "VOLANTE" -> "Volante"
            "MEIA" -> "Meia"
            "PONTA" -> "Ponta"
            "ATACANTE" -> "Atacante"
            else -> "Meia"
        }

        val equipLabel = when {
            !activeProfile.hasBall -> "Sem bola (mobilidade, reação e teoria)"
            !activeProfile.hasEquipment -> "Bola + parede/marcas caseiras (Sem Equipamentos)"
            else -> "Bola + cones/pratos/escada (Com Equipamentos)"
        }

        val locationLabel = when (activeProfile.availableLocation.uppercase()) {
            "CASA" -> "Em casa"
            "QUINTAL" -> "Quintal"
            "QUADRA" -> "Quadra"
            "CAMPO" -> "Campo"
            else -> "Quadra/Campo"
        }

        val trainingFocusPool = when {
            !activeProfile.hasBall -> listOf(
                "Sessão 03: Agilidade, Reação e Coordenação (Sem Bola)",
                "Mobilidade Articular + Leitura Tática da Posição ($posDisplay)",
                "Finta Corporal, Desmarque Sem Bola + Inglês do Futebol",
                "Revisão de Curso Técnico + Alongamento Regenerativo"
            )
            !activeProfile.hasEquipment || activeProfile.availableLocation.uppercase() == "CASA" -> listOf(
                "Sessão 02: Fundamentos Sem Equipamentos em Espaço Curto",
                "Sessão 01: Base Técnica (Domínio Amortecido & Passe)",
                "Controle Fino 2x2m + Mecânica de Finalização",
                "Scanning 360° em Casa + Controle de Sola"
            )
            else -> listOf(
                "Sessão 01 / 05: Domínio Orientado e Passe Quebra-Linha ($posDisplay)",
                "Sessão 06 / 07: Condução, Drible e Finalização Aplicada",
                "Sessão 08 / 09: Tática da Posição ($posDisplay) & Transições",
                "Sessão 10: Estação Completa de Integração ($locationLabel)"
            )
        }

        var focusIdx = 0
        val days = orderedDays.map { (dayKey, dayName) ->
            val note = dayNotes[dayKey]
            val isTrainDay = activeTrainingDays.contains(dayKey) && note?.status != "DESCANSO"
            val isRainOrNoField = note?.adjustedForRainOrNoField == true
            val effectiveMinutes = when {
                !isTrainDay -> 0
                isRainOrNoField -> 25
                activeProfile.age <= 12L -> 35
                activeProfile.experienceLevel == "INICIANTE" -> 35
                else -> 45
            }
            val focusTitle = if (!isTrainDay) {
                if (dayKey == "DOM") "Descanso Total & Tempo Livre Protegido"
                else "Descanso Ativo, Escola & Lazer"
            } else if (isRainOrNoField) {
                "Plano Adaptado (Chuva/Sem Campo): Controle Fino e Tática em Casa"
            } else {
                trainingFocusPool[focusIdx++ % trainingFocusPool.size]
            }

            val commuteNote = if (activeProfile.commuteMinutes > 0 && isTrainDay && !isRainOrNoField) {
                "Inclui ~${activeProfile.commuteMinutes} min de deslocamento até $locationLabel."
            } else if (isTrainDay) {
                "Local: $locationLabel (sem tempo extra de deslocamento)."
            } else {
                "Dia livre de deslocamentos esportivos."
            }

            WeeklyRoutineDay(
                dayKey = dayKey,
                dayName = dayName,
                suggestedWindow = if (isTrainDay) activeProfile.preferredTime else "Livre / Estudos",
                focusTitle = focusTitle,
                estimatedMinutes = effectiveMinutes,
                scheduledTraining = if (isTrainDay) {
                    "$focusTitle • Modo: $equipLabel • Duração prática: ~$effectiveMinutes min."
                } else {
                    "Dia protegido para descanso físico, tarefas escolares/profissionais e convivência livre."
                },
                schoolAndCommitments = "Escola: ${activeProfile.schoolSchedule.ifBlank { "Horário preservado" }}. Outros: ${activeProfile.otherCommitments.ifBlank { "Respeitar prioridades pessoais antes do treino" }}.",
                restAndRecovery = if (!isTrainDay) {
                    "Dia essencial de recuperação — o corpo consolida técnica e cresce justamente no descanso."
                } else {
                    "Mantenha pausas de 45–60s entre séries e não treine até exaustão extrema."
                },
                nutritionAndHydration = "Água antes, durante (~150 ml a cada 20 min) e após. Alimentação variada e leve antes do exercício.",
                sleepTarget = if (activeProfile.age <= 17L) "Meta: 8h30 a 9h30 de sono por noite." else "Meta: 7h30 a 8h30 de sono por noite.",
                preTrainingPrep = if (isTrainDay) "$commuteNote Separe água e faça 5–7 min de mobilidade antes de começar." else "Reserve 5 min à noite apenas para organizar a rotina do dia seguinte.",
                materialsOrg = equipLabel,
                freeTimeNote = "Tempo livre preservado! Nunca preencha 100% do dia com obrigações — brincar, ler e relaxar também formam melhores atletas.",
                alternativeActivity = "Sem disposição física hoje? Faça 1 aula teórica (Curso ou Inglês do Futebol) de 10 minutos sem desgaste.",
                busyDayAdjustment = "Dia muito corrido? Reduza para 15 min de Controle Fino em Casa ou troque para seu dia livre seguinte sem culpa.",
                noFieldAdjustment = "Sem acesso a $locationLabel hoje? Ative o modo 'Chuva/Sem Campo' neste dia para treinar em 2x2 m em casa.",
                rainAdjustment = "Choveu? Execute 'Reação Sem Bola' + 1 lição do Curso de Visão de Jogo mantendo o piso seco.",
                missedSessionReorg = "Se perdeu um treino, NÃO faça treino dobrado amanhã. Marque como 'Reagendado' e siga o próximo dia normalmente.",
                isRestDay = !isTrainDay
            )
        }

        return WeeklyRoutinePlan(
            id = "rotina_personalizada_usuario",
            title = "Rotina Personalizada — ${activeProfile.displayName.ifBlank { "Atleta" }} ($posDisplay)",
            targetProfile = "Idade: ${activeProfile.age} anos • Nível: ${activeProfile.experienceLevel} • Local: $locationLabel",
            objective = activeProfile.mainGoal.ifBlank { "Desenvolvimento técnico equilibrado para $posDisplay" },
            daysOrganizationSummary = "${activeTrainingDays.size} dias de prática (${activeTrainingDays.joinToString(", ")}) + ${7 - activeTrainingDays.size} dias protegidos para escola, descanso e lazer.",
            hydrationRule = "Hidratação contínua no dia escolar e durante todas as pausas de treino.",
            balancedNutritionRule = "Refeições regulares equilibradas (frutas, carboidratos, proteínas e legumes), sem dietas restritivas.",
            sleepRule = if (activeProfile.age <= 17L) "8h30–9h30 por noite protegidas — sono é parte inegociável da evolução." else "8h de sono regular.",
            days = days
        )
    }
}

data class SmartSearchResults(
    val query: String,
    val exercises: List<ExerciseDetail> = emptyList(),
    val sessions: List<TrainingSessionDetail> = emptyList(),
    val courses: List<CourseModule> = emptyList(),
    val englishLessons: List<EnglishFootballLesson> = emptyList(),
    val positions: List<PositionPlan> = emptyList(),
    val matchedErrorsAndTips: List<Pair<ExerciseDetail, String>> = emptyList()
) {
    val isEmpty: Boolean
        get() = exercises.isEmpty() && sessions.isEmpty() && courses.isEmpty() &&
            englishLessons.isEmpty() && positions.isEmpty() && matchedErrorsAndTips.isEmpty()
}

object SmartSearchEngine {
    private val intentStopWords = setOf(
        "melhorar", "como", "treinar", "aprender", "fazer", "evoluir",
        "para", "minha", "meu", "mais", "no", "na", "de", "do", "da", "em", "os", "as"
    )

    fun search(rawQuery: String): SmartSearchResults {
        val q = rawQuery.trim().lowercase()
        if (q.length < 2) return SmartSearchResults(query = rawQuery)

        val allTokens = q.split(Regex("\\s+")).filter { it.length >= 2 }
        val tokens = allTokens.filterNot { it in intentStopWords }.ifEmpty { allTokens }
        val normalizedQuery = tokens.joinToString(" ")

        fun matches(text: String): Boolean {
            val low = text.lowercase()
            return low.contains(q) ||
                (normalizedQuery.length >= 2 && low.contains(normalizedQuery)) ||
                tokens.all { low.contains(it) }
        }

        val exercises = ExercisesRepository.allExercises.filter { ex ->
            matches(ex.fullName) || matches(ex.category) || matches(ex.fundamental) ||
                matches(ex.primaryObjective) || matches(ex.generalExplanation) ||
                ex.targetPositions.any { matches(it) } ||
                ex.equipmentMode.label.lowercase().contains(q)
        }

        val errorsAndTips = ExercisesRepository.allExercises.mapNotNull { ex ->
            val errHit = ex.commonErrors.firstOrNull { matches(it) }
            val tipHit = ex.technicalTips.firstOrNull { matches(it) }
            val corrHit = ex.howToCorrectErrors.firstOrNull { matches(it) }
            val bestSnippet = when {
                errHit != null -> "Erro comum: $errHit"
                corrHit != null -> "Correção: $corrHit"
                tipHit != null -> "Dica técnica: $tipHit"
                else -> null
            }
            if (bestSnippet != null) ex to bestSnippet else null
        }

        val sessions = SessionsRepository.allSessions.filter { s ->
            matches(s.name) || matches(s.category) || matches(s.involvedFundamentals) ||
                matches(s.primaryObjective) || matches(s.relatedPosition)
        }

        val courses = CoursesRepository.allCourses.filter { c ->
            matches(c.title) || matches(c.presentation) ||
                c.topics.any { matches(it) } ||
                c.lessons.any { matches(it.title) || matches(it.explanation) }
        }

        val english = EnglishLessonsRepository.allLessons.filter { l ->
            matches(l.titlePt) || matches(l.titleEn) || matches(l.category) ||
                l.keyTerms.any { matches(it.first) || matches(it.third) }
        }

        val positions = PositionsCatalog.allPositions.filter { p ->
            matches(p.position.displayName) || matches(p.presentation) ||
                p.keyFundamentals.any { matches(it) }
        }

        return SmartSearchResults(
            query = rawQuery,
            exercises = exercises,
            sessions = sessions,
            courses = courses,
            englishLessons = english,
            positions = positions,
            matchedErrorsAndTips = errorsAndTips
        )
    }

    fun filterExercises(
        equipmentMode: EquipmentMode? = null,
        onlyWithoutBall: Boolean = false,
        positionFilter: String? = null,
        fundamentalFilter: String? = null
    ): List<ExerciseDetail> {
        return ExercisesRepository.allExercises.filter { ex ->
            (equipmentMode == null || ex.equipmentMode == equipmentMode) &&
                (!onlyWithoutBall || ex.canDoWithoutBall) &&
                (positionFilter == null || ex.targetPositions.any { it.equals(positionFilter, ignoreCase = true) }) &&
                (fundamentalFilter == null || ex.fundamental.contains(fundamentalFilter, ignoreCase = true) || ex.category.contains(fundamentalFilter, ignoreCase = true))
        }
    }
}
