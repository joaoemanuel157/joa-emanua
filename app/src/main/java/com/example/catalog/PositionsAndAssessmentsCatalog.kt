package com.example.catalog

import com.example.model.AssessmentGuide
import com.example.model.PlayerPosition
import com.example.model.PositionPlan

object PositionsCatalog {
    val allPositions: List<PositionPlan> = listOf(
        PositionPlan(
            position = PlayerPosition.GOLEIRO,
            presentation = "O goleiro é o guardião da meta e o primeiro armador da equipe. Hoje atua como último defensor na cobertura de bolas longas e primeiro construtor com os pés.",
            fieldFunctions = "Defender a meta, organizar a linha defensiva por comunicação clara, controlar a profundidade atrás dos zagueiros e iniciar transições ofensivas com mãos ou pés.",
            responsibilities = "Proteção do gol sem conceder rebotes centrais, leitura de cruzamentos, saída limpa sob pressão e comando vocal constante da defesa.",
            keyFundamentals = listOf("Posição expectante", "Pegada em 'W'", "Cesta baixa", "Queda lateral segura", "Reposição com mãos e pés", "Jogo com os pés"),
            technicalSkills = "Encaixe limpo sem rebote, queda progressiva protegendo ombros, passe curto sob pressão e lançamento longo direcionado.",
            tacticalKnowledge = "Controle da bissetriz (alinhamento entre bola e centro do gol), leitura do ponto futuro em cruzamentos e altura da linha defensiva.",
            offBallMovement = "Ajustes constantes de profundidade acompanhando onde a bola está: quanto mais longe a bola, mais adiantado para cobrir lançamentos; quanto mais perto, mais fechado na meta.",
            positioning = "Nunca ficar colado na linha de gol quando a bola está no meio-campo; ajustar o passo lateral antes do chute.",
            decisionMaking = "Saber quando sair da área para cortar lançamento, quando encaixar vs espalmar para fora da área e quando acelerar ou acalmar a reposição.",
            commonErrors = listOf("Continuar andando no momento exato do chute", "Espalmar bolas para o meio da área", "Ficar em silêncio sem orientar a zaga"),
            howToLearnRole = "Construir primeiro base expectante e pegada em 'W', depois evoluir para deslocamentos curtos, quedas em piso macio e passe com os dois pés.",
            recommendedExerciseIds = listOf("ex_goleiro_pegada_w_reposicao", "ex_goleiro_cobertura_rasteira", "ex_passe_parede_orientado", "ex_coord_barreiras_equilibrio"),
            weeklyTrainingFocus = "2 sessões específicas de recepção/quedas em gramado + 1 sessão integrada de jogo com os pés e leitura.",
            gameSituations = "1x1 saindo rápido para fechar ângulo; bola parada lateral exigindo decisão entre sair de soco ou segurar a linha; tiro de meta curto sob marcação alta.",
            educationalEvaluations = "Avaliar percentual de encaixes limpos sem rebote, precisão das reposições para laterais e clareza na comunicação defensiva.",
            evolutionPlan = "Fase 1: Base e pegada em 'W'. Fase 2: Deslocamento lateral e cesta baixa. Fase 3: Quedas seguras e jogo com os pés sob pressão."
        ),
        PositionPlan(
            position = PlayerPosition.ZAGUEIRO,
            presentation = "O zagueiro sustenta a segurança central da equipe e dita o ritmo inicial da construção desde o campo defensivo.",
            fieldFunctions = "Proteger a área central, realizar coberturas mútuas entre lateral e dupla de zaga, vencer duelos aéreos e conectar passes verticais limpos.",
            responsibilities = "Manter compactação com a linha defensiva, temporizar contra-ataques sem dar o bote precipitado e garantir saída de bola segura.",
            keyFundamentals = listOf("Contenção em perfil", "Cobertura", "Antecipação", "Cabeceio defensivo", "Passe quebra-linha", "Inversão de corredor"),
            technicalSkills = "Desarme limpo no tempo certo, domínio orientado com o pé distante, passe tenso pelo meio e lançamento diagonal.",
            tacticalKnowledge = "Leitura da linha de impedimento, balanço de cobertura (quando um zagueiro sobe, o outro fecha as costas) e identificação de superioridade na saída.",
            offBallMovement = "Recuo rápido em perfil quando o portador adversário tem espaço para lançar; avanço coordenado quando a bola é atrasada.",
            positioning = "Corpo em perfil aberto enxergando bola, atacante direto e companheiro de cobertura ao mesmo tempo.",
            decisionMaking = "Decidir entre antecipar uma bola curta ou temporizar recuando; escolher entre passe vertical entre linhas ou circulação segura pelo lateral/goleiro.",
            commonErrors = listOf("Dar o bote de frente com pés paralelos", "Correr junto para a mesma bola que o companheiro", "Arriscar dribles desnecessários como último homem"),
            howToLearnRole = "Treinar postura lateralizada e frenagem a 1,5 m, evoluir para coberturas e consolidar passes tensos com ambos os pés.",
            recommendedExerciseIds = listOf("ex_zagueiro_perfil_cobertura", "ex_passe_quebra_linha", "ex_cabeceio_tecnico_seguro", "ex_passe_longo_inversao_segura"),
            weeklyTrainingFocus = "2 sessões focando perfil defensivo, jogo aéreo seguro e passes de saída + 1 sessão de leitura tática.",
            gameSituations = "Duelo 1x1 aberto em transição adversária; saída contra 2 atacantes pressionando; defesa de cruzamento na pequena área.",
            educationalEvaluations = "Avaliar tranquilidade no primeiro passe após recuperação e manutenção de perfil sem cruzar as pernas.",
            evolutionPlan = "Fase 1: Base em perfil e passe curto seguro. Fase 2: Antecipação e jogo aéreo direcionado. Fase 3: Passe quebra-linha e liderança da linha."
        ),
        PositionPlan(
            position = PlayerPosition.LATERAL,
            presentation = "O lateral conecta defesa e ataque pelos corredores, exigindo equilíbrio entre marcação nas beiradas, apoio na construção e chegada ao fundo.",
            fieldFunctions = "Fechar o corredor lateral na defesa, fazer cobertura diagonal na segunda trave quando a bola está do outro lado e dar amplitude ou apoio interno no ataque.",
            responsibilities = "Evitar cruzamentos fáceis do ponta rival, oferecer linha de passe segura aos zagueiros e escolher cruzamentos eficientes ao chegar no terço final.",
            keyFundamentals = listOf("Marcação lateral", "Cobertura de segunda trave", "Controle orientado", "Ultrapassagem", "Cruzamento e passe atrás", "Recomposição"),
            technicalSkills = "Domínio com o pé distante na linha lateral, condução em velocidade, cruzamento variado (rasteiro para trás e meia altura) e passe por dentro.",
            tacticalKnowledge = "Quando dobrar por fora do ponta vs quando apoiar por dentro como volante extra; ajuste de distância com o zagueiro do mesmo lado.",
            offBallMovement = "Subidas coordenadas no timing certo (não subir junto com o ponta para não congestionar o mesmo espaço) e retorno em diagonal para o centro na perda da bola.",
            positioning = "Na fase defensiva lado oposto, fecha próximo à linha do zagueiro protegendo o espaço nas costas; com bola, dá largura e ângulo de passe.",
            decisionMaking = "Saber a hora de apoiar no ataque sem deixar a defesa exposta; escolher entre cruzamento direto, passe atrás (cut-back) ou retorno de posse.",
            commonErrors = listOf("Deixar o ponta cortar para dentro fácil sem proteger o eixo", "Cruzar no automático sem olhar a área", "Demorar a fechar por dentro quando a bola está no lado oposto"),
            howToLearnRole = "Praticar recepção colada à linha com pé distante, postura de contenção lateral e precisão de passe rasteiro após corrida.",
            recommendedExerciseIds = listOf("ex_lateral_apoio_cruzamento", "ex_dominio_rasteiro_pe_distante", "ex_controle_orientado_parede_giro", "ex_conducao_velocidade_espaco"),
            weeklyTrainingFocus = "1 sessão de apoio/cruzamento e velocidade + 1 sessão de domínio sob pressão lateral + 1 sessão de coordenação e recomposição.",
            gameSituations = "Saída de pressão perto da bandeira; cobertura de inversão longa na segunda trave; ultrapassagem em velocidade no último terço.",
            educationalEvaluations = "Medir acerto de cruzamentos para zonas definidas e qualidade do controle com pé distante.",
            evolutionPlan = "Fase 1: Recepção protegida e contenção 1x1. Fase 2: Timing de ultrapassagem e passe atrás. Fase 3: Apoio interior e leitura de transição."
        ),
        PositionPlan(
            position = PlayerPosition.VOLANTE,
            presentation = "O volante é o eixo de equilíbrio do time: protege a entrada da área, dá fluidez à saída de bola e conecta defesa ao ataque.",
            fieldFunctions = "Bloquear passes centrais adversários, cobrir subidas de laterais, oferecer apoio constante ao portador da bola e ditar o ritmo da posse.",
            responsibilities = "Manter postura de leitura 360° (scanning), evitar faltas perigosas na meia-lua e garantir passes limpos na primeira ação pós-recuperação.",
            keyFundamentals = listOf("Basculação e cobertura", "Scanning 360°", "Controle orientado e giro", "Passe curto e médio", "Transição defensiva/ofensiva"),
            technicalSkills = "Giro rápido sob pressão, passe vertical entre linhas, interceptação equilibrada e inversão de corredor.",
            tacticalKnowledge = "Controle do espaço à frente dos zagueiros, leitura de quando pressionar a bola vs quando proteger o passe entrelinhas.",
            offBallMovement = "Desmarques curtos formando triângulos de saída com os zagueiros e laterais; basculação lateral constante na defesa.",
            positioning = "Sempre entre linhas adversárias com corpo aberto em diagonal para ver companheiros à frente e atrás.",
            decisionMaking = "Identificar instantaneamente se pode girar ao receber ou se precisa jogar de primeira para um companheiro de frente.",
            commonErrors = listOf("Receber sem olhar por cima do ombro antes", "Correr atrás da bola deixando a meia-lua desprotegida", "Forçar passes verticais difíceis quando o jogo pede paciência"),
            howToLearnRole = "Consolidar scanning 360°, giro de 180° e basculação de proteção central.",
            recommendedExerciseIds = listOf("ex_volante_fechamento_linha_passe", "ex_volante_meia_transicao_360", "ex_tatica_scanning_visao_360", "ex_controle_orientado_giro"),
            weeklyTrainingFocus = "2 sessões de controle orientado/scanning e transição + 1 sessão de basculação e passe longo/médio.",
            gameSituations = "Receber pressionado de costas na saída de bola; bloquear contra-ataque centralizando; virar o jogo para o lado livre.",
            educationalEvaluations = "Avaliar taxa de checagens visuais antes da recepção e limpeza do passe logo após recuperar a posse.",
            evolutionPlan = "Fase 1: Passe seguro e basculação. Fase 2: Scanning constante e giro 180°. Fase 3: Controle de ritmo e passe quebra-linha."
        ),
        PositionPlan(
            position = PlayerPosition.MEIA,
            presentation = "O meia é o cérebro criativo entre as linhas: encontra espaços invisíveis, acelera a jogada com inteligência e cria finalizações.",
            fieldFunctions = "Circular entre volantes e zagueiros adversários, conectar setores, criar superioridade numérica no centro e assistir ou finalizar com precisão.",
            responsibilities = "Manter visão periférica apurada, cuidar da posse em zonas congestionadas e produzir decisões criativas sem perder objetividade.",
            keyFundamentals = listOf("Visão de jogo", "Controle orientado", "Passe decisivo", "Finta pré-contato", "Condução curta", "Finalização de média distância"),
            technicalSkills = "Primeiro toque em 45°/90°, drible curto em espaço reduzido, passe filtrado na medida e finalização colocada.",
            tacticalKnowledge = "Ocupação dos espaços entrelinhas (bolsões entre zaga e meio), timing de aproximação ao atacante e compensação quando o volante avança.",
            offBallMovement = "Movimentação sutil às costas da linha de meio-campo rival, evitando ficar alinhado atrás do marcador (sair da sombra do adversário).",
            positioning = "Em perfil aberto constante nos corredores internos (meio-espaços) pronto para receber e acelerar.",
            decisionMaking = "Escolher entre passe em profundidade, tabela rápida, drible para atrair marcador ou finalização colocada da entrada da área.",
            commonErrors = listOf("Esconder-se atrás da linha do marcador", "Segurar demais a bola perdendo a janela do passe filtrado", "Chutar sempre com força sem colocação"),
            howToLearnRole = "Trabalhar intensamente controle orientado em espaços pequenos, fintas antes do toque e precisão de passe em profundidade.",
            recommendedExerciseIds = listOf("ex_meia_criatividade_passe_entrelinhas", "ex_primeiro_toque_entre_linhas", "ex_tatica_scanning_visao_360", "ex_finalizacao_precisao_canto"),
            weeklyTrainingFocus = "2 sessões de criação entrelinhas e controle fino + 1 sessão de finalização e passe curto dinâmico.",
            gameSituations = "Receber nas costas dos volantes rivais e filtrar passe; tabelar na meia-lua; organizar contra-ataque em velocidade.",
            educationalEvaluations = "Medir acerto de passes em janela estreita com peso adequado e taxa de recepções em perfil aberto.",
            evolutionPlan = "Fase 1: Primeiro toque e passe curto. Fase 2: Scanning e finta pré-contato. Fase 3: Passe decisivo e controle total do último terço."
        ),
        PositionPlan(
            position = PlayerPosition.PONTA,
            presentation = "O ponta é o desequilibrador de velocidade e 1x1 pelos lados, responsável por alargar a defesa rival e atacar a área em diagonal.",
            fieldFunctions = "Dar amplitude máxima ao ataque, vencer duelos 1x1 pela linha ou por dentro, cruzar com critério e fechar na segunda trave quando a jogada vem do lado oposto.",
            responsibilities = "Explorar velocidade nos espaços abertos, manter agressividade controlada no drible e recompor o corredor lateral na fase defensiva.",
            keyFundamentals = listOf("Drible 1x1", "Condução em velocidade", "Corte diagonal", "Cruzamento", "Finalização colocada", "Movimentação nas costas"),
            technicalSkills = "Finta corporal + explosão, controle orientado para frente, drible de troca rápida e chute cruzado ou colocado.",
            tacticalKnowledge = "Leitura da postura do lateral adversário (se fecha por dentro, ataca por fora; se fecha por fora, corta para dentro) e ataque diagonal ao segundo pau.",
            offBallMovement = "Alternar apoios abertos na linha com diagonais rápidas nas costas do lateral quando o meia tem a bola livre.",
            positioning = "Máxima largura junto à linha lateral para esticar os zagueiros adversários e abrir espaços internos.",
            decisionMaking = "Saber quando encarar no 1x1 vs quando tabelar com o lateral em ultrapassagem; decidir entre cruzar atrás ou finalizar.",
            commonErrors = listOf("Receber parado e de costas para o lateral", "Driblar sempre para o mesmo lado tornando-se previsível", "Esquecer de entrar na área para finalizar cruzamentos do lado oposto"),
            howToLearnRole = "Desenvolver aceleração após finta corporal, domínio orientado para frente e finalização diagonal.",
            recommendedExerciseIds = listOf("ex_ponta_1x1_linha_fundo", "ex_drible_finta_corpo_corte", "ex_conducao_velocidade_espaco", "ex_drible_chapeu_baixo_rolagem"),
            weeklyTrainingFocus = "2 sessões de duelos 1x1, cortes e finalizações diagonais + 1 sessão de condução em velocidade e domínio aéreo.",
            gameSituations = "1x1 aberto contra o lateral; contra-ataque em velocidade pela ponta; entrada na segunda trave para concluir cruzamento.",
            educationalEvaluations = "Avaliar eficiência nos dois lados do corte (por fora e por dentro) e precisão pós-velocidade.",
            evolutionPlan = "Fase 1: Finta corporal e condução rápida. Fase 2: Domínio aéreo e corte interno com finalização. Fase 3: Leitura de ruptura e apoio."
        ),
        PositionPlan(
            position = PlayerPosition.ATACANTE,
            presentation = "O atacante é a referência de profundidade, proteção na área e conversão eficiente de jogadas em gols.",
            fieldFunctions = "Fixar os zagueiros adversários, atacar as costas da última linha, fazer o pivô de costas para liberar os meias e finalizar com um ou dois toques na área.",
            responsibilities = "Movimentação inteligente dentro da área para fugir da marcação, leitura de rebotes e pressão inicial coordenada na saída adversária.",
            keyFundamentals = listOf("Finalização variada", "Finalização de primeira", "Pivô de costas", "Contramovimento sem bola", "Cabeceio ofensivo", "Leitura defensiva"),
            technicalSkills = "Giro rápido de pivô, finalização colocada nos cantos, chute de peito do pé em sobras e toque de primeira em cruzamentos.",
            tacticalKnowledge = "Movimento em 'Z' ou contramovimento para criar separação do zagueiro, ataque ao primeiro/segundo pau e orientação da primeira pressão.",
            offBallMovement = "Falso apoio curto para atrair o zagueiro seguido de ruptura nas costas; pausas inteligentes na marca do pênalti em cut-backs.",
            positioning = "Entre os dois zagueiros (no ponto cego entre eles) pronto para atacar o espaço assim que o meia ergue a cabeça.",
            decisionMaking = "Escolher entre girar para finalizar ou escorar de primeira para quem vem de frente; decidir canto do gol conforme o goleiro.",
            commonErrors = listOf("Ficar estático colado no zagueiro esperando a bola", "Cair em impedimento por sair antes do passe", "Finalizar apressado sem olhar a posição do goleiro"),
            howToLearnRole = "Treinar contramovimento sem bola, proteção e giro de pivô e alto volume de finalizações de primeira e colocadas.",
            recommendedExerciseIds = listOf("ex_atacante_pivo_giro_chute", "ex_finalizacao_primeiro_toque", "ex_finalizacao_precisao_canto", "ex_drible_sem_bola_finta_espaco"),
            weeklyTrainingFocus = "2 sessões focadas em pivô, desmarque e finalização variada + 1 sessão de leitura de cruzamentos e mobilidade.",
            gameSituations = "Bola recebida de costas na meia-lua; cruzamento rasteiro da linha de fundo; sobra dentro da pequena área.",
            educationalEvaluations = "Medir percentual de finalizações na direção da meta após giro ou de primeira e eficiência do contramovimento.",
            evolutionPlan = "Fase 1: Finalização colocada e contramovimento. Fase 2: Pivô de costas e toque de primeira. Fase 3: Movimentação em dupla e pressão inicial."
        )
    )
}

