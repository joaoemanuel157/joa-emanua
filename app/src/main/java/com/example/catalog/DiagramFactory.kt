package com.example.catalog

import com.example.model.DiagramMarker
import com.example.model.DiagramStep
import com.example.model.MarkerKind
import com.example.model.TacticalDiagramSpec

object DiagramFactory {
    fun wallPass(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "WALL_ZONE",
        markers = listOf(
            DiagramMarker("wall", "PAREDE", 0.5f, 0.14f, MarkerKind.WALL),
            DiagramMarker("j1", "J1", 0.5f, 0.72f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("c1", "C1", 0.30f, 0.50f, MarkerKind.CONE),
            DiagramMarker("c2", "C2", 0.70f, 0.50f, MarkerKind.CONE)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Base e Preparação",
                ballStartX = 0.5f, ballStartY = 0.66f,
                ballEndX = 0.5f, ballEndY = 0.66f,
                caption = "J1 ajusta o pé de apoio ao lado da bola e observa o alvo na parede."
            ),
            DiagramStep(
                stepTitle = "2. Passe Firme",
                ballStartX = 0.5f, ballStartY = 0.66f,
                ballEndX = 0.5f, ballEndY = 0.19f,
                caption = "Contato no centro da bola com a parte interna do pé, mantendo tornozelo firme."
            ),
            DiagramStep(
                stepTitle = "3. Leitura e Reajuste",
                ballStartX = 0.5f, ballStartY = 0.19f,
                ballEndX = 0.5f, ballEndY = 0.45f,
                playerMoveFromX = 0.5f, playerMoveFromY = 0.72f,
                playerMoveToX = 0.58f, playerMoveToY = 0.66f,
                caption = "Enquanto a bola volta, J1 checa o espaço lateral e abre o ângulo corporal."
            ),
            DiagramStep(
                stepTitle = "4. Controle Orientado",
                ballStartX = 0.5f, ballStartY = 0.45f,
                ballEndX = 0.64f, ballEndY = 0.58f,
                caption = "Primeiro toque direciona a bola para o lado livre, saindo da linha de pressão."
            ),
            DiagramStep(
                stepTitle = "5. Reinício da Sequência",
                ballStartX = 0.64f, ballStartY = 0.58f,
                ballEndX = 0.5f, ballEndY = 0.19f,
                playerMoveFromX = 0.58f, playerMoveFromY = 0.66f,
                playerMoveToX = 0.5f, playerMoveToY = 0.72f,
                caption = "Novo passe firme mantendo ritmo controlado e alternância de pernas."
            )
        )
    )

    fun orientedControl(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "HALF_PITCH",
        markers = listOf(
            DiagramMarker("m1", "M1", 0.22f, 0.28f, MarkerKind.PLAYER_SUPPORT),
            DiagramMarker("j1", "J1", 0.50f, 0.58f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("d1", "D1", 0.50f, 0.40f, MarkerKind.DEFENDER),
            DiagramMarker("c1", "C1", 0.76f, 0.54f, MarkerKind.CONE),
            DiagramMarker("c2", "C2", 0.78f, 0.25f, MarkerKind.CONE)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Checagem Prévia (Scan)",
                ballStartX = 0.24f, ballStartY = 0.30f,
                ballEndX = 0.24f, ballEndY = 0.30f,
                caption = "J1 olha por cima do ombro antes do passe para localizar D1 e o espaço aberto."
            ),
            DiagramStep(
                stepTitle = "2. Desmarque e Linha de Passe",
                ballStartX = 0.24f, ballStartY = 0.30f,
                ballEndX = 0.45f, ballEndY = 0.55f,
                playerMoveFromX = 0.50f, playerMoveFromY = 0.58f,
                playerMoveToX = 0.54f, playerMoveToY = 0.60f,
                caption = "J1 ajusta o corpo em perfil (meio-giro) para ver bola e campo à frente."
            ),
            DiagramStep(
                stepTitle = "3. Toque Orientado",
                ballStartX = 0.45f, ballStartY = 0.55f,
                ballEndX = 0.68f, ballEndY = 0.50f,
                caption = "Recebe com o pé mais distante da marcação, projetando a bola para o corredor livre."
            ),
            DiagramStep(
                stepTitle = "4. Aceleração Curta",
                ballStartX = 0.68f, ballStartY = 0.50f,
                ballEndX = 0.76f, ballEndY = 0.36f,
                playerMoveFromX = 0.54f, playerMoveFromY = 0.60f,
                playerMoveToX = 0.75f, playerMoveToY = 0.38f,
                caption = "Dois passos rápidos após o controle quebram a linha de D1."
            ),
            DiagramStep(
                stepTitle = "5. Conexão Vertical",
                ballStartX = 0.76f, ballStartY = 0.36f,
                ballEndX = 0.78f, ballEndY = 0.25f,
                caption = "Passe ou condução controlada em direção ao alvo final C2."
            )
        )
    )

