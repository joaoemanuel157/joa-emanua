package com.example.catalog

import com.example.model.CourseLesson
import com.example.model.CourseModule
import com.example.model.CourseQuizQuestion

object CoursesCatalogPart2 {
    val courses: List<CourseModule> = listOf(
        CourseModule(
            id = "course_09_posicionamento",
            number = 9,
            title = "Posicionamento",
            presentation = "Estar no lugar certo antes da jogada acontecer faz jogadores comuns parecerem sempre com tempo de sobra. Posicionamento é a arte de ocupar espaços úteis com e sem posse.",
            objectives = listOf(
                "Compreender triângulos de apoio ofensivos e compactação defensiva",
                "Sair da 'sombra do marcador' para virar opção real de passe",
                "Ajustar altura e largura de acordo com a localização da bola"
            ),
            topics = listOf(
                "Regra dos 3 apoios (curto, lateral e profundidade)",
                "Linhas de passe limpas (sair da sombra)",
                "Cobertura defensiva em bloco e lado oposto",
                "Ocupação inteligente da área em cruzamentos"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Sair da Sombra e Formar Triângulos",
                    levelLabel = "Fase Ofensiva",
                    explanation = "Se você consegue ver um marcador entre você e o companheiro com a bola, você está na 'sombra de marcação' — mesmo que levante a mão, o passe não chega. Dê 2 ou 3 passos laterais ou diagonais para criar uma linha reta livre formando um triângulo com o portador.",
                    realGameExample = "Meia percebe que o volante adversário bloqueia seu passe direto; dá 3 passos para o corredor interno e abre linha limpa para o zagueiro.",
                    practicalActivity = "Use dois cones representando marcadores e treine encontrar ângulos livres de passagem em cada mudança de posição da bola."
                ),
                CourseLesson(
                    title = "Aula 2 — Basculação Defensiva e Zona de Lado Oposto",
                    levelLabel = "Fase Defensiva",
                    explanation = "Quando a bola vai para a lateral direita do ataque rival, todo o seu time desliza junto para aquele lado (basculação). O lateral do lado contrário fecha por dentro perto dos zagueiros protegendo lançamentos na segunda trave, evitando espaços gigantescos no centro.",
                    realGameExample = "Lateral esquerdo fecha até a altura da marca do pênalti enquanto a bola está na ponta oposta, cortando cruzamentos no segundo pau.",
                    practicalActivity = "Observe o deslocamento dos cones no diagrama de 'Volante: Fechamento de Linha de Passe' e simule ajustes laterais."
                )
            ),
            reviewSummary = "Posicionamento muda segundo a segundo com a bola: forme triângulos ao atacar e compacte fechando o centro ao defender.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "O que significa estar na 'sombra de marcação'?",
                    options = listOf(
                        "Jogar no lado do campo onde bate menos sol",
                        "Ficar alinhado atrás de um adversário de modo que o passe do companheiro não tenha caminho livre",
                        "Posicionar-se atrás do próprio goleiro"
                    ),
                    correctIndex = 1,
                    explanation = "Estar na sombra do marcador impede o passe direto; mover-se lateralmente ou diagonalmente abre uma nova linha de passe."
                )
            ),
            practicalChallenge = "Analise o plano da sua posição e pratique 15 minutos de ajuste lateral e triângulos de passe.",
            linkedExerciseIds = listOf("ex_passe_curto_triangulo", "ex_volante_fechamento_linha_passe", "ex_meia_criatividade_passe_entrelinhas")
        ),
        CourseModule(
            id = "course_10_visao_de_jogo",
            number = 10,
            title = "Visão de Jogo",
            presentation = "Visão de jogo não é dom mágico: é hábito treinado de coletar informações do campo antes de a bola chegar aos seus pés.",
            objectives = listOf(
                "Construir o hábito automático de checagem visual (scanning) pré-recepção",
                "Mapear companheiros, adversários e espaços livres em menos de 1 segundo",
                "Reduzir surpresas ao receber de costas ou no meio-campo"
            ),
            topics = listOf(
                "Quando fazer o scan (enquanto a bola viaja!)",
                "O que procurar em cada checagem visual",
                "Visão periférica durante a condução",
                "Leitura de lados congestionados vs lados livres"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Olhar Enquanto a Bola Viaja (Timing do Scan)",
                    levelLabel = "Base Cognitiva",
                    explanation = "Muitos jogadores olham ao redor tarde demais — quando a bola já está no pé. O momento certo do scan é logo após o passe do seu companheiro partir, enquanto a bola rola no gramado até você. Esse intervalo de 0,8 a 1,5 segundo é suficiente para girar o pescoço, fotografar o cenário e voltar os olhos para o domínio.",
                    realGameExample = "Camisa 8 checa por cima dos dois ombros duas vezes antes de a bola chegar: já sabe antes de tocar que pode girar pela esquerda e lançar o ponta.",
                    practicalActivity = "No exercício 'Scanning 360°', diga em voz alta qual lado está livre enquanto a bola ainda volta da parede."
                ),
                CourseLesson(
                    title = "Aula 2 — O Que Ler no Campo Aberto",
                    levelLabel = "Aplicação Tática",
                    explanation = "Em cada olhada rápida, busque três respostas simples: 1) Há marcador perto das minhas costas? 2) Onde está o espaço vazio mais próximo? 3) Quem está livre para o passe seguinte?",
                    realGameExample = "Zagueiro faz scan antes de dominar recuo do lateral, percebe o centro livre e inverte o lado sem precisar dar dois passos para pensar.",
                    practicalActivity = "Combine condução curta com levantamento de cabeça a cada 2 passos identificando alvos numéricos ou cores."
                )
            ),
            reviewSummary = "Quem olha antes pensa antes; quem pensa antes joga mais rápido sem precisar correr desesperado.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é o momento ideal para girar a cabeça e observar o campo ao redor (scanning)?",
                    options = listOf(
                        "Depois de já ter dominado a bola e parado",
                        "Antes e durante o trajeto da bola vindo até você",
                        "Apenas quando o jogo está parado em lateral"
                    ),
                    correctIndex = 1,
                    explanation = "Observar enquanto a bola viaja permite tomar a decisão antes do contato e orientar o primeiro toque."
                )
            ),
            practicalChallenge = "Complete 24 ações no exercício 'Scanning 360° e Decisão em 2 Ações' sem falhar na leitura antes do domínio.",
            linkedExerciseIds = listOf("ex_tatica_scanning_visao_360", "ex_meia_criatividade_passe_entrelinhas", "ex_primeiro_toque_entre_linhas")
        ),
        CourseModule(
            id = "course_11_movimentacao_sem_bola",
            number = 11,
            title = "Movimentação Sem Bola",
            presentation = "Um jogador passa, em média, menos de 3 minutos com a bola nos pés durante 90 minutos. Os outros 87 minutos sem bola definem o quanto você cria espaços para si e para o time.",
            objectives = listOf(
                "Dominar o contramovimento para criar separação do marcador",
                "Sincronizar o desmarque com o momento em que o portador tem cabeça erguida",
                "Entender corridas de apoio vs corridas de ruptura e arrasto"
            ),
            topics = listOf(
                "Contramovimento em 'Z' ou 'L'",
                "Timing da corrida (não sair cedo nem tarde)",
                "Corrida de arrasto para liberar um companheiro",
                "Reaproximação pós-passe (passa e se apresenta)"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Contramovimento: Ir para Depois Voltar (ou Romper)",
                    levelLabel = "Base Tática",
                    explanation = "Correr em linha reta contra um marcador que está olhando você raramente funciona. Dê dois passos rápidos simulando ir em direção à bola (para atrair o marcador) e imediatamente mude de direção atacando o espaço nas costas — ou faça o inverso (ameace profundidade para receber livre no pé).",
                    realGameExample = "Centroavante ameaça correr nas costas dos zagueiros levando a linha para trás e recua dois passos para receber totalmente sozinho na meia-lua.",
                    practicalActivity = "Execute o exercício 'Finta e Desmarque Sem Bola' marcando os dois momentos de velocidade."
                ),
                CourseLesson(
                    title = "Aula 2 — O Timing do Desmarque e o 'Passa e Sai'",
                    levelLabel = "Sincronia Coletiva",
                    explanation = "Só dispare em profundidade quando o companheiro com bola estiver livre para passar (cabeça erguida, bola dominada). Se você corre enquanto ele ainda luta pela bola, entra em impedimento ou gasta energia à toa. Após tocar a bola, nunca fique parado admirando o passe: movimente-se para oferecer nova linha de apoio.",
                    realGameExample = "Volante passa ao meia e imediatamente corre diagonalmente para fora do campo de visão do marcador, recebendo a tabela livre.",
                    practicalActivity = "Treine passar na parede, fazer contramovimento rápido e receber em outro ângulo."
                )
            ),
            reviewSummary = "Mexer-se sem bola com propósito abre caminhos que o drible sozinho não alcança — atraia marcadores, crie linhas limpas e chegue sempre no timing certo.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Quando o atacante deve iniciar o arranque em profundidade para receber nas costas da defesa?",
                    options = listOf(
                        "Quando o portador da bola ainda está de costas sem controle",
                        "No exato instante em que o portador tem a bola controlada e olha para frente",
                        "Apenas depois que a bola já saiu do campo"
                    ),
                    correctIndex = 1,
                    explanation = "Sincronizar a arrancada com a cabeça erguida do passador evita impedimentos e garante passe no tempo exato."
                )
            ),
            practicalChallenge = "Realize 18 ações de contramovimento no exercício 'Finta e Desmarque Sem Bola'.",
            linkedExerciseIds = listOf("ex_drible_sem_bola_finta_espaco", "ex_atacante_pivo_giro_chute", "ex_lateral_apoio_cruzamento")
        ),
        CourseModule(
            id = "course_12_tomada_decisao",
            number = 12,
            title = "Tomada de Decisão",
            presentation = "Técnica sem decisão certa gera jogadas bonitas que acabam em perda de bola. Tomar boas decisões significa escolher a ação com maior benefício e menor risco desnecessário naquele segundo.",
            objectives = listOf(
                "Aplicar o critério de prioridade: finalizar/assistir > progredir > manter posse segura",
                "Escolher entre passe, condução ou drible conforme espaço e cobertura",
                "Aprender com erros sem perder confiança criativa"
            ),
            topics = listOf(
                "Hierarquia de decisão por terço do campo",
                "Gestão de risco: terço defensivo vs último terço",
                "Velocidade de escolha sob pressão (regra dos 2 segundos)",
                "Autoanálise pós-lance"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Decisão por Terço do Campo",
                    levelLabel = "Critério Tático",
                    explanation = "No terço defensivo (perto do próprio gol), a prioridade máxima é segurança e saída limpa — evite dribles arriscados como último homem. No terço médio, busque progredir superando linhas com passes ou condução livre. No último terço (perto do gol rival), assuma mais criatividade para driblar, filtrar passes ou finalizar.",
                    realGameExample = "O mesmo ponta que joga simples de 1–2 toques perto da própria área para aliviar pressão arrisca o 1x1 ousado quando está na entrada da área rival.",
                    practicalActivity = "Durante treinos simulados ou observando partidas, classifique em voz alta cada zona: Segurança, Progressão ou Criação."
                ),
                CourseLesson(
                    title = "Aula 2 — Quando Conduzir, Passar ou Driblar?",
                    levelLabel = "Regra Prática",
                    explanation = "Use este guia instantâneo: 1) Há um companheiro avançado em melhor condição que você? Passe. 2) Há campo vazio à frente sem ninguém no seu caminho? Conduza para atrair um marcador e liberar alguém. 3) Há apenas um defensor isolado bloqueando o gol no último terço? Drible para vencê-lo.",
                    realGameExample = "Zagueiro percebe 15 metros vazios porque os atacantes rivais recuaram: conduz firme até um volante sair nele e então passa no espaço aberto atrás desse volante.",
                    practicalActivity = "No exercício 'Volante/Meia: Recuperação e Transição', decida entre passe curto seguro ou vertical conforme o estímulo."
                )
            ),
            reviewSummary = "Boa decisão não é jogar só para trás por medo nem driblar todo mundo; é ler risco, espaço e vantagem em cada zona do campo.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Você está livre com 12 metros de campo vazio à frente e nenhum companheiro desmarcado na sua linha. Qual decisão tática costuma ser melhor?",
                    options = listOf(
                        "Dar um chutão aleatório para a lateral",
                        "Conduzir para ganhar terreno e obrigar um marcador a sair da posição",
                        "Parar com o pé na bola esperando os marcadores chegarem"
                    ),
                    correctIndex = 1,
                    explanation = "Conduzir no espaço vazio atrai um marcador adversário, criando imediatamente um companheiro livre em outro setor."
                )
            ),
            practicalChallenge = "Complete o protocolo de 'Avaliação de Controle Orientado e Leitura Prévia' anotando suas decisões.",
            linkedExerciseIds = listOf("ex_volante_meia_transicao_360", "ex_tatica_scanning_visao_360", "ex_meia_criatividade_passe_entrelinhas")
        ),
        CourseModule(
            id = "course_13_inteligencia_tatica",
            number = 13,
            title = "Inteligência Tática",
            presentation = "Inteligência tática é compreender como os 11 jogadores se conectam como um organismo único: gerir ritmo, explorar superioridades e adaptar-se ao que o jogo pede.",
            objectives = listOf(
                "Entender os 4 momentos do jogo (organização ofensiva, transição defensiva, organização defensiva, transição ofensiva)",
                "Reconhecer superioridades numérica, posicional e dinâmica",
                "Controlar o ritmo da partida (acelerar vs pausar)"
            ),
            topics = listOf(
                "Os 4 momentos do futebol moderno",
                "Amplitude e profundidade ofensivas",
                "Compactação vertical e horizontal na defesa",
                "Gestão de ritmo e controle emocional"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Amplitude, Profundidade e Os 4 Momentos",
                    levelLabel = "Compreensão Sistêmica",
                    explanation = "Quando seu time tem a bola, o campo precisa ficar 'grande': laterais/pontas dão amplitude (largura) e o atacante dá profundidade (empurra a zaga para trás), abrindo espaços no meio. Quando perde a bola, o time encurta ficando 'pequeno e compacto' para fechar caminhos ao gol.",
                    realGameExample = "Ponta abre colado na linha lateral mesmo sem receber a bola naquele lance, levando consigo o lateral rival e abrindo o corredor interno para o meia.",
                    practicalActivity = "Assista a 15 minutos de jogo observando especificamente como o time muda de tamanho grande (com bola) para compacto (sem bola)."
                ),
                CourseLesson(
                    title = "Aula 2 — Controlar o Ritmo: Saber Quando Acelerar ou Pausar",
                    levelLabel = "Maturidade de Jogo",
                    explanation = "Nem toda posse precisa terminar em sprint frenético. Se o time acabou de recuperar após longa corrida defensiva e está cansado, 4 ou 5 passes seguros devolvem organização e fôlego. Se o adversário está desmontado após um erro, acelere verticalmente em 2 ou 3 toques.",
                    realGameExample = "Volante percebe os atacantes voltando cansados, gira de lado e circula a bola com os zagueiros por 10 segundos antes de voltar a atacar.",
                    practicalActivity = "Combine blocos rápidos de transição com séries de passe calmo alternado para treinar mudança intencional de ritmo."
                )
            ),
            reviewSummary = "O jogador taticamente inteligente entende o momento do jogo: amplia o campo atacando, compacta defendendo e escolhe quando acelerar ou dar respiro ao time.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é o objetivo principal de manter os pontas abertos na linha lateral durante a fase ofensiva?",
                    options = listOf(
                        "Ficar longe do árbitro",
                        "Alargar a linha defensiva adversária e abrir espaços internos para infiltrações e passes",
                        "Evitar tocar na bola durante o jogo"
                    ),
                    correctIndex = 1,
                    explanation = "Dar amplitude obriga a defesa rival a cobrir toda a largura do campo, criando corredores internos entre zagueiros e laterais."
                )
            ),
            practicalChallenge = "Explore o plano tático da sua posição principal e registre uma autoavaliação tática após seu próximo jogo ou treino.",
            linkedExerciseIds = listOf("ex_passe_longo_inversao_segura", "ex_ponta_1x1_linha_fundo", "ex_meia_criatividade_passe_entrelinhas")
        ),
        CourseModule(
            id = "course_14_fundamentos_goleiro",
            number = 14,
            title = "Fundamentos de Goleiro",
            presentation = "Curso dedicado aos fundamentos essenciais de quem protege a meta: postura expectante, segurança das mãos, leitura de ângulo e construção limpa com os pés.",
            objectives = listOf(
                "Dominar a posição expectante equilibrada antes de cada chute",
                "Executar pegada em 'W' e cesta baixa sem conceder rebotes centrais",
                "Integrar defesa segura com reposição precisa com mãos e pés"
            ),
            topics = listOf(
                "Posição expectante e split-step no momento do chute",
                "Pegada em 'W' (média/alta) e cesta baixa",
                "Controle da bissetriz do gol",
                "Segurança de queda lateral e jogo com os pés"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Posição Expectante e Pegada em 'W'",
                    levelLabel = "Base Técnica do Goleiro",
                    explanation = "Um segundo antes de o atacante chutar, o goleiro deve estar parado em equilíbrio no antepé — joelhos destravados, mãos abertas na altura do quadril e tronco levemente à frente. Para bolas na altura do peito ou rosto, forme um 'W' firme com polegares próximos atrás da bola para que ela não passe entre as mãos.",
                    realGameExample = "Atacante arma chute na entrada da área: o goleiro interrompe seu passo lateral com pequeno ajuste firme, enxerga a bola limpa e encaixa no peito em 'W'.",
                    practicalActivity = "Realize 3 séries de 10 recepções seguras em 'W' contra parede ou com lançador em ritmo progressivo."
                ),
                CourseLesson(
                    title = "Aula 2 — Cesta Baixa, Bissetriz e Reposição",
                    levelLabel = "Aplicação em Meta",
                    explanation = "Em chutes rasteiros de frente, dê um passo atrás ou feche um joelho em diagonal formando barreira corporal atrás das mãos (cesta baixa) — assim, mesmo se a bola quicar no gramado, bate nas pernas e não passa. Ao defender, erga os olhos em 1 segundo para iniciar a reposição com segurança.",
                    realGameExample = "Goleiro encaixa chute rasteiro no canto esquerdo com o corpo bloqueando atrás e imediatamente rola a bola com a mão para o lateral iniciar contra-ataque.",
                    practicalActivity = "Combine encaixes rasteiros em cone central com reposições direcionadas para cones laterais."
                )
            ),
            reviewSummary = "Defesa segura começa nos pés firmes em posição expectante e termina nas mãos firmes em 'W' com corpo atrás da linha da bola.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "O que o goleiro deve fazer no exato instante em que o atacante vai bater na bola?",
                    options = listOf(
                        "Continuar correndo lateralmente em alta velocidade",
                        "Fazer um ajuste rápido e estabilizar os pés no chão em posição expectante equilibrada",
                        "Virar o corpo de lado fechando os olhos"
                    ),
                    correctIndex = 1,
                    explanation = "Estar equilibrado e com pés firmes no antepé no momento do chute permite reagir igualmente para a direita ou para a esquerda."
                )
            ),
            practicalChallenge = "Complete os exercícios 'Pegada em W e Reposição' e 'Cobertura Rasteira e Reação de Goleiro'.",
            linkedExerciseIds = listOf("ex_goleiro_pegada_w_reposicao", "ex_goleiro_cobertura_rasteira", "ex_coord_barreiras_equilibrio")
        ),
        CourseModule(
            id = "course_15_transicoes",
            number = 15,
            title = "Transições Ofensivas e Defensivas",
            presentation = "Os jogos equilibrados frequentemente são decididos nos 5 segundos seguintes a cada troca de posse. Dominar transições multiplica gols marcados e reduz gols sofridos.",
            objectives = listOf(
                "Mudar a mentalidade instantaneamente ao perder ou recuperar a bola",
                "Executar pressão pós-perda (ou recuo inteligente) com critério",
                "Transformar bolas recuperadas em contra-ataques limpos e velozes"
            ),
            topics = listOf(
                "Os primeiros 5 segundos após a perda da bola",
                "Pressão imediata vs fechamento do eixo central",
                "Primeiro passe vertical após a recuperação",
                "Apoio de ultrapassagem no contra-ataque"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Transição Defensiva: Os 5 Segundos Críticos",
                    levelLabel = "Reação Pós-Perda",
                    explanation = "Quando o time perde a bola, há duas escolhas rápidas: 1) Se há 2 ou 3 companheiros muito perto da bola, pressione imediatamente por 3 a 5 segundos para abafar o passe inicial; 2) Se o time está espalhado e longe da bola, dê pique de retorno fechando o centro do campo (nunca deixe a entrada da área aberta).",
                    realGameExample = "Ponta perde a bola na linha lateral adversária e, em vez de reclamar ou parar, corre imediatamente para fechar o passe para o meio enquanto o volante fecha a cobertura.",
                    practicalActivity = "No exercício 'Reação Cognitiva' e 'Volante/Meia Transição', reduza o tempo entre estímulo e saída explosiva."
                ),
                CourseLesson(
                    title = "Aula 2 — Transição Ofensiva: Tirar da Pressão e Atacar",
                    levelLabel = "Contra-Ataque Eficiente",
                    explanation = "Ao recuperar a bola no meio de vários adversários, muitos jogadores dão chutão ou perdem de volta no mesmo lugar. O segredo dos grandes times é: 1) Primeiro toque ou passe curto para tirar a bola da zona congestionada; 2) Segundo passe vertical ou diagonal buscando o espaço livre em velocidade.",
                    realGameExample = "Zagueiro desarma na entrada da área, toca seguro no volante livre ao lado, que imediatamente aciona o ponta disparando pelo corredor aberto.",
                    practicalActivity = "Execute 4 séries de 'Desarme Simulado, Proteção e Passe de Transição' mantendo o passe final rasteiro e limpo."
                )
            ),
            reviewSummary = "Sem pausa mental na perda nem precipitação na recuperação: reaja rápido para proteger o centro ou tire a bola da pressão para atacar o espaço aberto.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é o objetivo do primeiro passe logo após recuperar a posse de bola em uma zona apertada?",
                    options = listOf(
                        "Manter a bola exatamente no mesmo espaço cheio de adversários",
                        "Tirar a bola da zona de pressão para um companheiro em melhor ângulo ou espaço livre",
                        "Chutar para fora pela linha lateral"
                    ),
                    correctIndex = 1,
                    explanation = "O primeiro passe de segurança tira a bola do foco de pressão adversário e cria condições limpas para o contra-ataque."
                )
            ),
            practicalChallenge = "Complete a Sessão 09 ('Meio-Campo: Visão de Jogo, Controle Orientado e Transição') e registre seu aprendizado.",
            linkedExerciseIds = listOf("ex_volante_meia_transicao_360", "ex_passe_quebra_linha", "ex_sem_equip_reacao_coordenacao", "ex_conducao_velocidade_espaco")
        )
    )
}

object CoursesRepository {
    val allCourses: List<CourseModule> =
        CoursesCatalogPart1.courses + CoursesCatalogPart2.courses

    fun findById(id: String): CourseModule? = allCourses.find { it.id == id }
}
