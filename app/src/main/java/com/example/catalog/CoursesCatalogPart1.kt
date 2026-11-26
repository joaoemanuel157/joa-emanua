package com.example.catalog

import com.example.model.CourseLesson
import com.example.model.CourseModule
import com.example.model.CourseQuizQuestion

object CoursesCatalogPart1 {
    val courses: List<CourseModule> = listOf(
        CourseModule(
            id = "course_01_dominio",
            number = 1,
            title = "Domínio de Bola",
            presentation = "O domínio é o cartão de visitas do jogador. Saber amortecer e proteger qualquer tipo de bola — rasteira, quicando ou aérea — economiza segundos preciosos e impede que o marcador roube sua posse.",
            objectives = listOf(
                "Compreender o princípio físico do amortecimento por recuo do pé",
                "Controlar bolas rasteiras, quicando e aéreas sem deixá-las escapar",
                "Aplicar o domínio com o pé distante para ganhar ângulo de campo"
            ),
            topics = listOf(
                "Princípio de absorção de impacto",
                "Domínio com parte interna, sola e peito do pé",
                "Domínio em bolas quicando (meio-voleio de controle)",
                "Proteção imediata após o contato"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Absorção de Impacto: Pé de Algodão",
                    levelLabel = "Base Técnica",
                    explanation = "Para que a bola não bata no pé e volte para o marcador como em uma parede rígida, o pé de recepção deve recuar suavemente no exato milésimo de segundo do contato. Mantemos o tornozelo ajustado (nem frouxo nem duro demais) e o joelho da perna de apoio ligeiramente flexionado para equilibrar o tronco.",
                    realGameExample = "Quando um zagueiro passa forte para o volante pressionado, o volante recua a parte interna do pé por 10 centímetros, deixando a bola mansa a apenas um palmo da chuteira.",
                    practicalActivity = "Execute 3 séries de 10 domínios alternando pé direito e esquerdo contra uma parede segura a 3 metros, buscando zerar quiques descontrolados."
                ),
                CourseLesson(
                    title = "Aula 2 — Domínio com Pé Distante e Sola em Espaço Curto",
                    levelLabel = "Progressão Tática",
                    explanation = "Se o marcador está atrás ou ao lado esquerdo e o passe vem pelo centro, dominar com o pé direito (pé distante) mantém seu corpo entre o adversário e a bola. Já em quadras ou espaços curtos onde a bola vem rápida na altura do tornozelo, pisar suavemente com o antepé da sola trava a bola imediatamente sob controle.",
                    realGameExample = "Lateral recebe passe do zagueiro junto à linha lateral: domina com o pé mais afastado da linha (pé direito na lateral esquerda ou vice-versa), abrindo o corpo para enxergar o meio-campo inteiro.",
                    practicalActivity = "Monte dois cones laterais e pratique receber bolas rasteiras alternando pé distante e domínio de sola por 12 minutos."
                ),
                CourseLesson(
                    title = "Aula 3 — Domínio de Bolas Quicando e Aéreas",
                    levelLabel = "Aplicação Avançada",
                    explanation = "Bolas aéreas exigem leitura da trajetória antes de tocar na bola: ajuste os passos curtos para chegar embaixo do ponto de queda, mantenha olhos fixos até o contato e amorteça na altura do peito do pé ou coxa, trazendo a bola para dentro do seu raio de ação de um passo.",
                    realGameExample = "Ponta recebe inversão longa de 30 metros: acompanha o voo, ajusta o corpo lateralmente e mata a bola no peito do pé já em direção ao gol adversário.",
                    practicalActivity = "Lance a bola suavemente para cima (3 a 4 metros) e controle no peito do pé esquerdo e direito sem deixá-la escapar mais de 1 metro."
                )
            ),
            reviewSummary = "Dominar não é parar a bola morta sem direção; é absorver a velocidade para deixá-la mansa no lugar exato do seu próximo passo.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Por que o pé deve recuar levemente no momento do contato ao dominar um passe forte?",
                    options = listOf(
                        "Para aumentar o rebote e chutar direto",
                        "Para absorver a energia da bola e mantê-la próxima ao corpo",
                        "Para sinalizar ao árbitro que houve passe"
                    ),
                    correctIndex = 1,
                    explanation = "O recuo controlado dissipa a energia cinética do passe, evitando que a bola bata no pé rígido e escape."
                ),
                CourseQuizQuestion(
                    question = "Quando você recebe um passe perto da linha lateral sob pressão nas costas, qual pé oferece maior proteção natural?",
                    options = listOf(
                        "O pé mais distante do marcador",
                        "Sempre o calcanhar",
                        "O pé mais próximo ao marcador"
                    ),
                    correctIndex = 0,
                    explanation = "O pé distante coloca seu tronco e quadril entre o adversário e a bola, ampliando também seu campo visual."
                )
            ),
            practicalChallenge = "Complete 20 domínios alternados sem deixar a bola escapar além de um passo, registrando suas impressões no exercício 'Domínio Amortecido'.",
            linkedExerciseIds = listOf("ex_dominio_pe_amortecido", "ex_dominio_rasteiro_pe_distante", "ex_dominio_sola_troca_ritmo")
        ),
        CourseModule(
            id = "course_02_passe",
            number = 2,
            title = "Passe",
            presentation = "O passe é o idioma coletivo do futebol. Ele viaja mais rápido que qualquer jogador correndo e conecta defesa, meio e ataque com economia de energia e inteligência.",
            objectives = listOf(
                "Estabilizar o pé de apoio e travar o tornozelo no contato limpo",
                "Escolher peso, direção e pé adequado ao contexto da jogada",
                "Dominar passes curtos, médios, quebra-linha e inversões seguras"
            ),
            topics = listOf(
                "Biomecânica do passe com parte interna",
                "Peso da bola: passe no pé vs passe no espaço",
                "Passes diagonais e quebra de linha",
                "Uso funcional do pé não dominante"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Os 4 Pilares do Passe Rasteiro Perfeito",
                    levelLabel = "Base Técnica",
                    explanation = "1) Pé de apoio firme a 15–20 cm ao lado da bola apontando para o alvo; 2) Tornozelo do pé de passe travado a 90°; 3) Contato exatamente no centro horizontal da bola (evitando que ela quique ou suba); 4) Acompanhamento curto e equilibrado após o toque.",
                    realGameExample = "Zagueiro sai jogando sob pressão leve: planta o pé de apoio mirando exatamente o volante e entrega passe tenso e rasteiro, facilitando o domínio do companheiro.",
                    practicalActivity = "Pratique 3 séries de 12 passes em parede segura marcando um portão de 1 metro com cones, alternando direita e esquerda."
                ),
                CourseLesson(
                    title = "Aula 2 — Onde Passar: No Pé ou no Espaço?",
                    levelLabel = "Leitura de Jogo",
                    explanation = "Se seu companheiro está marcado atrás ou precisa segurar o jogo, passe no pé mais afastado do marcador (pé seguro). Se ele está correndo livre para atacar as costas da zaga, passe à frente no espaço com peso calibrado para que não precise frear.",
                    realGameExample = "Meia enxerga o ponta disparando pelo corredor: entrega a bola 3 metros à frente do ponta, obrigando o lateral adversário a correr para trás.",
                    practicalActivity = "Use dois alvos a 8 e 14 metros e alterne passes firmes no alvo fixo com passes dosados para a zona de chegada."
                ),
                CourseLesson(
                    title = "Aula 3 — Passe Quebra-Linha e Inversão Segura",
                    levelLabel = "Aplicação Avançada",
                    explanation = "Passes que atravessam uma linha de marcação adversária exigem ângulo diagonal (para não serem interceptados facilmente) e velocidade firme. Quando um lado está congestionado, a inversão rápida por passes curtos triangulados ou lançamento diagonal abre o lado oposto livre.",
                    realGameExample = "Volante atrai dois marcadores na direita, devolve ao zagueiro central que rapidamente inverte para o lateral esquerdo livre avançar com campo aberto.",
                    practicalActivity = "Monte uma janela estreita de 1,5 m com cones a 8 metros e desafie-se a atravessar passes rasteiros sem tocar nos cones."
                )
            ),
            reviewSummary = "Um grande passador não olha só quem está livre agora, mas para onde o passe leva a equipe e com qual facilidade o companheiro vai dominar.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "O que normalmente faz um passe rasteiro subir ou quicar demais logo após sair do pé?",
                    options = listOf(
                        "Olhar para o alvo antes de passar",
                        "Tocar na parte de baixo da bola com tornozelo frouxo",
                        "Apontar o pé de apoio para o alvo"
                    ),
                    correctIndex = 1,
                    explanation = "Acertar abaixo da linha média da bola com tornozelo mole gera elevação indesejada e perda de precisão."
                ),
                CourseQuizQuestion(
                    question = "Quando você deve passar a bola à frente (no espaço) em vez de passar direto no pé?",
                    options = listOf(
                        "Quando o companheiro está atacando espaço livre em velocidade",
                        "Quando o goleiro está pedindo recuo dentro da pequena área",
                        "Quando há dois defensores na linha da corrida sem espaço atrás"
                    ),
                    correctIndex = 0,
                    explanation = "Passes no espaço potencializam a corrida do companheiro quando existe profundidade aberta."
                )
            ),
            practicalChallenge = "Execute o exercício 'Passe Quebra-Linha' acertando pelo menos 15 passes limpos pela janela estreita usando ambos os pés.",
            linkedExerciseIds = listOf("ex_passe_parede_orientado", "ex_passe_curto_triangulo", "ex_passe_quebra_linha", "ex_passe_meia_distancia_precisao")
        ),
        CourseModule(
            id = "course_03_conducao",
            number = 3,
            title = "Condução",
            presentation = "Conduzir bem significa avançar com a bola mantendo-a protegida, observando o campo ao redor e estando pronto a passar, driblar ou finalizar a qualquer instante.",
            objectives = listOf(
                "Diferenciar condução de proteção (bola colada) e condução de velocidade",
                "Erguer a cabeça a cada 2–3 toques para ler o ambiente",
                "Fortalecer controle próximo com o pé não dominante"
            ),
            topics = listOf(
                "Superfícies ideais: externa, interna e peito externo",
                "Visão periférica e ritmo de toques",
                "Condução protegida com braços de equilíbrio",
                "Desenvolvimento simétrico entre os dois pés"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Condução Curta vs Condução em Velocidade",
                    levelLabel = "Base Técnica",
                    explanation = "Em zonas congestionadas (meio-campo com marcadores), a bola não deve se afastar mais de 40 cm dos pés, usando toques curtos de parte externa e interna. Em campo aberto durante um contra-ataque, dê toques mais longos (1,5 m) com o peito externo para correr na sua passada máxima sem travar.",
                    realGameExample = "Zagueiro sai conduzindo curto para atrair o atacante; ao vencer a primeira linha e ver 20 metros livres, o meia alonga o toque para acelerar em contra-ataque.",
                    practicalActivity = "Percorra 15 metros alternando 5 metros de toques curtíssimos e 10 metros de avanço rápido com frenagem controlada."
                ),
                CourseLesson(
                    title = "Aula 2 — Conduzir de Cabeça Erguida e Protegida",
                    levelLabel = "Leitura de Jogo",
                    explanation = "Quem olha fixamente para a bola joga cego. Treine checar o caminho à frente entre um toque e outro, mantendo a bola no pé distante quando um marcador se aproxima lateralmente, usando tronco e braço equilibrado (sem empurrar) para proteger o espaço.",
                    realGameExample = "Meia conduz em diagonal pelo meio mantendo a bola no pé esquerdo enquanto o marcador pressiona pelo seu lado direito.",
                    practicalActivity = "Faça o slalom entre cones levantando o olhar para contar dedos ou cores à frente a cada dois toques."
                )
            ),
            reviewSummary = "A condução ideal coloca você no comando do ritmo: acelere no espaço aberto, encurte o toque diante da marcação e mantenha olhos atentos às opções.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é o risco de usar toques muito curtos quando há 25 metros de campo totalmente aberto em contra-ataque?",
                    options = listOf(
                        "Perder velocidade e permitir que a defesa se reorganize",
                        "Aumentar demais a força do chute",
                        "Facilitar o passe em profundidade"
                    ),
                    correctIndex = 0,
                    explanation = "Toques curtos demais reduzem sua amplitude de passada; em campo aberto, alongar o toque com controle maximiza sua velocidade."
                )
            ),
            practicalChallenge = "Complete 4 passagens no 'Slalom Exclusivo com Pé Não Dominante' sem derrubar nenhum marcador.",
            linkedExerciseIds = listOf("ex_conducao_slalom_dois_pes", "ex_conducao_velocidade_espaco", "ex_conducao_protegida_mudanca", "ex_conducao_slalom_pe_nao_dominante")
        ),
        CourseModule(
            id = "course_04_drible",
            number = 4,
            title = "Drible",
            presentation = "Driblar não é fazer malabarismo parado: é desequilibrar o marcador com intenção clara para ganhar espaço, linha de passe ou ângulo de finalização.",
            objectives = listOf(
                "Usar finta corporal e troca de ritmo em vez de apenas movimentos dos pés",
                "Identificar distância e postura do marcador para escolher o drible certo",
                "Acelerar imediatamente após vencer o duelo"
            ),
            topics = listOf(
                "A regra do desequilíbrio: vender a direção falsa",
                "Distância crítica de ataque ao marcador (1,2 m a 1,5 m)",
                "Cortes secos em 'L', corte duplo e troca rápida (croqueta)",
                "Aceleração pós-drible para não ser alcançado"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — O Segredo Está nos Ombros e no Ritmo",
                    levelLabel = "Base Técnica",
                    explanation = "Um marcador experiente observa seu quadril e centro de gravidade, não apenas a bola. Por isso, a finta corporal exige inclinar o tronco e baixar levemente o joelho para o lado falso antes de cortar para o lado livre. A desaceleração de meio segundo antes da explosão confunde o tempo de reação do defensor.",
                    realGameExample = "Ponta reduz o passo diante do lateral, inclina o ombro para a linha lateral e corta rápido para dentro assim que o lateral dá um passo para fora.",
                    practicalActivity = "Pratique a finta corporal diante de um cone (a 1,2 m) alternando saída pela direita e pela esquerda."
                ),
                CourseLesson(
                    title = "Aula 2 — Mudança de Direção Limpa e Saída Explosiva",
                    levelLabel = "Aplicação Tática",
                    explanation = "De nada adianta passar pelo defensor e continuar lento. Logo após o toque de saída do drible (seja em L, corte interno ou troca rápida), dê dois passos explosivos cobrindo a linha de corrida para impedir a recuperação do marcador.",
                    realGameExample = "Meia aplica troca rápida entre os dois pés (croqueta) para escapar de dois volantes e dispara 4 metros no corredor aberto antes de filtrar o passe.",
                    practicalActivity = "Execute 3 séries de cortes duplos e troca rápida exigindo aceleração de 3 metros após cada drible."
                )
            ),
            reviewSummary = "Drible eficiente tem começo (leitura da distância), meio (finta corporal + troca de ritmo) e fim (aceleração para passe ou finalização).",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é a distância mais eficiente para iniciar uma finta contra o marcador?",
                    options = listOf(
                        "A 5 metros de distância, bem antes de alcançá-lo",
                        "A cerca de 1,2 a 1,5 metro, perto o bastante para provocá-lo sem perder a bola",
                        "Encostado totalmente sem espaço para o toque"
                    ),
                    correctIndex = 1,
                    explanation = "Entre 1,2 m e 1,5 m o defensor precisa reagir ao seu movimento, mas ainda há espaço seguro para a bola passar limpa."
                )
            ),
            practicalChallenge = "Combine drible sem bola e com bola realizando 12 fintas seguidas com aceleração imediata.",
            linkedExerciseIds = listOf("ex_drible_finta_corpo_corte", "ex_drible_mudanca_direcao_l", "ex_drible_cortes_duplos_ritmo", "ex_drible_chapeu_baixo_rolagem", "ex_drible_sem_bola_finta_espaco")
        ),
        CourseModule(
            id = "course_05_finalizacao",
            number = 5,
            title = "Finalização",
            presentation = "Finalizar bem combina serenidade técnica e leitura do goleiro. Mais gols nascem de chutes bem colocados e rápidos do que de força bruta sem direção.",
            objectives = listOf(
                "Dominar finalização colocada (parte interna) e potente (peito do pé)",
                "Ajustar inclinação do tronco para manter a bola na altura desejada",
                "Treinar finalização de primeira em bolas vindas de trás ou dos lados"
            ),
            topics = listOf(
                "Alinhamento do pé de apoio e inclinação do tronco",
                "Leitura do posicionamento do goleiro antes do chute",
                "Chute colocado vs chute de peito do pé",
                "Finalização de primeira e aproveitamento de rebotes"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Controle de Altura e Colocação nos Cantos",
                    levelLabel = "Base Técnica",
                    explanation = "Se o tronco cai para trás ao chutar, a bola sobe por cima do travessão. Mantenha o peito sobre a bola, o joelho da perna de chute passando à frente e o pé de apoio firme apontando para o canto escolhido. Nos primeiros treinos, priorize acertar os dois cantos baixos a 70% de potência.",
                    realGameExample = "Atacante recebe livre na entrada da área, percebe o goleiro cobrindo o canto curto e chapa colocado rasteiro no canto distante.",
                    practicalActivity = "Execute 20 chutes colocados mirando cones posicionados a 1 metro de cada trave."
                ),
                CourseLesson(
                    title = "Aula 2 — Peito do Pé e Finalização de Primeira",
                    levelLabel = "Aplicação Avançada",
                    explanation = "Na batida de peito do pé, aponte a ponta da chuteira para baixo travando firme o tornozelo para atingir o centro da bola com os cadarços. Já na finalização de primeira em cruzamentos rasteiros, acompanhe a bola até o contato sem exagerar o balanço da perna — apenas direcione a energia já existente da bola para o gol.",
                    realGameExample = "Ponta cruza rasteiro atrás para a marca do pênalti e o meia chega chapando firme de primeira sem precisar dominar.",
                    practicalActivity = "Pratique finalizações de primeira após devolução diagonal em parede segura ou passe lateral."
                )
            ),
            reviewSummary = "Erga o olho um instante antes do último passo, mantenha o tronco equilibrado sobre a bola e escolha colocação ou potência conforme o espaço.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual erro corporal mais frequentemente faz a finalização subir muito acima do travessão?",
                    options = listOf(
                        "Inclinar o tronco para trás no momento do impacto",
                        "Manter o olhar na bola durante o contato",
                        "Usar o pé de apoio firme ao lado da bola"
                    ),
                    correctIndex = 0,
                    explanation = "Inclinar o corpo para trás desloca o centro de gravidade e eleva o ângulo do pé no impacto, mandando a bola por cima."
                )
            ),
            practicalChallenge = "Complete o protocolo de 'Avaliação de Precisão e Postura na Finalização' registrando seus acertos por perna.",
            linkedExerciseIds = listOf("ex_finalizacao_precisao_canto", "ex_finalizacao_peito_pe_potencia", "ex_finalizacao_primeiro_toque", "ex_finalizacao_sem_equip_mecanica")
        ),
        CourseModule(
            id = "course_06_controle_orientado",
            number = 6,
            title = "Controle Orientado",
            presentation = "O controle orientado transforma recepção e preparo em uma única ação fluida. Em vez de parar a bola e depois pensar, você já a coloca na direção da próxima jogada.",
            objectives = listOf(
                "Substituir o domínio estático por recepção direcionada em 45°, 90° e 180°",
                "Usar perfil corporal aberto para enxergar dois setores do campo",
                "Escapar da marcação no próprio primeiro contato"
            ),
            topics = listOf(
                "Conceito de perfil aberto (meio-giro corporal)",
                "Toque interno vs toque externo na orientação",
                "Giro 180° de costas para o gol",
                "Quebra de pressão pelo primeiro controle"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Perfil Aberto: Ver o Jogo Antes da Bola Chegar",
                    levelLabel = "Base Técnica",
                    explanation = "Se você espera a bola de frente apenas para quem passou, fica cego para o que há atrás. Ajuste os pés em diagonal antes de o passe chegar, permitindo enxergar tanto o passador quanto o espaço à frente. Assim, com um único toque leve com o pé distante, você já direciona a bola para o próximo corredor.",
                    realGameExample = "Volante se posiciona em diagonal ao receber do zagueiro e orienta a bola em 45° para o lado oposto da pressão, ganhando todo o meio-campo.",
                    practicalActivity = "Passe na parede entre dois cones formando um 'V' e obrigue-se a sair no primeiro toque sem parar a bola."
                ),
                CourseLesson(
                    title = "Aula 2 — Giro Rápido 180° e Mudança de Corredor",
                    levelLabel = "Aplicação Avançada",
                    explanation = "Quando o defensor fecha suas costas de um lado, simule apoio curto e use a parte externa do pé ou giro interno suave para deixar a bola rolar na direção do lado vazio, girando junto com o primeiro passo.",
                    realGameExample = "Meia sente o volante adversário colar pelo ombro direito e gira com um toque da parte externa do pé esquerdo para avançar em campo aberto.",
                    practicalActivity = "Pratique o circuito de giro 180° alternando saídas à direita e à esquerda após passe em parede."
                )
            ),
            reviewSummary = "Um excelente controle orientado equivale a um drible sem perder velocidade — vence o marcador antes mesmo que ele tente o desarme.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Qual é a maior vantagem do controle orientado em relação ao domínio que para a bola totalmente parada?",
                    options = listOf(
                        "Ganha tempo, protege da pressão e prepara imediatamente a próxima ação",
                        "Exige dar três toques antes de olhar o campo",
                        "Impede que você use o pé não dominante"
                    ),
                    correctIndex = 0,
                    explanation = "Ao direcionar a bola no primeiro toque para a área livre, o jogador economiza um toque e já acelera ou passa."
                )
            ),
            practicalChallenge = "Realize 24 ações no 'Controle Orientado na Parede com Saída em 90°' sem precisar de segundo toque de ajuste.",
            linkedExerciseIds = listOf("ex_controle_orientado_giro", "ex_controle_orientado_parede_giro", "ex_passe_parede_orientado")
        ),
        CourseModule(
            id = "course_07_primeiro_toque",
            number = 7,
            title = "Primeiro Toque",
            presentation = "No futebol de alta velocidade, o primeiro toque define tudo: se você terá tempo para criar ou se perderá a bola na dividida seguinte.",
            objectives = listOf(
                "Calibrar a distância exata da bola após o primeiro toque (meio passo vs um passo à frente)",
                "Reconhecer quando jogar de primeira vs quando dominar para segurar",
                "Executar primeiro toque em zonas estreitas entre linhas"
            ),
            topics = listOf(
                "Raio de controle seguro ao receber sob pressão",
                "Primeiro toque defensivo vs primeiro toque agressivo",
                "Recepção no meio-espaço entre marcadores",
                "Sincronia entre pés, quadril e olhar"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — A Regra do Passo Exato",
                    levelLabel = "Base Técnica",
                    explanation = "O melhor primeiro toque não deixa a bola colada embaixo do seu corpo (o que trava sua passada) nem a manda a 3 metros (entregando ao zagueiro). Deixe-a exatamente à distância de um passo confortável à frente da perna que vai passar ou chutar em seguida.",
                    realGameExample = "Atacante recebe dentro da área e dá um primeiro toque suave de 60 cm diagonalmente à frente, ficando no ângulo perfeito para finalizar no segundo toque.",
                    practicalActivity = "Use um quadrado demarcado e exija que todas as recepções parem exatamente dentro de uma faixa de 50 cm à sua frente."
                ),
                CourseLesson(
                    title = "Aula 2 — Decisão no Primeiro Toque Entrelinhas",
                    levelLabel = "Leitura Tática",
                    explanation = "Antes de tocar, responda mentalmente: há espaço atrás de mim? Se sim, toque para girar. Há um marcador colado e um companheiro livre de frente? Jogue de primeira devolvendo o passe sem tentar girar contra a marcação.",
                    realGameExample = "Meia recebe de costas no círculo central, escuta ou vê dois marcadores fechando e faz parede limpa de primeira para o volante chegar de frente.",
                    practicalActivity = "Alterne no exercício 'Primeiro Toque Entrelinhas': 5 recepções girando + 5 paredes limpas de primeira."
                )
            ),
            reviewSummary = "Primeiro toque inteligente depende de leitura prévia: controle próximo na pressão, toque à frente no espaço aberto e parede de primeira quando estiver fechado.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Para onde deve ir a bola no primeiro toque antes de uma finalização?",
                    options = listOf(
                        "Presa exatamente entre os dois calcanhares",
                        "Cerca de um passo curto à frente/diagonal, abrindo espaço para a passada do chute",
                        "Lançada para trás do corpo"
                    ),
                    correctIndex = 1,
                    explanation = "Um toque curto à frente tira a bola de baixo do corpo e coloca na distância natural da passada de chute."
                )
            ),
            practicalChallenge = "Complete 30 recepções no exercício 'Primeiro Toque Direcionado' usando ambos os pés em ritmo contínuo.",
            linkedExerciseIds = listOf("ex_primeiro_toque_direcionado", "ex_primeiro_toque_entre_linhas", "ex_equip_parede_passe_cone_alvo")
        ),
        CourseModule(
            id = "course_08_marcacao",
            number = 8,
            title = "Marcação",
            presentation = "Marcar bem é muito mais inteligência postural e paciência do que força ou carrinhos arriscados. Quem sabe fechar ângulos desarma mais correndo menos.",
            objectives = listOf(
                "Adotar postura defensiva em perfil evitando ficar com pés paralelos",
                "Aprender a temporizar e induzir o atacante para o lado desejado",
                "Dominar o momento exato da aproximação e da recuperação"
            ),
            topics = listOf(
                "Postura em perfil (esgrimista) e centro de gravidade baixo",
                "Frenagem antes da distância de drible",
                "Indução de corredor: fechar o centro e empurrar para a lateral",
                "Marcação de linha de passe e interceptação"
            ),
            lessons = listOf(
                CourseLesson(
                    title = "Aula 1 — Postura de Contenção e Frenagem Inteligente",
                    levelLabel = "Base Defensiva",
                    explanation = "O erro número um ao marcar é correr direto em linha reta até o atacante: basta um drible simples para ser batido. Aproxime rápido nos primeiros metros, mas freie 1,5 metro antes com passos curtos, joelhos dobrados e um pé à frente do outro (perfil).",
                    realGameExample = "Lateral fecha rápido no ponta, freia a 1,5 metro de perfil protegendo o lado interno da área e acompanha passo a passo sem dar o bote precipitado.",
                    practicalActivity = "Treine arrancada de 4 metros seguida de frenagem em perfil defensivo sem deixar os pés cruzarem ao recuar."
                ),
                CourseLesson(
                    title = "Aula 2 — Direcionar o Adversário e Proteger Linhas de Passe",
                    levelLabel = "Aplicação Tática",
                    explanation = "Com o ângulo do seu corpo, você escolhe para onde o adversário pode ir. Ao fechar a diagonal central (protegendo o gol), você o obriga a jogar para a linha lateral, onde a linha do campo funciona como um marcador extra. Sem a bola próxima, priorize fechar a linha de passe vertical.",
                    realGameExample = "Volante se posiciona exatamente entre o zagueiro rival e o camisa 10 adversário, forçando o passe previsível para o lado.",
                    practicalActivity = "Execute o exercício 'Fechamento de Linha de Passe' e 'Zagueiro: Contenção em Perfil' por 20 minutos."
                )
            ),
            reviewSummary = "Não dê o bote por ansiedade: freie antes, mantenha o perfil baixo, tire o ângulo central e ataque a bola apenas quando o adversário alongar o toque.",
            quiz = listOf(
                CourseQuizQuestion(
                    question = "Por que o defensor deve evitar parar com os dois pés totalmente paralelos de frente para o driblador?",
                    options = listOf(
                        "Porque facilita levar uma caneta ou perder o tempo ao girar para trás",
                        "Porque é proibido pela regra do futebol",
                        "Porque aumenta muito a velocidade de reação lateral"
                    ),
                    correctIndex = 0,
                    explanation = "Com pés paralelos, o defensor não consegue recuar rápido nem proteger o espaço entre as pernas; o perfil mantém mobilidade."
                )
            ),
            practicalChallenge = "Complete 2 séries sem cruzar os pés no exercício 'Zagueiro: Contenção em Perfil e Cobertura'.",
            linkedExerciseIds = listOf("ex_zagueiro_perfil_cobertura", "ex_volante_fechamento_linha_passe", "ex_sem_equip_reacao_coordenacao")
        )
    )
}