    fun dribbleSlalom(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "HALF_PITCH",
        markers = listOf(
            DiagramMarker("j1", "J1", 0.20f, 0.80f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("c1", "C1", 0.35f, 0.65f, MarkerKind.CONE),
            DiagramMarker("c2", "C2", 0.55f, 0.50f, MarkerKind.CONE),
            DiagramMarker("c3", "C3", 0.40f, 0.34f, MarkerKind.CONE),
            DiagramMarker("d1", "D1", 0.68f, 0.24f, MarkerKind.DEFENDER)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Condução Curta Inicial",
                ballStartX = 0.22f, ballStartY = 0.78f,
                ballEndX = 0.33f, ballEndY = 0.67f,
                playerMoveFromX = 0.20f, playerMoveFromY = 0.80f,
                playerMoveToX = 0.31f, playerMoveToY = 0.68f,
                caption = "Toques curtos mantendo a bola próxima ao pé dominante e cabeça erguida."
            ),
            DiagramStep(
                stepTitle = "2. Corte Interno",
                ballStartX = 0.33f, ballStartY = 0.67f,
                ballEndX = 0.52f, ballEndY = 0.52f,
                playerMoveFromX = 0.31f, playerMoveFromY = 0.68f,
                playerMoveToX = 0.50f, playerMoveToY = 0.54f,
                caption = "Baixa o centro de gravidade ao contornar C1 e troca o ritmo."
            ),
            DiagramStep(
                stepTitle = "3. Finta Corporal",
                ballStartX = 0.52f, ballStartY = 0.52f,
                ballEndX = 0.42f, ballEndY = 0.37f,
                playerMoveFromX = 0.50f, playerMoveFromY = 0.54f,
                playerMoveToX = 0.40f, playerMoveToY = 0.38f,
                caption = "Ameaça para fora com o ombro e corta para dentro entre C2 e C3."
            ),
            DiagramStep(
                stepTitle = "4. Ataque ao Espaço",
                ballStartX = 0.42f, ballStartY = 0.37f,
                ballEndX = 0.60f, ballEndY = 0.24f,
                playerMoveFromX = 0.40f, playerMoveFromY = 0.38f,
                playerMoveToX = 0.56f, playerMoveToY = 0.26f,
                caption = "Toque mais longo no espaço livre após superar o cone de referência."
            ),
            DiagramStep(
                stepTitle = "5. Finalização do Circuito",
                ballStartX = 0.60f, ballStartY = 0.24f,
                ballEndX = 0.80f, ballEndY = 0.18f,
                caption = "Controle estável antes do passe ou finalização simulada."
            )
        )
    )

    fun finishing(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "BOX_GOAL",
        markers = listOf(
            DiagramMarker("gol", "GOL", 0.50f, 0.12f, MarkerKind.GOAL),
            DiagramMarker("gk", "G", 0.50f, 0.19f, MarkerKind.DEFENDER),
            DiagramMarker("m1", "M1", 0.20f, 0.52f, MarkerKind.PLAYER_SUPPORT),
            DiagramMarker("j1", "J1", 0.54f, 0.66f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("c1", "C1", 0.48f, 0.46f, MarkerKind.CONE)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Leitura do Goleiro",
                ballStartX = 0.22f, ballStartY = 0.52f,
                ballEndX = 0.22f, ballEndY = 0.52f,
                caption = "J1 identifica a posição do goleiro e escolhe o canto antes de receber."
            ),
            DiagramStep(
                stepTitle = "2. Preparação do Corpo",
                ballStartX = 0.22f, ballStartY = 0.52f,
                ballEndX = 0.46f, ballEndY = 0.56f,
                playerMoveFromX = 0.54f, playerMoveFromY = 0.66f,
                playerMoveToX = 0.49f, playerMoveToY = 0.58f,
                caption = "Aproxima-se da trajetória abrindo o quadril para facilitar o chute."
            ),
            DiagramStep(
                stepTitle = "3. Toque de Ajuste",
                ballStartX = 0.46f, ballStartY = 0.56f,
                ballEndX = 0.54f, ballEndY = 0.44f,
                caption = "Ajeita a bola à frente do corpo em diagonal, fora da linha dos pés."
            ),
            DiagramStep(
                stepTitle = "4. Pé de Apoio e Impacto",
                ballStartX = 0.54f, ballStartY = 0.44f,
                ballEndX = 0.37f, ballEndY = 0.14f,
                caption = "Pé de apoio firme ao lado da bola; tronco levemente inclinado para evitar chute alto."
            ),
            DiagramStep(
                stepTitle = "5. Acompanhamento",
                ballStartX = 0.37f, ballEndY = 0.14f,
                ballStartY = 0.14f, ballEndX = 0.37f,
                playerMoveFromX = 0.49f, playerMoveFromY = 0.58f,
                playerMoveToX = 0.52f, playerMoveToY = 0.44f,
                caption = "Perna acompanha a direção do alvo mantendo equilíbrio até a aterrissagem."
            )
        )
    )

