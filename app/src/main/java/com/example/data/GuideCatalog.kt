package com.example.data

object GuideCatalog {

    val allItems: List<GuideItem> = listOf(
        // ==================== MISSÕES (10) ====================
        GuideItem(
            id = "mission_01",
            numberCode = "M-01",
            title = "Bem-Vindo a Vice Beach",
            subtitle = "Prólogo • Liberdade Condicional",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.76f,
            mapY = 0.54f,
            summary = "Primeira missão em Ocean Drive após sair da condicional. Aprende as novas mecânicas de cobertura dinâmica, troca rápida de protagonista e fuga policial.",
            steps = listOf(
                "Encontra-te com o parceiro no parque de estacionamento atrás do Hotel Pastel em Vice Beach.",
                "Conduz o descapotável clássico pela Ocean Drive evitando os bloqueios da polícia local.",
                "Entra na garagem clandestina da Avenida das Palmeiras para trocar de matrícula e limpar o nível de procura."
            ),
            proTip = "Usa os becos estreitos paralelos à praia para despistar as patrulhas em menos de 45 segundos e garantir o objetivo de tempo.",
            reward = "$4.500 + Garagem Vice Beach",
            difficulty = 1,
            goldObjectives = listOf(
                "Terminar a fuga sem danificar o veículo acima de 10%",
                "Concluir a missão em menos de 04:30",
                "Não atropelar nenhum peão na Ocean Drive"
            )
        ),
        GuideItem(
            id = "mission_02",
            numberCode = "M-02",
            title = "Assalto ao Pawn & Gun",
            subtitle = "Ato I • Dinheiro Rápido",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.26f,
            mapY = 0.26f,
            summary = "Um golpe coordenado numa loja de penhores em Port Gellhorn que rapidamente foge ao controlo quando um segurança aciona o alarme silencioso.",
            steps = listOf(
                "Faz reconhecimento da entrada traseira e desativa a câmara de vigilância no poste esquerdo.",
                "Controla os reféns enquanto o parceiro arromba a caixa-forte nos fundos da loja.",
                "Elimina os reforços táticos junto à carrinha blindada e foge pela autoestrada costeira de Gellhorn."
            ),
            proTip = "Leva munições de ponta oca para neutralizar o segurança blindado antes de ele fechar a grade metálica.",
            reward = "$18.000 + Desbloqueio Loja Tática",
            difficulty = 2,
            goldObjectives = listOf(
                "Desativar as câmaras sem disparar",
                "Alcançar 80% de precisão nos disparos",
                "Fugir com 100% do dinheiro da caixa-forte"
            )
        ),
        GuideItem(
            id = "mission_03",
            numberCode = "M-03",
            title = "Fuga pelos Grassrivers",
            subtitle = "Ato I • Pântano Sem Lei",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.49f,
            mapY = 0.56f,
            summary = "Perseguição de alta velocidade em aerobarcos pelos canais alagados dos Grassrivers enquanto helicópteros de busca varrem o pântano com holofotes.",
            steps = listOf(
                "Rouba o aerobarco modificado no cais de madeira junto ao posto de combustível abandonado.",
                "Navega pelos túneis de mangue mantendo o motor em rotação máxima nas curvas abertas.",
                "Destrói os dois barcos de interceção disparando nos motores traseiros e atraca na cabana secreta."
            ),
            proTip = "Mantém-te debaixo das copas das árvores densas sempre que o holofote do helicóptero ficar vermelho para resetar a mira aérea.",
            reward = "$24.000 + Aerobarco Personalizado",
            difficulty = 3,
            goldObjectives = listOf(
                "Destruir os barcos perseguidores em menos de 90 segundos",
                "Não sofrer dano de jacarés ou obstáculos flutuantes",
                "Manter velocidade média acima de 75%"
            )
        ),
        GuideItem(
            id = "mission_04",
            numberCode = "M-04",
            title = "Noite Neon em Downtown",
            subtitle = "Ato II • Infiltração VIP",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.72f,
            mapY = 0.44f,
            summary = "Infiltração furtiva numa cobertura de luxo em Downtown Vice para clonar o cartão criptografado de um magnata das discotecas.",
            steps = listOf(
                "Veste o fato de técnico de som na carrinha de apoio e entra pelo elevador de serviço.",
                "Usa o scanner de frequência para localizar o telemóvel do alvo na pista VIP.",
                "Clona os dados mantendo-te a menos de 4 metros durante 20 segundos e escapa de paraquedas pelo terraço."
            ),
            proTip = "Se ativares a consola de luzes do DJ antes de abordar o alvo, os seguranças ficam distraídos durante 30 segundos extra.",
            reward = "$35.000 + Fato Neon Executivo",
            difficulty = 3,
            goldObjectives = listOf(
                "Completar toda a infiltração sem ser detetado",
                "Aterrar de paraquedas exatamente no barco de extração",
                "Clonar o cartão numa única tentativa"
            )
        ),
        GuideItem(
            id = "mission_05",
            numberCode = "M-05",
            title = "Carga Quente em Gellhorn",
            subtitle = "Ato II • Porto Industrial",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.22f,
            mapY = 0.16f,
            summary = "Intercepta um comboio de contentores no terminal portuário de Port Gellhorn utilizando uma grua gigante e um camião blindado.",
            steps = listOf(
                "Sobe à torre da grua norte e move o contentor azul marcado com o código 'LN-06'.",
                "Alterna para o segundo protagonista no solo para defender a área contra mercenários.",
                "Engata o reboque e abre caminho pelo bloqueio portuário até ao armazém de Ambrosia."
            ),
            proTip = "Dispara nos barris pressurizados junto ao portão sul para eliminar toda a segunda vaga de mercenários de uma só vez.",
            reward = "$42.500 + Camião Blindado",
            difficulty = 3,
            goldObjectives = listOf(
                "Mover o contentor em menos de 01:40",
                "Conseguir 12 tiros na cabeça durante a defesa",
                "Entregar a carga com integridade superior a 85%"
            )
        ),
        GuideItem(
            id = "mission_06",
            numberCode = "M-06",
            title = "Ponte das Leonida Keys",
            subtitle = "Ato II • Bloqueio Oceânico",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.56f,
            mapY = 0.84f,
            summary = "Uma emboscada espetacular em plena ponte oceânica das Leonida Keys sob tempestade tropical, com troca de veículos em movimento.",
            steps = listOf(
                "Posiciona as cargas EMP nos pilares centrais antes da passagem do comboio federal.",
                "Detona o pulso elétrico no instante exato em que a carrinha blindada passar pelo arco central.",
                "Salta para a lancha rápida por baixo da ponte e foge entre os ilhéus sob ondas fortes."
            ),
            proTip = "Equipa a submetralhadora compacta antes de entrar na lancha; o recuo menor ajuda muito com a ondulação da tempestade.",
            reward = "$55.000 + Lancha Interceptor",
            difficulty = 4,
            goldObjectives = listOf(
                "Ativar o EMP no comboio inteiro simultaneamente",
                "Abater o helicóptero tático antes de chegar à ilha sul",
                "Não cair na água durante a sequência da ponte"
            )
        ),
        GuideItem(
            id = "mission_07",
            numberCode = "M-07",
            title = "O Cofre do Hotel Malibu",
            subtitle = "Ato III • Grande Assalto",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.74f,
            mapY = 0.62f,
            summary = "O primeiro grande golpe planeado com duas abordagens possíveis: silenciosa pela ventilação submarina ou frontal com cortador térmico.",
            steps = listOf(
                "Escolhe a abordagem no quadro tático e coordena a equipa de apoio na marina adjacente.",
                "Abre as três fechaduras biométricas do cofre subterrâneo sincronizando os dois protagonistas.",
                "Recolhe as barras de ouro e os diamantes antes do gás neutralizador encher a câmara."
            ),
            proTip = "A abordagem silenciosa pela entrada da marina dá-te mais 55 segundos dentro do cofre para recolher 100% do saque secundário.",
            reward = "$180.000 + Mansão Costeira",
            difficulty = 4,
            goldObjectives = listOf(
                "Recolher todo o saque extra no cofre",
                "Hackear o painel biométrico sem errar",
                "Escapar sem perder nenhum membro da equipa"
            )
        ),
        GuideItem(
            id = "mission_08",
            numberCode = "M-08",
            title = "Corrida no Lago Leonida",
            subtitle = "Ato III • Alta Octanagem",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.LAKE_LEONIDA,
            mapX = 0.59f,
            mapY = 0.29f,
            summary = "Infiltra-te no circuito clandestino de supercarros à volta do Lago Leonida para conquistar o respeito do sindicato de corredores e descobrir o informador.",
            steps = listOf(
                "Vence a eliminatória noturna de 3 voltas na marginal do Lago Leonida usando nitro nas retas.",
                "Persegue o corredor traidor quando ele abandonar a pista rumo às docas industriais.",
                "Obriga o carro dele a imobilizar-se sem o destruir para interrogar o condutor."
            ),
            proTip = "Ativa o turbo apenas depois de sair das curvas de terra batida perto da barragem para não perder tração.",
            reward = "$65.000 + Supercarro Banshee VI",
            difficulty = 3,
            goldObjectives = listOf(
                "Fazer a volta mais rápida abaixo de 01:18",
                "Usar manobra PIT limpa para parar o traidor",
                "Não usar travão de emergência na última volta"
            )
        ),
        GuideItem(
            id = "mission_09",
            numberCode = "M-09",
            title = "Traição em Ambrosia",
            subtitle = "Ato III • Acerto de Contas",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.43f,
            mapY = 0.32f,
            summary = "Uma armadilha numa antiga refinaria de açúcar em Ambrosia coloca os protagonistas cercados por forças rivais ao pôr do sol.",
            steps = listOf(
                "Defende a entrada principal usando a torre elevada para controlar os dois flancos.",
                "Alterna para o parceiro no piso inferior para plantar explosivos nos geradores de reserva.",
                "Rompe o cerco com o veículo todo-o-terreno blindado através dos canaviais em chamas."
            ),
            proTip = "Recolhe o colete pesado escondido atrás da caldeira no piso intermédio antes de desencadear a vaga final.",
            reward = "$85.000 + Espingarda Tática MK-II",
            difficulty = 5,
            goldObjectives = listOf(
                "Zero uso de kits médicos durante o cerco",
                "Destruir os 3 veículos armados inimigos",
                "Escapar dos canaviais em menos de 02:10"
            )
        ),
        GuideItem(
            id = "mission_10",
            numberCode = "M-10",
            title = "O Grande Golpe de Leonida",
            subtitle = "Final • Reserva Federal de Vice",
            category = GuideCategory.MISSION,
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.70f,
            mapY = 0.50f,
            summary = "O clímax cinematográfico em toda a península: assalto simultâneo por terra, mar e ar à Reserva Financeira de Downtown Vice com fuga até às Keys.",
            steps = listOf(
                "Executa o apagão coordenado na subestação central enquanto a equipa entra pelo túnel de metro.",
                "Perfura o cofre principal e coordena a extração aérea por helicóptero de carga pesada.",
                "Sobrevive ao nível máximo de 6 estrelas cruzando Vice Beach até ao ponto de extração nas Leonida Keys."
            ),
            proTip = "Guarda o lança-granadas e os mísseis teleguiados para o confronto final na ponte sul onde os caças tentam intercetar a extração.",
            reward = "$2.500.000 + Final Principal",
            difficulty = 5,
            goldObjectives = listOf(
                "Completar o golpe em menos de 18:00",
                "Zero baixas na equipa de suporte",
                "Manter pelo menos 95% do ouro até à extração final"
            )
        ),

        // ==================== EASTER EGGS & SEGREDOS (8) ====================
        GuideItem(
            id = "egg_01",
            numberCode = "EE-01",
            title = "Jacaré Gigante dos Grassrivers",
            subtitle = "Lenda Urbana do Pântano",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.45f,
            mapY = 0.61f,
            summary = "Um crocodilo albino colossal de 7 metros aparece nas águas enevoadas da lagoa sul dos Grassrivers quando há nevoeiro espesso.",
            steps = listOf(
                "Desloca-te até à ponte de madeira partida no setor sudoeste dos Grassrivers.",
                "Espera até entre as 01:00 e as 04:00 da manhã com tempo nublado ou nevoeiro.",
                "Usa a câmara do telemóvel para fotografar o brilho vermelho dos olhos na margem — o jacaré emerge por 15 segundos."
            ),
            proTip = "Não entres na água para tirar a foto; usa o zoom máximo a partir do cais ou de um aerobarco estacionado.",
            reward = "Troféu Secreto + Foto Viral",
            difficulty = 2,
            triggerCondition = "01:00 – 04:00 • Nevoeiro"
        ),
        GuideItem(
            id = "egg_02",
            numberCode = "EE-02",
            title = "Fantasma do Hotel Ocean View",
            subtitle = "Tributo Clássico de 1986",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.77f,
            mapY = 0.59f,
            summary = "Um quarto histórico no último andar de um hotel Art Déco reproduz músicas synthwave distorcidas e projeta uma silhueta retro na varanda.",
            steps = listOf(
                "Entra no hotel Art Déco cor-de-rosa na primeira linha de Vice Beach à meia-noite.",
                "Sobe até à cobertura e olha pela janela do quarto 1986 virada para o oceano.",
                "Sintoniza o rádio portátil na frequência 86.0 FM para ouvir uma transmissão escondida."
            ),
            proTip = "Aponta a lanterna para a mesa de cabeceira através do vidro para revelar um mapa clássico dobrado.",
            reward = "T-Shirt Retro '86 Desbloqueada",
            difficulty = 1,
            triggerCondition = "00:00 – 02:00 • Qualquer clima"
        ),
        GuideItem(
            id = "egg_03",
            numberCode = "EE-03",
            title = "OVNI Submerso nas Leonida Keys",
            subtitle = "Mistério Abissal",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.43f,
            mapY = 0.87f,
            summary = "No fundo do recife ao largo do extremo oeste das Leonida Keys repousa uma nave disco metálica emitindo interferência de sonar.",
            steps = listOf(
                "Obtém um fato de mergulho ou um mini-submarino na marina das Keys.",
                "Mergulha 45 metros a sudoeste do farol antigo onde as bolhas sobem em círculo perfeito.",
                "Aproxima-te da escotilha brilhante para ouvir o código morse alienígena."
            ),
            proTip = "O sonar do mini-submarino começa a piscar em ciano quando estás a menos de 80 metros do disco.",
            reward = "Entrada Secreta no Arquivo + Bónus $10.000",
            difficulty = 3,
            triggerCondition = "Equipamento de Mergulho"
        ),
        GuideItem(
            id = "egg_04",
            numberCode = "EE-04",
            title = "Apartamento 3C da Motosserra",
            subtitle = "Referência Cinematográfica",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.75f,
            mapY = 0.51f,
            summary = "O icónico apartamento escondido num motel de pastelaria regressa totalmente remodelado com detalhes nostálgicos na casa de banho.",
            steps = listOf(
                "Procura o motel verde-água dois quarteirões a oeste do calçadão de Vice Beach.",
                "Sobe as escadas exteriores até à porta entreaberta marcada com '3C'.",
                "Inspeciona o espelho e a banheira para ativar uma linha de diálogo exclusiva."
            ),
            proTip = "Visita este local com ambos os protagonistas em momentos diferentes para ouvir dois diálogos únicos.",
            reward = "Diálogo Secreto + Colecionável",
            difficulty = 1,
            triggerCondition = "Qualquer hora"
        ),
        GuideItem(
            id = "egg_05",
            numberCode = "EE-05",
            title = "Cabana do Influencer Perdido",
            subtitle = "Sátira Social de Leonida",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.37f,
            mapY = 0.28f,
            summary = "No meio de uma clareira isolada em Ambrosia existe uma cabana cheia de ring-lights ligadas a um gerador solar a transmitir para zero espectadores.",
            steps = listOf(
                "Segue a estrada de terra a noroeste do lago secundário de Ambrosia.",
                "Atravessa a ponte de troncos caídos e segue o som de música pop em loop.",
                "Interage com o tripé da câmara para gravar um cameo engraçado que aparece nas redes sociais do jogo."
            ),
            proTip = "Se voltares 24 horas depois no jogo, o vídeo que gravaste aparece em destaque no feed social do telemóvel.",
            reward = "Post Viral no Feed In-Game",
            difficulty = 1,
            triggerCondition = "Qualquer hora"
        ),
        GuideItem(
            id = "egg_06",
            numberCode = "EE-06",
            title = "Estátua no Fundo do Lago Leonida",
            subtitle = "Relíquia Afundada",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.LAKE_LEONIDA,
            mapX = 0.61f,
            mapY = 0.31f,
            summary = "Uma estátua monumental de um flamingo dourado gigante com óculos de sol está submersa exatamente no ponto mais fundo do Lago Leonida.",
            steps = listOf(
                "Aluga um jet-ski no cais norte do Lago Leonida e navega até ao centro geográfico do lago.",
                "Mergulha junto às ruínas da antiga torre de vigia submersa.",
                "Contorna a base da estátua para ler a placa gravada com coordenadas misteriosas."
            ),
            proTip = "Usa óculos de mergulho para melhorar drasticamente a visibilidade na água turva do lago.",
            reward = "Coordenadas Secretas + Pingente Flamingo",
            difficulty = 2,
            triggerCondition = "Dia claro (melhor visibilidade)"
        ),
        GuideItem(
            id = "egg_07",
            numberCode = "EE-07",
            title = "Rádio Pirata das 03:00",
            subtitle = "Sinal Fantasma de Gellhorn",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.28f,
            mapY = 0.33f,
            summary = "Uma antena de rádio enferrujada no cimo de um silo em Port Gellhorn transmite previsões bizarras e números codificados exatamente às 03:00.",
            steps = listOf(
                "Estaciona junto ao complexo industrial abandonado na margem sul de Port Gellhorn.",
                "Sobe a escada metálica até à plataforma da antena principal antes das 03:00.",
                "Fica perto do transmissor quando o relógio bater 03:00 para desbloquear a frequência oculta no rádio do carro."
            ),
            proTip = "Grava os 4 dígitos ditos na transmissão — abrem um cacifo com dinheiro no porto.",
            reward = "Estação Secreta + $15.000 no Cacifo",
            difficulty = 2,
            triggerCondition = "03:00 – 03:30"
        ),
        GuideItem(
            id = "egg_08",
            numberCode = "EE-08",
            title = "Garagem Retro Synthwave",
            subtitle = "Santuário dos Anos 80",
            category = GuideCategory.EASTER_EGG,
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.71f,
            mapY = 0.40f,
            summary = "Atrás de um mural grafitado com palmeiras neon em Downtown Vice esconde-se uma porta de garagem secreta com arcadas jogáveis e néons roxos.",
            steps = listOf(
                "Procura o beco das galerias de arte em Downtown Vice e encontra o mural com 6 palmeiras.",
                "Buzina 3 vezes em frente à porta cinzenta com um carro desportivo clássico.",
                "A porta abre automaticamente revelando a garagem secreta e uma máquina arcade funcional."
            ),
            proTip = "Bater o recorde da máquina arcade dentro da garagem dá-te uma pintura camaleão gratuita.",
            reward = "Pintura Neon Camaleão + Arcade",
            difficulty = 2,
            triggerCondition = "Conduzir Carro Clássico"
        ),

        // ==================== ARMAS RARAS (7) ====================
        GuideItem(
            id = "weapon_01",
            numberCode = "AR-01",
            title = "Revólver Dourado de Vice",
            subtitle = "Pistola Pesada • Edição Única",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.75f,
            mapY = 0.65f,
            summary = "Revólver gravado a ouro maciço com poder de paragem devastador capaz de perfurar coletes ligeiros com um único disparo preciso.",
            steps = listOf(
                "Resolve as 3 pistas fotográficas deixadas na marina de Vice Beach.",
                "Acede ao cofre escondido debaixo do soalho da casa de barcos abandonada.",
                "Recolhe o Revólver Dourado — fica permanentemente disponível no teu arsenal."
            ),
            proTip = "Acertar 25 tiros na cabeça com esta arma desbloqueia o bónus de recarregamento rápido de 20%.",
            reward = "Arma Permanente no Arsenal",
            difficulty = 3,
            weaponStats = WeaponStats(damage = 94, fireRate = 42, range = 72, accuracy = 88),
            rarityLabel = "LENDÁRIA"
        ),
        GuideItem(
            id = "weapon_02",
            numberCode = "AR-02",
            title = "Catana Neon de Ocean Beach",
            subtitle = "Corpo-a-Corpo • Corte Elétrico",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.77f,
            mapY = 0.49f,
            summary = "Lâmina de aço forjado com fio luminescente ciano encontrada na vitrine secreta de um antiquário noturno perto da praia.",
            steps = listOf(
                "Visita o beco atrás da loja de discos vintage em Ocean Beach depois das 22:00.",
                "Sobe pelas escadas de incêndio até à claraboia aberta do segundo piso.",
                "Abre a caixa lacada a preto para obter a Catana Neon."
            ),
            proTip = "O ataque em corrida com a Catana permite neutralizar alvos silenciosamente sem alertar guardas próximos.",
            reward = "Arma Corpo-a-Corpo Única",
            difficulty = 2,
            weaponStats = WeaponStats(damage = 88, fireRate = 76, range = 18, accuracy = 100),
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "weapon_03",
            numberCode = "AR-03",
            title = "Caçadeira Tática do Pântano",
            subtitle = "Espingarda Automática • Curta Distância",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.53f,
            mapY = 0.52f,
            summary = "Caçadeira modificada por contrabandistas dos Grassrivers com carregador tambor de 16 cartuchos e dispersão concentrada.",
            steps = listOf(
                "Localiza o barco encalhado no canal central dos Grassrivers.",
                "Neutraliza os 4 contrabandistas que guardam o acampamento.",
                "Abre a mala militar impermeável dentro da cabine do capitão."
            ),
            proTip = "Imbatível em combates dentro de interiores e assaltos a cofres estreitos.",
            reward = "Caçadeira + 64 Cartuchos",
            difficulty = 3,
            weaponStats = WeaponStats(damage = 96, fireRate = 64, range = 34, accuracy = 58),
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "weapon_04",
            numberCode = "AR-04",
            title = "Submetralhadora Cromada '86",
            subtitle = "SMG Clássica • Alta Cadência",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.69f,
            mapY = 0.46f,
            summary = "Submetralhadora cromada compacta inspirada nos anos 80 com cadência frenética e excelente controlo ao disparar a partir de veículos.",
            steps = listOf(
                "Acede ao estacionamento subterrâneo do antigo centro comercial de Downtown Vice.",
                "Procura a carrinha clássica estacionada no piso -3 com as luzes de emergência ligadas.",
                "Força a bagageira para recolher a SMG Cromada '86."
            ),
            proTip = "Equipa o silenciador tático na loja de armas para a transformar na melhor arma de perseguição em carro.",
            reward = "SMG Cromada + Carregador Estendido",
            difficulty = 2,
            weaponStats = WeaponStats(damage = 62, fireRate = 95, range = 55, accuracy = 70),
            rarityLabel = "RARA"
        ),
        GuideItem(
            id = "weapon_05",
            numberCode = "AR-05",
            title = "Sniper Flamingo de Precisão",
            subtitle = "Espingarda de Longo Alcance • Pintura Vice",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.47f,
            mapY = 0.22f,
            summary = "Espingarda de ferrolho de calibre pesado com mira térmica integrada e acabamento exclusivo rosa-magenta e carbono.",
            steps = listOf(
                "Sobe à torre de comunicação mais alta no norte de Ambrosia.",
                "Desativa a caixa de segurança no topo para abrir o compartimento técnico.",
                "Recolhe a Sniper Flamingo com mira térmica pré-instalada."
            ),
            proTip = "A mira térmica permite detetar inimigos escondidos atrás da vegetação densa dos Grassrivers.",
            reward = "Sniper + Mira Térmica",
            difficulty = 4,
            weaponStats = WeaponStats(damage = 98, fireRate = 28, range = 100, accuracy = 99),
            rarityLabel = "LENDÁRIA"
        ),
        GuideItem(
            id = "weapon_06",
            numberCode = "AR-06",
            title = "Arpão de Caça das Keys",
            subtitle = "Arma Especial • Silenciosa & Subaquática",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.64f,
            mapY = 0.79f,
            summary = "Lança-arpões pneumático capaz de disparar debaixo de água e perfurar pneus de veículos blindados em silêncio absoluto.",
            steps = listOf(
                "Explora os destroços do cargueiro encalhado na primeira grande ilha das Leonida Keys.",
                "Nada até ao porão da proa pelo rasgão lateral do casco.",
                "Retira o Arpão de Caça do suporte de mergulho."
            ),
            proTip = "Os dardos podem ser recuperados do chão ou das superfícies para poupar munições.",
            reward = "Arpão Subaquático Permanente",
            difficulty = 2,
            weaponStats = WeaponStats(damage = 84, fireRate = 30, range = 60, accuracy = 90),
            rarityLabel = "RARA"
        ),
        GuideItem(
            id = "weapon_07",
            numberCode = "AR-07",
            title = "Lança-Granadas de Gellhorn",
            subtitle = "Armamento Pesado • Protótipo Industrial",
            category = GuideCategory.WEAPON,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.20f,
            mapY = 0.12f,
            summary = "Lança-granadas rotativo de 6 disparos recuperado de um contentor militar extraviado no estaleiro de Port Gellhorn.",
            steps = listOf(
                "Entra na zona restrita do estaleiro norte de Port Gellhorn pelo túnel de escoamento.",
                "Abre o contentor vermelho numerado '06-X' usando o maçarico portátil.",
                "Recolhe o protótipo e escapa rapidamente antes da chegada do helicóptero de patrulha."
            ),
            proTip = "Um único disparo certeiro neutraliza qualquer bloqueio policial na autoestrada.",
            reward = "Arma Pesada + 18 Granadas",
            difficulty = 4,
            weaponStats = WeaponStats(damage = 100, fireRate = 48, range = 68, accuracy = 62),
            rarityLabel = "LENDÁRIA"
        ),

        // ==================== CARTAS COLECIONÁVEIS (8) ====================
        GuideItem(
            id = "card_01",
            numberCode = "CC-01",
            title = "Carta #01 — Rei de Vice Beach",
            subtitle = "Série Leonida Clássica (1/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.78f,
            mapY = 0.58f,
            summary = "Carta holográfica rara escondida no posto de nadador-salvador número 6 na faixa de areia de Vice Beach.",
            steps = listOf(
                "Caminha pela praia central até à torre de vigia azul-turquesa com o número 6.",
                "Sobe a pequena escada de madeira até à varanda da torre.",
                "A carta brilhante está pousada em cima do banco junto aos binóculos."
            ),
            proTip = "Durante a noite o reflexo ciano da carta torna-se visível a mais de 20 metros de distância.",
            reward = "+1.500 XP + 1/8 Coleção Ouro",
            difficulty = 1,
            rarityLabel = "RARA"
        ),
        GuideItem(
            id = "card_02",
            numberCode = "CC-02",
            title = "Carta #02 — Dama de Ocean Drive",
            subtitle = "Série Leonida Clássica (2/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.75f,
            mapY = 0.46f,
            summary = "Encontrada no balcão exterior da esplanada Art Déco no topo do clube noturno mais famoso de Ocean Drive.",
            steps = listOf(
                "Entra no clube noturno de néon rosa na zona norte de Vice Beach.",
                "Sobe pelas escadas laterais da piscina até ao bar panorâmico.",
                "Recolhe a carta ao lado da taça de neon sobre o balcão VIP."
            ),
            proTip = "Podes recolher esta carta durante o dia quando o clube está vazio e sem seguranças.",
            reward = "+1.500 XP + 2/8 Coleção Ouro",
            difficulty = 1,
            rarityLabel = "RARA"
        ),
        GuideItem(
            id = "card_03",
            numberCode = "CC-03",
            title = "Carta #03 — Ás dos Grassrivers",
            subtitle = "Série Leonida Clássica (3/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.44f,
            mapY = 0.50f,
            summary = "Escondida dentro de um velho autocarro escolar enferrujado parcialmente afundado nos pântanos dos Grassrivers.",
            steps = listOf(
                "Segue de aerobarco para a zona noroeste dos Grassrivers junto às árvores cipreste.",
                "Aproxima-te do autocarro amarelo tombado de lado na lama.",
                "Entra pela janela traseira partida — a carta está sobre o banco do condutor."
            ),
            proTip = "Observa a superfície da água antes de sair do barco; há frequentemente jacarés junto ao autocarro.",
            reward = "+2.000 XP + 3/8 Coleção Ouro",
            difficulty = 2,
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "card_04",
            numberCode = "CC-04",
            title = "Carta #04 — Valete de Gellhorn",
            subtitle = "Série Leonida Clássica (4/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.29f,
            mapY = 0.21f,
            summary = "Carta colecionável colocada no balcão de uma oficina de motas customizadas nos subúrbios de Port Gellhorn.",
            steps = listOf(
                "Dirige-te à estrada secundária leste de Port Gellhorn junto ao motel de estrada.",
                "Entra na garagem aberta com o letreiro luminoso de uma chave inglesa.",
                "Recolhe a carta em cima da bancada de ferramentas vermelha."
            ),
            proTip = "Verifica também a parede ao lado — há um mapa com dicas de saltos acrobáticos.",
            reward = "+1.500 XP + 4/8 Coleção Ouro",
            difficulty = 1,
            rarityLabel = "RARA"
        ),
        GuideItem(
            id = "card_05",
            numberCode = "CC-05",
            title = "Carta #05 — Coringa das Keys",
            subtitle = "Série Leonida Clássica (5/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.49f,
            mapY = 0.86f,
            summary = "Carta edição especial no topo do velho farol branco das Leonida Keys com vista panorâmica de 360 graus sobre o mar.",
            steps = listOf(
                "Atravessa a ponte principal das Leonida Keys até à terceira ilha.",
                "Segue o trilho de areia branca até ao farol histórico no cabo sul.",
                "Sobe as escadas em espiral até à varanda da lanterna para apanhar a carta."
            ),
            proTip = "Excelente ponto de observação ao pôr do sol e local de salto de paraquedas.",
            reward = "+2.500 XP + 5/8 Coleção Ouro",
            difficulty = 2,
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "card_06",
            numberCode = "CC-06",
            title = "Carta #06 — Barão de Ambrosia",
            subtitle = "Série Leonida Clássica (6/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.40f,
            mapY = 0.37f,
            summary = "Guardada no interior do vagão de comboio histórico estacionado na antiga estação ferroviária de Ambrosia.",
            steps = listOf(
                "Localiza a linha férrea desativada a sul do centro de Ambrosia.",
                "Sobe para a plataforma de madeira da estação antiga.",
                "Entra no vagão central aberto — a carta está em cima da mesa vintage."
            ),
            proTip = "Podes chegar de mota diretamente pelos carris evitando o trânsito da estrada principal.",
            reward = "+2.000 XP + 6/8 Coleção Ouro",
            difficulty = 2,
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "card_07",
            numberCode = "CC-07",
            title = "Carta #07 — Piloto do Lago",
            subtitle = "Série Leonida Clássica (7/8)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.LAKE_LEONIDA,
            mapX = 0.56f,
            mapY = 0.25f,
            summary = "Escondida dentro do hangar de hidroaviões na margem noroeste do Lago Leonida.",
            steps = listOf(
                "Conduz até à pista de terra batida junto à margem norte do Lago Leonida.",
                "Entra no hangar metálico aberto onde está estacionado um hidroavião clássico.",
                "Sobe as escadas até ao pequeno escritório no mezanino para recolher a carta."
            ),
            proTip = "Aproveita o hidroavião estacionado fora do hangar para voar diretamente até à Carta #08.",
            reward = "+2.000 XP + 7/8 Coleção Ouro",
            difficulty = 2,
            rarityLabel = "ÉPICA"
        ),
        GuideItem(
            id = "card_08",
            numberCode = "CC-08",
            title = "Carta #08 — Lenda de 1986",
            subtitle = "Série Leonida Clássica (8/8 • Final)",
            category = GuideCategory.CARD,
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.73f,
            mapY = 0.37f,
            summary = "A carta mais cobiçada de toda a coleção, colocada no heliporto do arranha-céus mais alto de Downtown Vice.",
            steps = listOf(
                "Arranja um helicóptero no heliporto da marina ou no aeroporto de Vice.",
                "Aterra no topo da torre espelhada central de Downtown Vice.",
                "Recolhe a Carta Ouro junto ao letreiro luminoso da cobertura para completar o baralho."
            ),
            proTip = "Completar as 8 cartas desbloqueia o conjunto exclusivo 'Colecionador de Leonida' + $100.000.",
            reward = "$100.000 + Conjunto Exclusivo Ouro",
            difficulty = 3,
            rarityLabel = "LENDÁRIA"
        ),

        // ==================== ATIVIDADES 100% (5) ====================
        GuideItem(
            id = "activity_01",
            numberCode = "AT-01",
            title = "Saltos Acrobáticos — Circuito Vice",
            subtitle = "Desafio 100% • 15 Rampas",
            category = GuideCategory.ACTIVITY,
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.73f,
            mapY = 0.58f,
            summary = "Completa a série de saltos acrobáticos sobre canais, garagens de estacionamento e pontes elevadiças em Vice City.",
            steps = listOf(
                "Escolhe uma mota desportiva leve ou um supercarro com turbo melhorado.",
                "Aproxima-te de cada rampa alinhado ao centro para ativar a câmara cinematográfica limpa.",
                "Aterra sobre as quatro rodas (ou duas na mota) dentro da zona de aterragem marcada."
            ),
            proTip = "Controla a inclinação no ar com o analógico esquerdo para pousar perfeitamente plano e não falhar o registo.",
            reward = "+4% Progresso 100% + Pintura Cromada",
            difficulty = 3
        ),
        GuideItem(
            id = "activity_02",
            numberCode = "AT-02",
            title = "Corridas de Aerobarco",
            subtitle = "Desafio 100% • Liga dos Pântanos",
            category = GuideCategory.ACTIVITY,
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.51f,
            mapY = 0.63f,
            summary = "Vence as 4 provas oficiais de aerobarco nos circuitos estreitos e rampas naturais dos Grassrivers.",
            steps = listOf(
                "Inscreve-te no cais principal dos Grassrivers junto ao painel de provas.",
                "Usa derrapagens controladas antes das curvas em U para manter a hélice em rotação máxima.",
                "Conquista o 1.º lugar nos circuitos Mangue, Lagoa, Canal Noturno e Grande Pântano."
            ),
            proTip = "Corta pelos bancos de lama rasa — o aerobarco desliza ainda mais rápido na lama do que na água funda.",
            reward = "$40.000 + Aerobarco Turbo",
            difficulty = 3
        ),
        GuideItem(
            id = "activity_03",
            numberCode = "AT-03",
            title = "Lista Import / Export de Luxo",
            subtitle = "Desafio 100% • 10 Veículos Raros",
            category = GuideCategory.ACTIVITY,
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.25f,
            mapY = 0.19f,
            summary = "Localiza e entrega 10 supercarros e clássicos raros sem danos no cais de exportação de Port Gellhorn.",
            steps = listOf(
                "Verifica a lista de modelos procurados no quadro da garagem portuária.",
                "Procura os carros em bairros de luxo de Vice Beach, Downtown e pistas do Lago Leonida.",
                "Entrega cada veículo no contentor do porto sem nível de procura ativo."
            ),
            proTip = "Se o carro ficar riscado durante a perseguição, passa numa oficina rápida antes de entregar para receber o pagamento máximo.",
            reward = "$150.000 + Desconto Garagens",
            difficulty = 3
        ),
        GuideItem(
            id = "activity_04",
            numberCode = "AT-04",
            title = "Campeonato de Jet-Ski das Keys",
            subtitle = "Desafio 100% • Circuito Tropical",
            category = GuideCategory.ACTIVITY,
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.67f,
            mapY = 0.74f,
            summary = "Compete em slaloms de alta velocidade por entre recifes, barcos ancorados e arcos da ponte oceânica das Leonida Keys.",
            steps = listOf(
                "Fala com o organizador na praia da ilha oriental das Keys durante o dia.",
                "Passa dentro de todas as boias luminosas sem falhar nenhum portal.",
                "Vence as três etapas para conquistar a Taça das Leonida Keys."
            ),
            proTip = "Inclina-te para trás ao passar nas ondas grandes para saltar por cima da espuma sem perder velocidade.",
            reward = "$30.000 + Jet-Ski Edição Neon",
            difficulty = 2
        ),
        GuideItem(
            id = "activity_05",
            numberCode = "AT-05",
            title = "Assaltos a Lojas 24h (20/20)",
            subtitle = "Desafio 100% • Circuito de Leonida",
            category = GuideCategory.ACTIVITY,
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.36f,
            mapY = 0.21f,
            summary = "Conclui assaltos rápidos às 20 lojas de conveniência espalhadas pelas autoestradas de Leonida para desbloquear o marco de 100%.",
            steps = listOf(
                "Estaciona sempre o carro de fuga virado para a estrada principal com a porta do condutor livre.",
                "Intimida o caixa rapidamente sem disparar contra civis para manter a resposta policial em 2 estrelas.",
                "Alterna de máscara após cada golpe para reduzir a velocidade de identificação policial."
            ),
            proTip = "Fazer 3 lojas seguidas na mesma autoestrada com uma mota ágil acelera imenso a conclusão do desafio.",
            reward = "$50.000 + Máscara Dourada",
            difficulty = 2
        )
    )

    val byId: Map<String, GuideItem> = allItems.associateBy { it.id }

    fun itemsForCategory(category: GuideCategory): List<GuideItem> =
        allItems.filter { it.category == category }
}