object AssessmentsCatalog {
    val allAssessments: List<AssessmentGuide> = listOf(
        AssessmentGuide(
            id = "eval_passe_precisao",
            name = "Avaliação Educativa de Precisão e Ritmo de Passe",
            objective = "Observar a regularidade do passe rasteiro com ambas as pernas e o controle do retorno em distância curta.",
            analyzedFundamental = "Passe e Controle Orientado",
            description = "Atividade diagnóstica simples contra parede segura para observar precisão, firmeza de tornozelo e equilíbrio entre pé dominante e não dominante, sem caráter eliminatório ou pontuação científica artificial.",
            materials = "1 bola de futebol, parede lisa segura, 2 cones/chinelos formando alvo de 1,5 m de largura e cronômetro simples.",
            preparation = "Marque o alvo de 1,5 m junto à base da parede e trace uma linha a 3 metros de distância.",
            instructions = "Execute 20 passes (10 com pé direito, 10 com pé esquerdo) em ritmo controlado, dominando o retorno antes de passar novamente.",
            steps = listOf(
                "1. Aqueça por 5 minutos com mobilidade e toques leves.",
                "2. Posicione-se atrás da linha de 3 metros.",
                "3. Execute 10 passes com o pé direito visando o alvo de 1,5 m.",
                "4. Descanse 30 segundos e execute 10 passes com o pé esquerdo.",
                "5. Anote quantos retornos permaneceram rasteiros e dentro do alvo, além da sensação de equilíbrio."
            ),
            precautions = "Não apresse para bater rápido demais; preserve o alinhamento do pé de apoio e pare se houver desconforto.",
            observationCriteria = listOf(
                "A bola viaja rasteira sem quicar alto?",
                "O pé de apoio aponta para o alvo?",
                "Há grande diferença entre pé direito e esquerdo?",
                "O domínio após o retorno mantém a bola próxima?"
            ),
            recordingFormat = "Registre em formato real: ex. 'Direita: 8/10 no alvo; Esquerda: 5/10 no alvo; passe quicou 2 vezes; tornozelo firme'.",
            interpretation = "Os números servem apenas para guiar seu próprio foco nas próximas semanas (ex.: dedicar mais repetições ao pé esquerdo), não constituindo nota científica de nível profissional.",
            limitations = "Avalia execução isolada sem marcação real e sem fadiga de jogo; deve ser complementada por observação em treinos coletivos.",
            historyNote = "Salve a data e os valores reais para comparar sua própria evolução após 3 ou 4 semanas de prática.",
            educationalSuggestions = "Se o pé não dominante ficou abaixo da metade dos acertos, inclua 'Sequência Contínua Alternada em Casa' 2x na semana.",
            supportedModes = listOf("Autoavaliação", "Resultado de atividade registrada", "Avaliação supervisionada")
        ),
        AssessmentGuide(
            id = "eval_controle_orientado",
            name = "Avaliação de Controle Orientado e Leitura Prévia",
            objective = "Verificar a capacidade de checar o espaço antes do toque e sair no primeiro controle para o corredor livre.",
            analyzedFundamental = "Controle Orientado e Visão de Jogo",
            description = "Observação prática da qualidade do primeiro toque após passe frontal, avaliando se a bola sai em direção útil com apenas um toque e postura erguida.",
            materials = "1 bola, parede segura ou parceiro e 2 marcadores formando saídas a 45°.",
            preparation = "Organize o corredor em 'V' a 2,5 m da parede.",
            instructions = "Realize 12 recepções orientadas (6 saindo pela direita, 6 pela esquerda), observando se precisa de toques corretivos extras.",
            steps = listOf(
                "1. Passe firme contra a parede.",
                "2. Olhe rapidamente para o lado de saída enquanto a bola volta.",
                "3. Oriente a bola em 1 toque para o corredor escolhido.",
                "4. Avalie se a bola parou a exatamente 1 passo à frente (pronta para jogar).",
                "5. Registre observações honestas ao final das 12 tentativas."
            ),
            precautions = "Mantenha piso seco para trocas de direção.",
            observationCriteria = listOf(
                "Checou o lado antes de a bola chegar?",
                "A bola saiu em um único toque?",
                "Ficou a uma distância confortável para o passo seguinte?"
            ),
            recordingFormat = "Registre quantas das 12 recepções permitiram saída imediata sem toque corretivo.",
            interpretation = "Indica se você já está pronto para progredir ao nível intermediário/avançado com marcação simulada.",
            limitations = "Em partida real, a velocidade e direção do passe variam; considere o contexto do ambiente.",
            historyNote = "Compare suas anotações antes e depois de concluir o curso de Controle Orientado.",
            educationalSuggestions = "Pratique 'Scanning 360° e Decisão em 2 Ações' caso esqueça de olhar ao redor antes da recepção.",
            supportedModes = listOf("Autoavaliação", "Resultado de atividade registrada", "Avaliação supervisionada")
        ),
        AssessmentGuide(
            id = "eval_conducao_drible",
            name = "Avaliação de Controle em Condução e Troca de Direção",
            objective = "Observar fluidez, cabeça erguida e controle próximo da bola durante slalom e mudança de direção sem derrubar marcadores.",
            analyzedFundamental = "Condução e Drible",
            description = "Circuito observacional de 5 cones em linha e corte de retorno, focado em qualidade técnica e equilíbrio dos dois pés (sem exigir recorde de tempo máximo).",
            materials = "1 bola e 5 cones (ou garrafas/chinelos) separados por 1,5 m.",
            preparation = "Alinhe os 5 marcadores em piso plano e seguro.",
            instructions = "Complete 4 passagens em ritmo confortável (2 alternando pés, 1 só direita, 1 só esquerda) observando quantas vezes tocou os cones ou olhou apenas para baixo.",
            steps = listOf(
                "1. Aqueça tornozelos e quadris por 5 minutos.",
                "2. Percorra os 5 cones sem pressa na passagem de reconhecimento.",
                "3. Execute as 4 passagens avaliadas mantendo controle próximo.",
                "4. Anote toques em cones, perda de controle ou dificuldade por pé."
            ),
            precautions = "Não corra no limite máximo sobre cones rígidos para evitar tropeços.",
            observationCriteria = listOf(
                "Conseguiu completar sem tocar em nenhum cone?",
                "Olhou para o cone seguinte em vez de olhar fixo no pé?",
                "Baixou o quadril nas curvas?"
            ),
            recordingFormat = "Anote: 'Passagens limpas sem derrubar cones: X/4; maior dificuldade no corte interno esquerdo'.",
            interpretation = "Ajuda a identificar se a prioridade atual é reduzir a força dos toques ou treinar mais o pé não dominante.",
            limitations = "Não mede enfrentamento contra defensor real; serve como base técnica de controle motor.",
            historyNote = "Reavalie a cada 3 semanas mantendo exatamente o mesmo espaçamento de 1,5 m.",
            educationalSuggestions = "Use 'Circuito Exclusivo de Pé Não Dominante' se notar grande diferença entre as duas pernas.",
            supportedModes = listOf("Autoavaliação", "Resultado de atividade registrada", "Avaliação supervisionada")
        ),
        AssessmentGuide(
            id = "eval_finalizacao_alvo",
            name = "Avaliação de Precisão e Postura na Finalização",
            objective = "Analisar eficiência técnica de acerto no alvo e controle de altura em finalizações colocadas (não força máxima).",
            analyzedFundamental = "Finalização",
            description = "Série controlada de 12 finalizações visando cantos demarcados a distância segura, priorizando direção e estabilidade corporal.",
            materials = "1 bola, trave (ou muro seguro com alvo marcado) e 2 cones para os cantos.",
            preparation = "Posicione alvos de 1 metro em cada canto a 10–12 metros de distância.",
            instructions = "Execute 6 finalizações com pé direito e 6 com pé esquerdo após toque preparatório, registrando acertos nos cantos e direção.",
            steps = listOf(
                "1. Realize aquecimento completo de 8 minutos antes de chutar.",
                "2. Execute 6 finalizações colocadas com a direita buscando os cantos baixos.",
                "3. Execute 6 com a esquerda após pausa de 45 segundos.",
                "4. Registre acertos no alvo, chutes altos demais e estabilidade do pé de apoio."
            ),
            precautions = "Evite tentar chutes de potência máxima nesta avaliação; o foco é colocação técnica segura.",
            observationCriteria = listOf(
                "Manteve a bola abaixo da altura do travessão/cintura?",
                "Acertou os cantos demarcados?",
                "O tronco permaneceu alinhado sem cair para trás?"
            ),
            recordingFormat = "Registre 'Direita: X/6 no canto; Esquerda: Y/6 no canto; altura controlada'.",
            interpretation = "Mostra se você já domina o gesto técnico com segurança antes de adicionar velocidade de jogo ou bola em movimento.",
            limitations = "Não inclui pressão de zagueiro ou reação de goleiro real; para isso, busque avaliação supervisionada em treino coletivo.",
            historyNote = "Guarde os registros para acompanhar sua evolução de precisão com ambas as pernas.",
            educationalSuggestions = "Se a bola subir com frequência, reforce a inclinação frontal do tronco no exercício 'Finalização Colocada'.",
            supportedModes = listOf("Autoavaliação", "Resultado de atividade registrada", "Avaliação supervisionada", "Avaliação profissional")
        ),
        AssessmentGuide(
            id = "eval_supervisionada_jogo",
            name = "Roteiro de Avaliação Supervisionada em Treino Coletivo ou Jogo Reduzido",
            objective = "Observar aplicação real de fundamentos, leitura tática e tomada de decisão com presença de treinador, professor ou observador.",
            analyzedFundamental = "Tomada de Decisão e Inteligência Tática",
            description = "Guia estruturado para quando um treinador ou professor acompanha o atleta em jogo reduzido (ex.: 4x4 ou 7x7), diferenciando claramente avaliação supervisionada/profissional de autoavaliação solitária.",
            materials = "Coletes, bola, espaço de jogo reduzido e ficha de observação.",
            preparation = "Combine previamente com o treinador 2 ou 3 comportamentos específicos que serão observados durante o coletivo.",
            instructions = "Durante 15 minutos de jogo reduzido, o supervisor observa scanning antes de receber, escolha de passe vs condução e comportamento defensivo pós-perda.",
            steps = listOf(
                "1. Defina com o treinador os 3 focos da observação.",
                "2. Jogue normalmente sem se prender excessivamente ao erro isolado.",
                "3. Após a atividade, receba feedback qualitativo do observador.",
                "4. Registre os apontamentos reais recebidos na ficha do app."
            ),
            precautions = "Respeite todas as orientações de segurança do treinador e hidrate-se nos intervalos.",
            observationCriteria = listOf(
                "Olhou antes de receber em zonas centrais?",
                "Tomou decisões coerentes com a posição?",
                "Reagiu rápido após perder a bola ou manteve boa recomposição?"
            ),
            recordingFormat = "Registre no modo 'Avaliação Supervisionada' ou 'Avaliação Profissional' citando quem avaliou e os pontos observados.",
            interpretation = "Avaliações supervisionadas por profissionais qualificados trazem leitura externa essencial sobre tempo de bola e contexto tático que nenhum aplicativo substitui.",
            limitations = "Depende do contexto da equipe, adversário e posição desempenhada naquela sessão específica.",
            historyNote = "Use o histórico de avaliações supervisionadas para alinhar seu plano individual no 'Elite Coach AI' e na 'Minha Rotina'.",
            educationalSuggestions = "Leve os pontos de melhoria apontados pelo seu treinador para selecionar os cursos e exercícios correspondentes.",
            supportedModes = listOf("Avaliação supervisionada", "Avaliação profissional")
        )
    )
}
