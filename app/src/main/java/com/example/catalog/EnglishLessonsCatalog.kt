package com.example.catalog

import com.example.model.CourseQuizQuestion
import com.example.model.EnglishFootballLesson

object EnglishLessonsCatalog {
    val allLessons: List<EnglishFootballLesson> = listOf(
        EnglishFootballLesson(
            id = "en_01_pitch_zones",
            number = 1,
            titlePt = "Campo e Zonas de Jogo",
            titleEn = "The Pitch & Key Zones",
            category = "Estrutura do Campo",
            objective = "Identificar e pronunciar corretamente os principais setores e marcações do campo de futebol em inglês.",
            keyTerms = listOf(
                Triple("Pitch / Field", "pítch / fíld", "Campo de jogo (pitch é muito usado no futebol internacional)."),
                Triple("Penalty box", "pê-nal-ti bóks", "Grande área (também chamada de eighteen-yard box)."),
                Triple("Six-yard box", "síks-iárd bóks", "Pequena área junto ao gol."),
                Triple("Touchline / Byline", "tâtch-láin / bái-láin", "Linha lateral (touchline) e linha de fundo (byline)."),
                Triple("Halfway line", "réf-uêi láin", "Linha do meio-campo.")
            ),
            pitchDialogue = "Coach: 'Attack the space near the byline and cross into the penalty box!'\nPlayer: 'Got it! I will make the run down the touchline.'",
            tacticalContext = "Na comunicação internacional, treinadores separam o campo em 'defensive third', 'middle third' e 'final third' (último terço ofensivo).",
            practicalExercise = "Ao desenhar ou caminhar por um campo/quadra hoje, nomeie em voz alta em inglês cada linha que você cruzar (touchline, halfway line, penalty box).",
            quiz = CourseQuizQuestion(
                question = "Qual termo em inglês significa 'linha de fundo'?",
                options = listOf("Halfway line", "Byline", "Penalty spot"),
                correctIndex = 1,
                explanation = "'Byline' (ou goal line) refere-se à linha de fundo; 'touchline' é a linha lateral."
            )
        ),
        EnglishFootballLesson(
            id = "en_02_positions",
            number = 2,
            titlePt = "Posições em Campo",
            titleEn = "Player Positions",
            category = "Funções Táticas",
            objective = "Saber apresentar sua própria posição e compreender referências táticas usadas em clubes do mundo todo.",
            keyTerms = listOf(
                Triple("Goalkeeper (GK)", "gôul-kí-pâr", "Goleiro."),
                Triple("Center-back (CB)", "sên-târ bék", "Zagueiro central."),
                Triple("Full-back (LB / RB)", "fúl-bék", "Lateral esquerdo (Left-back) e direito (Right-back)."),
                Triple("Holding midfielder (CDM)", "rôul-din mid-fíl-dâr", "Volante de contenção e proteção."),
                Triple("Attacking midfielder / Winger / Striker", "uín-gâr / strái-kâr", "Meia ofensivo, Ponta (Winger) e Centroavante (Striker).")
            ),
            pitchDialogue = "Scout: 'What position do you play?'\nAthlete: 'I usually play as a holding midfielder, or sometimes as a box-to-box center mid.'",
            tacticalContext = "'Box-to-box midfielder' descreve o meio-campista que atua da própria área até a área adversária nos dois momentos do jogo.",
            practicalExercise = "Pratique se apresentar em inglês em 2 frases falando sua posição, pé dominante ('right-footed' / 'left-footed') e uma qualidade.",
            quiz = CourseQuizQuestion(
                question = "Como se diz 'lateral' (esquerdo ou direito) em inglês?",
                options = listOf("Center-back", "Full-back", "Striker"),
                correctIndex = 1,
                explanation = "'Full-back' designa o lateral defensivo (Left-back / Right-back); 'Wing-back' é o ala em linha de 5."
            )
        ),
        EnglishFootballLesson(
            id = "en_03_ball_control",
            number = 3,
            titlePt = "Domínio e Primeiro Toque",
            titleEn = "First Touch & Ball Control",
            category = "Fundamentos Técnicos",
            objective = "Aprender comandos curtos e termos técnicos relacionados a recepção e controle orientado.",
            keyTerms = listOf(
                Triple("First touch", "fârst tâtch", "Primeiro toque / domínio inicial."),
                Triple("Cushion the ball", "cú-shân dhâ ból", "Amortecer a bola suavemente no controle."),
                Triple("Open your body", "ôu-pân iór bó-di", "Abrir o corpo (perfil aberto para receber vendo o campo)."),
                Triple("Back foot", "bék fút", "Pé distante (pé de trás) usado para orientar o domínio para frente."),
                Triple("Keep it tight", "kíp it táit", "Manter a bola bem próxima e protegida.")
            ),
            pitchDialogue = "Coach: 'Receive on your back foot! Open your body before the ball arrives!'\nPlayer: 'Yes, coach — cushion and turn forward.'",
            tacticalContext = "Receber 'on the half-turn' significa exatamente o nosso controle orientado de meio-giro entre as linhas.",
            practicalExercise = "Durante uma série do exercício 'Domínio Amortecido', verbalize 'Back foot!' e 'Open body!' antes de cada recepção.",
            quiz = CourseQuizQuestion(
                question = "O que significa a instrução 'Receive on your back foot'?",
                options = listOf(
                    "Chutar a bola para fora de calcanhar",
                    "Dominar com o pé mais distante mantendo o corpo aberto para o campo",
                    "Parar a bola sentado no gramado"
                ),
                correctIndex = 1,
                explanation = "'Back foot' na recepção indica o pé distante da origem do passe, permitindo girar para frente em um toque."
            )
        ),
        EnglishFootballLesson(
            id = "en_04_passing_calls",
            number = 4,
            titlePt = "Comandos de Passe em Jogo",
            titleEn = "Passing & Pitch Communication",
            category = "Comunicação em Campo",
            objective = "Dominar as palavras rápidas faladas entre companheiros para pedir e orientar passes em velocidade.",
            keyTerms = listOf(
                Triple("Man on!", "mén ón", "Tem marcador chegando nas suas costas! (Aviso urgente)."),
                Triple("Time!", "táim", "Você tem tempo e espaço para dominar e girar tranquilo!"),
                Triple("Turn!", "târn", "Pode girar, não há pressão imediata atrás!"),
                Triple("One-two / Give-and-go", "uân-tú", "Tabela rápida (toca e passa para receber à frente)."),
                Triple("Switch play!", "suítch plêi", "Vire o jogo / inverta para o outro lado!")
            ),
            pitchDialogue = "Midfielder A: 'Time! Turn, turn!'\nMidfielder B turns and hears: 'Switch play! Left wing is open!'",
            tacticalContext = "Comunicar 'Man on!' ou 'Time!' antes de o companheiro receber reduz drasticamente perdas de bola de costas.",
            practicalExercise = "Combine com amigos no próximo treino usar pelo menos 'Time!', 'Man on!' e 'Switch!' em inglês durante um rondo.",
            quiz = CourseQuizQuestion(
                question = "O que um companheiro grita quando quer avisar que um marcador está chegando rápido nas suas costas?",
                options = listOf("Time!", "Man on!", "Switch play!"),
                correctIndex = 1,
                explanation = "'Man on!' alerta imediatamente para pressão nas costas; já 'Time!' avisa que há liberdade para girar."
            )
        ),
        EnglishFootballLesson(
            id = "en_05_dribbling_skills",
            number = 5,
            titlePt = "Condução e Drible 1x1",
            titleEn = "Dribbling & 1v1 Moves",
            category = "Fundamentos Técnicos",
            objective = "Compreender vocabulário de condução, fintas e duelos individuais pelos lados ou pelo centro.",
            keyTerms = listOf(
                Triple("Take him on", "têik rím ón", "Encare o marcador no 1x1!"),
                Triple("Drop the shoulder", "dróp dhâ shôul-dâr", "Abaixe o ombro (finta corporal para desequilibrar)."),
                Triple("Change of pace", "tchêinj óv pêis", "Mudança de ritmo/velocidade para superar o marcador."),
                Triple("Step-over", "stép-ôu-vâr", "Pedalada com a perna por cima da bola."),
                Triple("Beat your defender", "bít iór di-fên-dâr", "Superar o seu marcador.")
            ),
            pitchDialogue = "Coach: 'Take him on! Drop the shoulder, then explode with a change of pace!'",
            tacticalContext = "No futebol inglês, 'close control' significa condução curta colada ao pé em espaços apertados.",
            practicalExercise = "Durante o treino de 'Finta Corporal e Corte', mentalize 'Drop the shoulder — change of pace!' em cada ataque ao cone.",
            quiz = CourseQuizQuestion(
                question = "Qual expressão significa 'mudança de ritmo' ao driblar?",
                options = listOf("Change of pace", "Six-yard box", "Hold the line"),
                correctIndex = 0,
                explanation = "'Change of pace' descreve variar entre passo controlado na finta e explosão após vencer o marcador."
            )
        ),
        EnglishFootballLesson(
            id = "en_06_shooting_finishing",
            number = 6,
            titlePt = "Finalização e Gols",
            titleEn = "Shooting & Finishing",
            category = "Fundamentos Técnicos",
            objective = "Aprender expressões essenciais de finalização colocada, potente, trave, travessão e rebotes.",
            keyTerms = listOf(
                Triple("Strike / Finish", "stráik / fí-nish", "Bater na bola / finalizar a jogada."),
                Triple("Top corner / Bottom corner", "tóp / bó-tâm cór-nâr", "Ângulo superior / canto rasteiro."),
                Triple("Side-foot finish", "sáid-fút fí-nish", "Chute colocado com a parte interna do pé."),
                Triple("Laces", "lêi-sâs", "Peito do pé (região dos cadarços) para chute firme."),
                Triple("Crossbar / Post / Rebound", "crós-bar / pôust", "Travessão, trave e rebote.")
            ),
            pitchDialogue = "Striker: 'Aim for the bottom far corner with a clean side-foot finish!'",
            tacticalContext = "'Near post' é a primeira trave (mais próxima da bola) e 'far post' é a segunda trave (mais distante).",
            practicalExercise = "Antes de cada chute no treino de finalização, diga qual canto escolheu: 'Near bottom corner' ou 'Far bottom corner'.",
            quiz = CourseQuizQuestion(
                question = "Como os jogadores em inglês chamam a segunda trave (canto oposto à origem da jogada)?",
                options = listOf("Far post", "Near post", "Touchline"),
                correctIndex = 0,
                explanation = "'Far post' é a segunda trave; 'near post' é a primeira trave."
            )
        ),
        EnglishFootballLesson(
            id = "en_07_defending_pressing",
            number = 7,
            titlePt = "Marcação e Pressão",
            titleEn = "Defending & Pressing",
            category = "Fase Defensiva",
            objective = "Dominar os comandos defensivos de contenção, pressão, cobertura e desarme limpo.",
            keyTerms = listOf(
                Triple("Press! / Close down!", "prés / clôuz dáun", "Pressione / aproxime para tirar espaço!"),
                Triple("Delay / Hold him up", "di-lêi / rôuld rím âp", "Temporize! Não dê o bote precipitado."),
                Triple("Track back!", "trék bék", "Recomponha rápido correndo para trás!"),
                Triple("Cover / Balance", "câ-vâr / bé-lâns", "Faça a cobertura / ajuste o balanço defensivo."),
                Triple("Clean tackle / Interception", "clín té-kâl", "Desarme limpo / interceptação.")
            ),
            pitchDialogue = "Defender: 'Hold him up! Don't dive in — I have your cover inside!'",
            tacticalContext = "'Don't dive in!' é um conselho clássico para evitar que o marcador dê o bote desesperado e seja driblado fácil.",
            practicalExercise = "Durante o exercício 'Zagueiro: Contenção em Perfil', associe o movimento de frenagem ao comando 'Delay — don't dive in!'.",
            quiz = CourseQuizQuestion(
                question = "O que significa 'Track back!' quando o time perde a bola?",
                options = listOf(
                    "Ficar parado no ataque descansando",
                    "Correr de volta para recompor a defesa",
                    "Pedir substituição ao técnico"
                ),
                correctIndex = 1,
                explanation = "'Track back' significa voltar rapidamente em recomposição defensiva para proteger o time."
            )
        ),
        EnglishFootballLesson(
            id = "en_08_goalkeeping_calls",
            number = 8,
            titlePt = "Comandos de Goleiro",
            titleEn = "Goalkeeper Commands",
            category = "Goleiro",
            objective = "Usar os gritos claros e universais que goleiros utilizam para organizar a zaga e sair com segurança.",
            keyTerms = listOf(
                Triple("Keeper's!", "kí-pârz", "É do goleiro! (Avisa toda a zaga para deixar a bola para você)."),
                Triple("Away!", "a-uêi", "Afaste / tire o perigo da área! (Quando não vai sair na bola)."),
                Triple("Step up! / Squeeze!", "stép âp / scuíz", "Subam a linha defensiva após afastar a bola!"),
                Triple("Hold the line!", "rôuld dhâ láin", "Mantenham a linha defensiva alinhada!"),
                Triple("Set!", "sét", "Pronto em posição expectante antes do chute!")
            ),
            pitchDialogue = "Goalkeeper on a corner kick: 'Keeper's! Keeper's!' — catches cleanly, then shouts: 'Step up, push out!'",
            tacticalContext = "No futebol internacional, o goleiro nunca grita 'Minha!' em português quando joga fora, e sim 'Keeper's!' — forte e inconfundível.",
            practicalExercise = "No treino de encaixe ou jogo aéreo, pratique comandos curtos com voz firme: 'Keeper's!' ao segurar e 'Step up!' ao soltar.",
            quiz = CourseQuizQuestion(
                question = "Qual grito universal o goleiro usa para avisar aos zagueiros que ele mesmo vai pegar o cruzamento?",
                options = listOf("Step up!", "Keeper's!", "Offside!"),
                correctIndex = 1,
                explanation = "'Keeper's!' comunica de forma clara que o goleiro assumiu a bola e evita choques com os próprios zagueiros."
            )
        ),
        EnglishFootballLesson(
            id = "en_09_tactical_shapes",
            number = 9,
            titlePt = "Sistemas e Conceitos Táticos",
            titleEn = "Formations & Tactical Concepts",
            category = "Tática",
            objective = "Entender termos táticos modernos usados em análises de jogo e preleções internacionais.",
            keyTerms = listOf(
                Triple("Between the lines", "bi-tuín dhâ láinz", "Entrelinhas (espaço entre meio e defesa adversária)."),
                Triple("Half-spaces", "réf-spêi-sâs", "Meio-espaços (corredores internos entre o centro e a ponta)."),
                Triple("Width and depth", "uídth énd dépth", "Amplitude (largura) e profundidade ofensivas."),
                Triple("Compactness", "câm-pékt-nês", "Compactação entre setores na marcação."),
                Triple("Build-up play", "bíld-âp plêi", "Construção da saída de bola desde a defesa.")
            ),
            pitchDialogue = "Coach: 'Keep our width with the wingers so our number 10 can receive between the lines in the half-spaces.'",
            tacticalContext = "Compreender 'half-spaces' e 'between the lines' ajuda você a ler análises táticas de campeonatos europeus e sul-americanos.",
            practicalExercise = "Identifique no diagrama do exercício 'Meia Entrelinhas' onde estão as linhas e onde fica o half-space.",
            quiz = CourseQuizQuestion(
                question = "O que significa 'Build-up play' no vocabulário tático?",
                options = listOf(
                    "Construção organizada das jogadas desde o campo de defesa",
                    "Falta técnica perto da bandeirinha",
                    "Aquecimento físico antes do intervalo"
                ),
                correctIndex = 0,
                explanation = "'Build-up' refere-se à fase inicial de saída de bola organizada com passes para superar a pressão rival."
            )
        ),
        EnglishFootballLesson(
            id = "en_10_off_ball_runs",
            number = 10,
            titlePt = "Movimentação Sem Bola e Desmarques",
            titleEn = "Off-Ball Movement & Runs",
            category = "Movimentação",
            objective = "Aprender os nomes das corridas mais importantes feitas por atacantes, meias e laterais sem a bola.",
            keyTerms = listOf(
                Triple("Overlap / Underlap", "ôu-vâr-lép / ân-dâr-lép", "Ultrapassagem por fora (overlap) ou por dentro (underlap)."),
                Triple("Run in behind", "rân in bi-ráind", "Corrida em ruptura nas costas da defesa."),
                Triple("Check to the ball", "tchék tu dhâ ból", "Aproximação curta (apoio) vindo receber no pé."),
                Triple("Blind-side run", "bláind-sáid rân", "Corrida no ponto cego (atrás do ombro do marcador)."),
                Triple("Create space", "cri-êit spêis", "Criar espaço para si ou para um companheiro.")
            ),
            pitchDialogue = "Winger: 'Check to the ball first, draw the center-back, then spin and run in behind!'",
            tacticalContext = "Quando o lateral passa por fora nas costas do ponta, faz um 'overlap'. Quando corta por dentro entre ponta e zagueiro, faz um 'underlap'.",
            practicalExercise = "No treino de 'Lateral: Apoio e Cruzamento', diferencie uma repetição em overlap (por fora) e uma em underlap (por dentro).",
            quiz = CourseQuizQuestion(
                question = "Quando o lateral corre por fora das costas do ponta para receber na linha de fundo, como se chama esse movimento?",
                options = listOf("Overlap", "Goal kick", "Offside trap"),
                correctIndex = 0,
                explanation = "'Overlap' é a ultrapassagem pelo corredor externo nas costas do companheiro que tem a bola."
            )
        ),
        EnglishFootballLesson(
            id = "en_11_set_pieces",
            number = 11,
            titlePt = "Bolas Paradas e Regras",
            titleEn = "Set Pieces & Match Laws",
            category = "Regras do Jogo",
            objective = "Conhecer o vocabulário de faltas, escanteios, pênaltis, impedimento e decisões da arbitragem.",
            keyTerms = listOf(
                Triple("Set piece", "sét pís", "Jogada de bola parada (falta, escanteio, lateral)."),
                Triple("Corner kick / Free kick", "cór-nâr kík / frí kík", "Escanteio e cobrança de falta."),
                Triple("Throw-in / Goal kick", "thrôu-in / gôul kík", "Arremesso lateral e tiro de meta."),
                Triple("Offside", "óf-sáid", "Impedimento."),
                Triple("Wall / Clean sheet", "uól / clín shít", "Barreira na falta / Jogo sem sofrer gols (Clean sheet).")
            ),
            pitchDialogue = "Captain: 'Stay compact on the set piece, watch the offside line, and fight for a clean sheet!'",
            tacticalContext = "'Clean sheet' significa terminar a partida com zero gols sofridos — uma meta de orgulho para goleiros e defensores.",
            practicalExercise = "Liste em um caderno 5 situações de bola parada que aconteceram na última partida que você assistiu usando os termos em inglês.",
            quiz = CourseQuizQuestion(
                question = "O que significa conquistar um 'Clean sheet' em uma partida?",
                options = listOf(
                    "Receber cartão amarelo no primeiro tempo",
                    "Terminar o jogo sem sofrer nenhum gol",
                    "Cobrar três escanteios seguidos"
                ),
                correctIndex = 1,
                explanation = "'Clean sheet' (folha limpa na súmula) significa passar o jogo inteiro sem levar gols."
            )
        ),
        EnglishFootballLesson(
            id = "en_12_transitions_tempo",
            number = 12,
            titlePt = "Transições e Controle de Ritmo",
            titleEn = "Transitions & Tempo",
            category = "Tática Avançada",
            objective = "Entender expressões usadas quando a posse muda de dono e quando o treinador pede calma ou aceleração.",
            keyTerms = listOf(
                Triple("Counter-attack", "cáun-târ a-ték", "Contra-ataque rápido após recuperar a bola."),
                Triple("Counter-press", "cáun-târ prés", "Pressão imediata pós-perda (reagir nos primeiros segundos)."),
                Triple("Slow it down / Keep possession", "slôu it dáun", "Diminuir o ritmo, respirar e circular a posse."),
                Triple("Play forward!", "plêi fór-uârd", "Jogue para frente! (Verticalizar ao achar espaço)."),
                Triple("Transition", "trén-zí-shân", "Transição (troca de fase ataque <-> defesa).")
            ),
            pitchDialogue = "Coach: 'Good recovery! First pass secure, then counter-attack at pace — or slow it down if they are set!'",
            tacticalContext = "Saber alternar 'counter-attack' com 'keep possession' evita jogos caóticos em que o time cansa correndo para lá e para cá.",
            practicalExercise = "Ao treinar o exercício de 'Transição 360', alterne mentalmente uma saída rápida ('Play forward!') e uma saída calma.",
            quiz = CourseQuizQuestion(
                question = "Qual termo descreve pressionar imediatamente o adversário logo após perder a bola?",
                options = listOf("Counter-press", "Slow it down", "Throw-in"),
                correctIndex = 0,
                explanation = "'Counter-press' (pressão pós-perda) busca recuperar a bola antes que o rival organize o contra-ataque."
            )
        ),
        EnglishFootballLesson(
            id = "en_13_training_session_words",
            number = 13,
            titlePt = "Vocabulário do Treinamento",
            titleEn = "On the Training Ground",
            category = "Dia a Dia de Treino",
            objective = "Compreender palavras usadas em qualquer sessão de treino internacional: aquecimento, cones, séries e volta à calma.",
            keyTerms = listOf(
                Triple("Warm-up / Cool-down", "uórm-âp / cúl-dáun", "Aquecimento inicial e volta à calma final."),
                Triple("Drill / Rondo", "dríl / rón-dôu", "Exercício estruturado (drill) e bobinho tático em roda (rondo)."),
                Triple("Cones / Bibs / Hurdles", "côunz / bíbz / rârdâlz", "Cones, coletes (bibs) e mini barreiras (hurdles)."),
                Triple("Sets and reps", "séts énd réps", "Séries e repetições."),
                Triple("Small-sided game", "smól-sái-dâd gêim", "Jogo reduzido (ex.: 4x4, 5x5) com foco tático.")
            ),
            pitchDialogue = "Trainer: 'Grab your bibs! Ten-minute warm-up, three sets of passing drills, then a 5v5 small-sided game.'",
            tacticalContext = "Coletes são chamados de 'bibs' no Reino Unido e 'pinnies' nos Estados Unidos — conhecer ambos evita qualquer confusão.",
            practicalExercise = "Nomeie em inglês cada item que você usar no treino de hoje: cones, ball, water bottle, bibs.",
            quiz = CourseQuizQuestion(
                question = "Como se chamam os coletes de treino no inglês britânico/internacional?",
                options = listOf("Hurdles", "Bibs", "Cleats"),
                correctIndex = 1,
                explanation = "'Bibs' são os coletes; 'hurdles' são barreiras e 'cleats/boots' são chuteiras."
            )
        ),
        EnglishFootballLesson(
            id = "en_14_recovery_nutrition",
            number = 14,
            titlePt = "Recuperação, Descanso e Saúde",
            titleEn = "Recovery, Hydration & Mindset",
            category = "Rotina de Atleta",
            objective = "Aprender vocabulário básico de cuidados físicos, sono, hidratação e comunicação responsável sobre cansaço ou dor.",
            keyTerms = listOf(
                Triple("Stay hydrated", "stêi rái-drêi-tâd", "Mantenha-se hidratado antes, durante e depois do treino."),
                Triple("Rest day / Recovery", "rést dêi / ri-câ-vâ-ri", "Dia de descanso / recuperação ativa."),
                Triple("Mobility / Stretching", "môu-bí-lâ-ti", "Mobilidade articular e alongamento leve."),
                Triple("Soreness vs Pain", "sór-nês vs pêin", "Cansaço muscular normal (soreness) vs dor aguda/alerta (pain)."),
                Triple("Quality sleep", "cuó-lâ-ti slíp", "Sono de qualidade para consolidar aprendizado e energia.")
            ),
            pitchDialogue = "Physio: 'Always speak up if you feel sharp pain — rest days and quality sleep make you stronger between sessions.'",
            tacticalContext = "Diferenciar 'muscle soreness' (desconforto leve pós-treino) de 'sharp pain' (dor pontual que pede parada imediata) protege sua saúde.",
            practicalExercise = "No seu resumo diário da Minha Rotina, revise em inglês os três pilares: Hydration, Quality sleep e Rest day.",
            quiz = CourseQuizQuestion(
                question = "Qual frase expressa corretamente a recomendação de beber água regularmente no treino?",
                options = listOf("Stay hydrated", "Dive in hard", "Hold the wall"),
                correctIndex = 0,
                explanation = "'Stay hydrated' lembra o atleta de manter reposição regular de água antes, durante e após a atividade."
            )
        ),
        EnglishFootballLesson(
            id = "en_15_interview_teamwork",
            number = 15,
            titlePt = "Respeito, Fair Play e Diálogo",
            titleEn = "Teamwork, Fair Play & Interviews",
            category = "Comportamento Esportivo",
            objective = "Construir frases respeitosas de trabalho em equipe, incentivo a colegas e respostas simples sobre o desempenho coletivo.",
            keyTerms = listOf(
                Triple("Unlucky! / Keep going!", "ân-lâ-ki / kíp gôu-in", "Sem problema / boa tentativa, continue! (Incentivo após erro)."),
                Triple("Well played! / Great ball!", "uél plêid / grêit ból", "Boa jogada / excelente passe!"),
                Triple("Team effort", "tím é-fârt", "Esforço coletivo de toda a equipe."),
                Triple("Stay focused", "stêi fôu-kâst", "Mantenha o foco e a calma no jogo."),
                Triple("Fair play / Respect", "fér plêi / ri-spékt", "Jogo limpo e respeito a colegas, adversários e árbitro.")
            ),
            pitchDialogue = "Teammate misses a pass — Player shouts: 'Unlucky, great idea! Keep going, stay focused!'",
            tacticalContext = "Liderança positiva em campo aumenta a confiança dos colegas após erros inevitáveis e fortalece o espírito coletivo.",
            practicalExercise = "No próximo treino com amigos, incentive um colega após um erro dizendo algo positivo em vez de criticar.",
            quiz = CourseQuizQuestion(
                question = "Qual expressão incentiva um companheiro que tentou uma boa jogada que não deu certo por pouco?",
                options = listOf("Unlucky, great idea — keep going!", "Man on!", "Six-yard box!"),
                correctIndex = 0,
                explanation = "'Unlucky, great idea — keep going!' valoriza a intenção certa e mantém a confiança do colega."
            )
        )
    )
}

object EnglishLessonsRepository {
    val allLessons: List<EnglishFootballLesson> = EnglishLessonsCatalog.allLessons
    fun findById(id: String): EnglishFootballLesson? = allLessons.find { it.id == id }
}
