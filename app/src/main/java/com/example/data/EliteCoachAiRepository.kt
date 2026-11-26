package com.example.data

import com.example.model.AthleteProfile
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.content
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

enum class AiExplanationDepth(val label: String, val instruction: String) {
    RESUMO(
        label = "Resumo",
        instruction = "Apresente uma explicação objetiva, clara e organizada em tópicos curtos, mantendo todos os pontos essenciais sem omitir segurança ou execução."
    ),
    COMPLETA(
        label = "Explicação Completa",
        instruction = "Responda de maneira aprofundada e educativa em português brasileiro correto, detalhando cada etapa prática, o porquê tático, erros comuns e critérios de autoavaliação."
    ),
    AVANCADA(
        label = "Explicação Avançada",
        instruction = "Aprofunde em nível de academia de alto rendimento: inclua biomecânica do movimento, leitura prévia (scanning), tomada de decisão sob pressão, adaptações táticas e progressões de treino."
    )
}

class EliteCoachAiRepository {

    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content {
                text(
                    """
                    Você é o ELITE COACH AI da plataforma FOOTBALL ELITE PRO.
                    Regras editoriais obrigatórias:
                    1. Responda sempre em português brasileiro claro, técnico e acessível, explicando termos técnicos quando citados.
                    2. Nunca dê respostas genéricas como "treine bastante para melhorar". Sempre explique O QUE fazer, COMO fazer, POR QUE fazer, qual habilidade é desenvolvida e como acompanhar o aprendizado.
                    3. Nunca faça promessas de profissionalização ou recomende testes máximos ou improvisações perigosas.
                    4. Quando o atleta perguntar como fazer um exercício, estruture OBRIGATORIAMENTE com estas 14 seções:
                       - Objetivo
                       - Preparação
                       - Materiais
                       - Organização
                       - Posição inicial
                       - Execução
                       - Etapas
                       - Dicas
                       - Erros comuns
                       - Correções
                       - Cuidados
                       - Variações
                       - Aplicação em partida
                       - Resumo
                    5. Quando o atleta pedir um treino, monte uma sessão completa e estruturada (Identificação, Preparação, Aquecimento, Parte Principal com pausas e progressões, Aplicação em jogo, Volta à calma, Cuidados e Registro).
                    6. Quando o atleta pedir uma rotina semanal, apresente dias, horários sugeridos, atividades equilibradas com escola/compromissos, descanso obrigatório, hidratação, sono, alternativas para chuva/sem campo e justificativas pedagógicas.
                    """.trimIndent()
                )
            }
        )
    }

    fun askCoachStream(
        question: String,
        depth: AiExplanationDepth,
        profile: AthleteProfile?,
        contextSnippet: String? = null
    ): Flow<String> = flow {
        val profileContext = if (profile != null) {
            """
            Dados do atleta atual:
            - Nome: ${profile.displayName}, Idade: ${profile.age} anos
            - Nível: ${profile.experienceLevel}, Posição principal: ${profile.primaryPosition}
            - Local disponível: ${profile.availableLocation}, Deslocamento: ${profile.commuteMinutes} min
            - Possui bola: ${if (profile.hasBall) "Sim" else "Não"}, Outros equipamentos: ${if (profile.hasEquipment) "Sim" else "Não"}
            - Dias de treino: ${profile.trainingDays.joinToString(", ")}, Horário: ${profile.preferredTime}
            - Escola/Compromissos: ${profile.schoolSchedule} / ${profile.otherCommitments.ifBlank { "Não informado" }}
            - Objetivo principal: ${profile.mainGoal}
            """.trimIndent()
        } else {
            "Perfil ainda não configurado — adapte considerando segurança e progressão gradual."
        }

        val fullPrompt = buildString {
            appendLine("NÍVEL DE EXPLICAÇÃO SOLICITADO: ${depth.label}")
            appendLine(depth.instruction)
            appendLine()
            appendLine(profileContext)
            if (!contextSnippet.isNullOrBlank()) {
                appendLine()
                appendLine("CONTEXTO DA ATIVIDADE SELECIONADA:")
                appendLine(contextSnippet)
            }
            appendLine()
            appendLine("SOLICITAÇÃO DO JOGADOR:")
            appendLine(question)
        }

        val accumulated = StringBuilder()
        withTimeout(60_000L) {
            model.generateContentStream(fullPrompt).collect { chunk ->
                val chunkText = chunk.text.orEmpty()
                if (chunkText.isNotEmpty()) {
                    accumulated.append(chunkText)
                    emit(accumulated.toString())
                }
            }
        }
        if (accumulated.isBlank()) {
            throw IllegalStateException("O Elite Coach AI retornou uma resposta vazia. Tente reformular sua pergunta.")
        }
    }
}
