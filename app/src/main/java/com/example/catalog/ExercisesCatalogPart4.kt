package com.example.catalog

import com.example.model.DifficultyTier
import com.example.model.EquipmentMode
import com.example.model.ExerciseDetail
import com.example.model.TrainingLocation

object ExercisesCatalogPart4 {
    val exercises: List<ExerciseDetail> = listOf(
        ExerciseDetail(
            id = "ex_cabeceio_tecnico_seguro",
            fullName = "Cabeceio Técnico Direcionado com Controle de Impacto e Aterrissagem",
            category = "Técnico Geral",
            fundamental = "Cabeceio e Jogo Aéreo",
            primaryObjective = "Executar cabeceio direcionado com a região frontal da testa mantendo olhos abertos, pescoço firme e aterrissagem segura.",
            secondaryObjectives = listOf(
                "Corrigir o reflexo de fechar os olhos no contato",
                "Direcionar bolas para baixo (ofensivo) e para as laterais (defensivo)",
                "Proteger a região cervical com ativação do tronco"
            ),
            generalExplanation = "Partindo de autolançamento suave com as mãos a 1 metro de altura, o jogador realiza movimento curto de tronco à frente e ataca a bola com a testa mantendo os olhos abertos em direção ao alvo.",
            footballImportance = "Cabeceios direcionados decidem duelos defensivos na área e finalizações de cruzamentos.",
            realGameRelation = "Corte defensivo de escanteio afastando para as laterais ou cabeceio ofensivo direcionado para o chão.",
            targetPositions = listOf("Zagueiro", "Atacante", "Volante", "Lateral"),
            recommendedLevel = DifficultyTier.INTERMEDIARIO,
            prerequisites = "Mobilidade de pescoço e tronco, além de bola calibrada corretamente (não dura em excesso).",
            requiredMaterials = "1 bola bem calibrada (não excessivamente cheia) e parede segura ou alvo.",
            noEquipmentAlternative = "Sem parede/alvo, pratique apenas o autolançamento baixo e recepção nas mãos após o toque suave (sem impacto forte repetitivo).",
            requiredSpace = "Área livre de 4 m x 4 m.",
            environmentPrep = "Superfície macia ou plana; utilize bola macia/pressão adequada e respeite limite baixo de repetições.",
            initialOrganization = "Posicione-se a 2,5 m de uma parede ou alvo seguro segurando a bola com as duas mãos.",
            initialBodyPosition = "Um pé ligeiramente à frente do outro para base estável; abdômen firme e pescoço alinhado.",
            footPlacement = "Base em diagonal oferecendo estabilidade para o movimento para frente do tronco.",
            ballPlacement = "Lançada suavemente com as mãos 50 cm acima e à frente da testa.",
            gazeOrientation = "Olhos abertos acompanhando a bola exatamente até o contato com a testa.",
            step1 = "Lance a bola suavemente para cima a cerca de 50 cm à frente da linha do rosto.",
            step2 = "Incline levemente os ombros para trás preparando o arco curto do tronco (sem jogar o pescoço solto).",
            step3 = "Ataque a bola à frente com a região frontal plana da testa (linha acima das sobrancelhas, nunca no topo da cabeça).",
            step4 = "Mantenha os olhos abertos mirando a base da parede (cabeceio para baixo) ou a lateral.",
            step5 = "Recupere a bola nas mãos após o retorno e faça pausa breve antes da repetição seguinte.",
            movementContinuation = "Alterne o pé dianteiro da base entre direita e esquerda.",
            activityCompletion = "Solte suavemente ombros e trapézio com respiração calma.",
            estimatedMinutes = 10,
            recommendedReps = "3 séries de apenas 6 cabeceios técnicos suaves (volume reduzido intencionalmente para segurança).",
            intervalsAndPauses = "60 segundos de pausa entre séries.",
            executionRhythm = "Calmo, controlado e técnico — nunca force impacto excessivo.",
            safetyPrecautions = "Para atletas jovens, mantenha volume baixo, bola bem calibrada (levemente macia) e zero impacto de lançamentos fortes. Interrompa imediatamente diante de qualquer tontura ou desconforto.",
            commonErrors = listOf(
                "Fechar os olhos antes de a bola chegar",
                "Acertar a bola com o topo da cabeça ou nariz",
                "Esperar a bola cair passivamente em vez de atacá-la"
            ),
            howToIdentifyErrors = listOf(
                "A bola sobe sem direção ou causa desconforto no topo da cabeça."
            ),
            howToCorrectErrors = listOf(
                "Lance bem baixo no início olhando um ponto desenhado na bola até o contato.",
                "Use a testa firme ativando abdômen para conduzir o tronco à frente."
            ),
            technicalTips = listOf(
                "Cabecear bem é movimento de tronco inteiro, não apenas de pescoço."
            ),
            beginnerVariation = "Segure a bola com as mãos à frente da testa e toque suavemente para sentir o ponto exato de contato sem impacto.",
            intermediateVariation = "Autolançamento baixo (50 cm) direcionando para alvo baixo na parede.",
            advancedVariation = "Deslocamento curto de 1 passo à frente + salto baixo + cabeceio direcionado para lateral.",
            smallSpaceAlternative = "Pratique em qualquer área segura de 2,5 m x 2,5 m com toques bem leves.",
            largeSpaceAlternative = "Em campo, combine movimentação de entrada na marca do pênalti antes do autolançamento suave.",
            matchApplication = "Afastar cruzamentos para fora da zona central e cabecear para o chão no ataque.",
            gameSituationExample = "Zagueiro antecipa cruzamento e cabeceia firme com a testa direcionando a bola para a linha lateral longe da meia-lua.",
            selfEvaluationGuide = "Verifique se manteve os olhos abertos e acertou exclusivamente a parte plana da testa.",
            whatToObserve = "Ponto de contato exato na testa e estabilidade dos pés.",
            howToRecord = "Registre duração curta, conforto total e precisão de direção.",
            howToTrackProgress = "Priorize qualidade de direção e olhos abertos, nunca aumento brusco de força.",
            nextRecommendedExerciseId = "ex_zagueiro_perfil_cobertura",
            keyTakeawaysSummary = "Cabeceio seguro usa testa plana, olhos abertos, tronco ativo e volume controlado.",
            completionChecklist = listOf(
                "Usei bola calibrada adequadamente e volume seguro",
                "Mantive olhos abertos até o contato",
                "Acertou com a região frontal da testa",
                "Registrei a atividade"
            ),
            equipmentMode = EquipmentMode.SEM_EQUIPAMENTOS,
            supportedLocations = listOf(TrainingLocation.QUINTAL, TrainingLocation.QUADRA, TrainingLocation.CAMPO),
            canDoWithoutBall = false,
            diagram = DiagramFactory.finishing("Cabeceio Técnico Direcionado")
        ),
        ExerciseDetail(
            id = "ex_volante_fechamento_linha_passe",
            fullName = "Volante: Fechamento de Linha de Passe e Basculação Central",
            category = "Planos por Posição",
            fundamental = "Posicionamento e Proteção Defensiva",
            primaryObjective = "Aprender a fechar a linha de passe vertical para o camisa 10 adversário sem sair afobado da zona de proteção.",
            secondaryObjectives = listOf(
                "Usar a 'sombra de cobertura' (cover shadow) atrás de si",
                "Deslocar lateralmente em basculação acompanhando a circulação da bola",
                "Comunicar ajustes aos zagueiros e laterais"
            ),
            generalExplanation = "Em um corredor de 10 metros à frente de dois cones que representam a entrada da área, o volante desliza lateralmente acompanhando a posição imaginária da bola nos corredores, mantendo sempre a linha entre a bola e o cone do meia central bloqueada.",
            footballImportance = "Um volante bem posicionado evita que a bola chegue entrelinhas, protegendo toda a última linha defensiva sem precisar correr desesperadamente.",
            realGameRelation = "Defesa em bloco médio quando o adversário circula a bola entre zagueiro esquerdo, volante e lateral.",
            targetPositions = listOf("Volante", "Meia", "Zagueiro"),
            recommendedLevel = DifficultyTier.INTERMEDIARIO,
            prerequisites = "Postura defensiva em perfil e noção básica de marcação.",
            requiredMaterials = "5 cones (3 marcando origem da bola à frente e 2 formando o cone/zona do meia atrás).",
            noEquipmentAlternative = "Sem cones, use chinelos ou marcas no chão e execute em quintal/sala ampla.",
            requiredSpace = "Área de 10 m x 6 m.",
            environmentPrep = "Espaço plano e livre de obstáculos.",
            initialOrganization = "3 cones à frente (Esquerda, Centro, Direita) a 5 metros; 1 cone atrás representando o meia adversário a ser ocultado.",
            initialBodyPosition = "Base média-baixa, tronco alinhado em leve diagonal, braços equilibrados.",
            footPlacement = "Deslizamento lateral rápido sem cruzar os pés (passos curtos de basculação).",
            ballPlacement = "Exercício tático-coordenativo com foco sem bola (pode incluir passe final após interceptação).",
            gazeOrientation = "Alterna olhar nos cones da frente (portador da bola) e checagem por cima do ombro do cone atrás (meia rival).",
            step1 = "Imagine a bola no cone frontal esquerdo; posicione-se na linha reta entre esse cone e o meia atrás de você.",
            step2 = "Olhe brevemente por cima do ombro para confirmar que você está tampando o passe vertical para o meia.",
            step3 = "Simule mudança da bola para o cone central: desloque em basculação curta de 2 metros mantendo o corpo em meio-perfil.",
            step4 = "Simule mudança para o cone frontal direito: deslize para fechar o novo ângulo de passe entrelinhas.",
            step5 = "A cada 3 basculações, execute passo rápido de interceptação à frente e devolva em passe ou simule giro de transição.",
            movementContinuation = "Mantenha postura baixa e constante durante todo o deslocamento.",
            activityCompletion = "Alongue adutores e panturrilhas por 30 segundos.",
            estimatedMinutes = 15,
            recommendedReps = "4 séries de 45 segundos de basculação ativa + leitura visual.",
            intervalsAndPauses = "40 segundos de pausa entre séries.",
            executionRhythm = "Contínuo na basculação, rápido no scan por cima do ombro.",
            safetyPrecautions = "Evite deslizar em pisos escorregadios; mantenha os pés sob o quadril.",
            commonErrors = listOf(
                "Correr direto em direção à bola deixando o centro escancarado atrás",
                "Esquecer de olhar por cima do ombro para saber onde está o meia rival",
                "Cruzar os pés ficando lento para trocar de lado"
            ),
            howToIdentifyErrors = listOf(
                "Há um corredor reto aberto entre o cone da bola e o cone do meia atrás de você."
            ),
            howToCorrectErrors = listOf(
                "Imagine uma corda invisível ligando a bola ao meia rival — mantenha seu corpo sempre cortando essa corda."
            ),
            technicalTips = listOf(
                "Se o passe não puder passar por você, o adversário será obrigado a tocar para o lado onde seu time pressiona."
            ),
            beginnerVariation = "Execute em ritmo de caminhada rápida checando o alinhamento a cada parada.",
            intermediateVariation = "Deslocamento contínuo com checagem de ombro obrigatória em cada troca.",
            advancedVariation = "Inclua sinal sonoro/visual de passe vertical para reagir na interceptação e acelerar.",
            smallSpaceAlternative = "Reduza a largura de basculação para 3 metros em casa.",
            largeSpaceAlternative = "Em campo real, use largura de 18 metros (largura da área) com bola real circulando.",
            matchApplication = "Proteger a entrada da área e induzir o adversário a jogar pelos lados.",
            gameSituationExample = "Zagueiro rival tenta achar o camisa 10 no meio, mas o volante ajusta 2 passos lateralmente e bloqueia o ângulo sem dar o bote.",
            selfEvaluationGuide = "Avalie se durante as trocas você manteve o olhar ativo tanto na frente quanto atrás.",
            whatToObserve = "Alinhamento na linha de passe e frequência de checagens de ombro.",
            howToRecord = "Anote duração e dificuldade em manter base baixa nas séries finais.",
            howToTrackProgress = "Observe nos jogos reais quantos passes centrais adversários passaram a ser bloqueados ou desviados.",
            nextRecommendedExerciseId = "ex_volante_meia_transicao_360",
            keyTakeawaysSummary = "Basculação inteligente + checagem de ombro bloqueiam o centro do campo com menos desgaste físico.",
            completionChecklist = listOf(
                "Mantive meu corpo na linha entre bola e meia atrás",
                "Realizei checagens rápidas por cima do ombro",
                "Não cruzei os pés na basculação",
                "Registrei a sessão"
            ),
            equipmentMode = EquipmentMode.SEM_EQUIPAMENTOS,
            supportedLocations = listOf(TrainingLocation.CASA, TrainingLocation.QUINTAL, TrainingLocation.QUADRA, TrainingLocation.CAMPO),
            canDoWithoutBall = true,
            diagram = DiagramFactory.coordination("Volante: Basculação e Fechamento Central")
        ),
        ExerciseDetail(
            id = "ex_drible_chapeu_baixo_rolagem",
            fullName = "Drible de Corte em Movimento com Troca Rápida de Pé (Croqueta)",
            category = "Drible",
            fundamental = "Drible",
            primaryObjective = "Executar a troca lateral rápida da bola de um pé para o outro (la croqueta) em movimento para superar o bote frontal do marcador.",
            secondaryObjectives = listOf(
                "Desenvolver timing exato do toque lateral antes do alcance da perna do marcador",
                "Combinar toque lateral com aceleração imediata em linha diagonal",
                "Fortalecer controle bilateral em espaço curto"
            ),
            generalExplanation = "Conduzindo frontalmente em direção a um marcador simulado, o jogador usa a parte interna de um pé para deslizar a bola lateralmente até a parte interna do outro pé, que imediatamente empurra para frente fora da linha do defensor.",
            footballImportance = "Um dos dribles mais eficientes e limpos do futebol moderno por proteger a bola entre os pés e funcionar até em espaços mínimos.",
            realGameRelation = "Meia ou ponta vencendo um volante que estica a perna para tentar o desarme frontal.",
            targetPositions = listOf("Meia", "Ponta", "Atacante", "Volante", "Lateral"),
            recommendedLevel = DifficultyTier.INTERMEDIARIO,
            prerequisites = "Condução curta e controle bilateral básico.",
            requiredMaterials = "1 bola e 2 cones (marcador frontal + referência de saída).",
            noEquipmentAlternative = "Use um chinelo ou garrafa no chão como marcador frontal.",
            requiredSpace = "Área de 6 m x 4 m.",
            environmentPrep = "Superfície firme e nivelada.",
            initialOrganization = "Cone marcador a 3 metros à sua frente.",
            initialBodyPosition = "Tronco ligeiramente inclinado à frente com centro de gravidade baixo.",
            footPlacement = "Pés rápidos em base média para permitir transferência limpa de peso de uma perna para a outra.",
            ballPlacement = "Bola conduzida no centro entre os dois pés antes do cone.",
            gazeOrientation = "Observe o cone marcador por visão periférica mantendo controle visual da distância.",
            step1 = "Conduza em velocidade moderada diretamente até 1,2 metro do cone marcador.",
            step2 = "Ameace desacelerar um instante antes de o marcador dar o bote.",
            step3 = "Toque a bola lateralmente com a parte interna do pé direito na direção do pé esquerdo (deslocamento lateral de ~50 cm).",
            step4 = "Sem deixar a bola parar, receba com a parte interna do pé esquerdo já empurrando-a em diagonal para frente passando ao lado do cone.",
            step5 = "Acelere 3 passos explosivos após passar o marcador; repita iniciando da esquerda para a direita.",
            movementContinuation = "Retorne caminhando em recuperação antes da série oposta.",
            activityCompletion = "Solte tornozelos e adutores.",
            estimatedMinutes = 15,
            recommendedReps = "4 séries de 8 execuções (4 direita->esquerda, 4 esquerda->direita).",
            intervalsAndPauses = "40 segundos entre séries.",
            executionRhythm = "Aproximação controlada -> 'tá-tá' rápido entre os pés -> arrancada explosiva.",
            safetyPrecautions = "Mantenha joelhos destravados para evitar torções durante a troca lateral rápida.",
            commonErrors = listOf(
                "Passar a bola devagar demais no toque lateral deixando exposta",
                "Fazer o movimento muito longe do cone (2,5 m) ou colado demais (40 cm)",
                "Não acelerar no segundo toque"
            ),
            howToIdentifyErrors = listOf(
                "A bola bate no cone ou não muda suficientemente de corredor para escapar."
            ),
            howToCorrectErrors = listOf(
                "Execute os dois toques em ritmo 'tá-tá' rápido a cerca de 1,2 metro do obstáculo."
            ),
            technicalTips = listOf(
                "O segundo pé não para a bola — ele já entra em ângulo diagonal para frente acelerando sua passada."
            ),
            beginnerVariation = "Pratique o ritmo 'tá-tá' parado no lugar antes de adicionar corrida.",
            intermediateVariation = "Condução moderada + croqueta em 1,2 m + aceleração.",
            advancedVariation = "Combine croqueta seguida imediatamente de passe ou finalização.",
            smallSpaceAlternative = "Perfeito para espaços de 3 m x 3 m em casa/quintal.",
            largeSpaceAlternative = "Execute em velocidade maior após condução de 6 metros.",
            matchApplication = "Passar por defensores que chegam de frente em espaços apertados.",
            gameSituationExample = "Meia avança na entrada da área, zagueiro dá o passo para bloquear e o meia desliza a bola de um pé ao outro saindo livre para chutar.",
            selfEvaluationGuide = "Avalie se o segundo toque já empurrou a bola limpa ao lado do cone sem pausas.",
            whatToObserve = "Sincronia entre os dois pés e distância correta de ataque ao marcador.",
            howToRecord = "Anote fluidez dos dois lados (D->E e E->D).",
            howToTrackProgress = "Acompanhe aumento de velocidade sem perder a bola lateralmente.",
            nextRecommendedExerciseId = "ex_drible_cortes_duplos_ritmo",
            keyTakeawaysSummary = "Troca rápida interna-interna ('tá-tá') na distância certa supera o bote frontal mantendo a bola protegida.",
            completionChecklist = listOf(
                "Treinei D->E e E->D igualmente",
                "Ataquei o cone na distância correta (~1,2 m)",
                "Acelerei no segundo toque",
                "Registrei observações no histórico"
            ),
            equipmentMode = EquipmentMode.SEM_EQUIPAMENTOS,
            supportedLocations = listOf(TrainingLocation.CASA, TrainingLocation.QUINTAL, TrainingLocation.QUADRA, TrainingLocation.CAMPO),
            canDoWithoutBall = false,
            diagram = DiagramFactory.dribbleSlalom("Drible de Troca Rápida (Croqueta)")
        )
    )
}