    fun coordination(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "GRID_ZONE",
        markers = listOf(
            DiagramMarker("j1", "J1", 0.25f, 0.78f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("c1", "A1", 0.35f, 0.60f, MarkerKind.CONE),
            DiagramMarker("c2", "A2", 0.50f, 0.50f, MarkerKind.CONE),
            DiagramMarker("c3", "A3", 0.65f, 0.40f, MarkerKind.CONE),
            DiagramMarker("c4", "A4", 0.78f, 0.26f, MarkerKind.CONE)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Base Atlética",
                ballStartX = 0.78f, ballStartY = 0.26f,
                ballEndX = 0.78f, ballEndY = 0.26f,
                playerMoveFromX = 0.25f, playerMoveFromY = 0.78f,
                playerMoveToX = 0.30f, playerMoveToY = 0.70f,
                caption = "Joelhos semiflexionados, peso no antepé e braços coordenados."
            ),
            DiagramStep(
                stepTitle = "2. Apoios Rápidos",
                ballStartX = 0.78f, ballStartY = 0.26f,
                ballEndX = 0.78f, ballEndY = 0.26f,
                playerMoveFromX = 0.30f, playerMoveFromY = 0.70f,
                playerMoveToX = 0.46f, playerMoveToY = 0.54f,
                caption = "Contatos curtos e silenciosos com o solo entre os marcadores."
            ),
            DiagramStep(
                stepTitle = "3. Troca Lateral",
                ballStartX = 0.78f, ballStartY = 0.26f,
                ballEndX = 0.78f, ballEndY = 0.26f,
                playerMoveFromX = 0.46f, playerMoveFromY = 0.54f,
                playerMoveToX = 0.64f, playerMoveToY = 0.42f,
                caption = "Freada estável sem deixar o joelho colapsar para dentro."
            ),
            DiagramStep(
                stepTitle = "4. Saída com Olhar Alto",
                ballStartX = 0.78f, ballStartY = 0.26f,
                ballEndX = 0.78f, ballEndY = 0.26f,
                playerMoveFromX = 0.64f, playerMoveFromY = 0.42f,
                playerMoveToX = 0.74f, playerMoveToY = 0.30f,
                caption = "Acelera mantendo o tronco alinhado e percepção visual do ambiente."
            ),
            DiagramStep(
                stepTitle = "5. Estabilização",
                ballStartX = 0.78f, ballStartY = 0.26f,
                ballEndX = 0.52f, ballEndY = 0.32f,
                caption = "Estabiliza em um apoio ou conclui passe/simulação com equilíbrio."
            )
        )
    )

    fun goalkeeper(title: String): TacticalDiagramSpec = TacticalDiagramSpec(
        title = title,
        pitchMode = "BOX_GOAL",
        markers = listOf(
            DiagramMarker("gol", "GOL", 0.50f, 0.12f, MarkerKind.GOAL),
            DiagramMarker("gk", "G", 0.50f, 0.24f, MarkerKind.PLAYER_PRIMARY),
            DiagramMarker("c1", "E", 0.28f, 0.48f, MarkerKind.CONE),
            DiagramMarker("c2", "D", 0.72f, 0.48f, MarkerKind.CONE),
            DiagramMarker("m1", "L1", 0.50f, 0.68f, MarkerKind.PLAYER_SUPPORT)
        ),
        steps = listOf(
            DiagramStep(
                stepTitle = "1. Posição Expectante",
                ballStartX = 0.50f, ballStartY = 0.66f,
                ballEndX = 0.50f, ballEndY = 0.66f,
                caption = "Goleiro na bissetriz do ângulo, pés na largura dos ombros e mãos à frente."
            ),
            DiagramStep(
                stepTitle = "2. Deslocamento Lateral",
                ballStartX = 0.50f, ballStartY = 0.66f,
                ballEndX = 0.34f, ballEndY = 0.54f,
                playerMoveFromX = 0.50f, playerMoveFromY = 0.24f,
                playerMoveToX = 0.38f, playerMoveToY = 0.25f,
                caption = "Passos curtos sem cruzar os pés acompanhando a mudança de ângulo da bola."
            ),
            DiagramStep(
                stepTitle = "3. Ajuste e Parada",
                ballStartX = 0.34f, ballStartY = 0.54f,
                ballEndX = 0.38f, ballEndY = 0.28f,
                caption = "Para a base milésimos antes do chute/passe para reagir com equilíbrio."
            ),
            DiagramStep(
                stepTitle = "4. Pegada Segura (W)",
                ballStartX = 0.38f, ballEndY = 0.26f,
                ballStartY = 0.28f, ballEndX = 0.38f,
                caption = "Polegares próximos formando 'W' atrás da bola, amortecendo para o peito."
            ),
            DiagramStep(
                stepTitle = "5. Leitura e Reposição",
                ballStartX = 0.38f, ballStartY = 0.26f,
                ballEndX = 0.76f, ballEndY = 0.54f,
                caption = "Levanta rápido e observa corredores laterais para reposição limpa."
            )
        )
    )
}
