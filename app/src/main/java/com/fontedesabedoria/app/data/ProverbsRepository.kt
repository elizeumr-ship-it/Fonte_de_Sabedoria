package com.fontedesabedoria.app.data

/**
 * Base interna 100% offline com 168 versículos distintos do livro de Provérbios
 * na Nova Versão Internacional (NVI) em português, cobrindo todos os 31 capítulos
 * e distribuídos igualmente entre os 6 temas (28 provérbios por tema).
 */
object ProverbsRepository {

    val allProverbs: List<Proverb> = listOf(
        // Sabedoria (28)
        Proverb(
            text = "Ouça o sábio e aumente o seu aprendizado, e o que tem discernimento obtenha orientação.",
            chapter = 1,
            verse = 5,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O temor do Senhor é o princípio do conhecimento; os insensatos desprezam a sabedoria e a disciplina.",
            chapter = 1,
            verse = 7,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Faça o seu ouvido atento à sabedoria e incline o coração para o discernimento.",
            chapter = 2,
            verse = 2,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Porque o Senhor é quem dá sabedoria; da sua boca procedem o conhecimento e o entendimento.",
            chapter = 2,
            verse = 6,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Pois a sabedoria entrará em seu coração, e o conhecimento será agradável à sua alma.",
            chapter = 2,
            verse = 10,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Feliz é quem encontra a sabedoria, quem adquire entendimento.",
            chapter = 3,
            verse = 13,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "A sabedoria é árvore de vida para os que a abraçam; quem a segura será feliz.",
            chapter = 3,
            verse = 18,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Adquira sabedoria, adquira entendimento; não se esqueça das minhas palavras nem delas se afaste.",
            chapter = 4,
            verse = 5,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O princípio da sabedoria é este: adquira sabedoria; com tudo o que você possui, adquira entendimento.",
            chapter = 4,
            verse = 7,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Meu filho, dê atenção à minha sabedoria, incline os ouvidos para o meu discernimento.",
            chapter = 5,
            verse = 1,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Para que você mantenha o bom senso e os seus lábios guardem o conhecimento.",
            chapter = 5,
            verse = 2,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Diga à sabedoria: \"Você é minha irmã\", e chame ao entendimento \"meu parente\".",
            chapter = 7,
            verse = 4,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Pois a sabedoria é mais preciosa do que rubis; nada do que você possa desejar se compara a ela.",
            chapter = 8,
            verse = 11,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Amo os que me amam, e os que me procuram me encontram.",
            chapter = 8,
            verse = 17,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Instrua o sábio, e ele será ainda mais sábio; ensine o justo, e ele aumentará o seu saber.",
            chapter = 9,
            verse = 9,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O temor do Senhor é o princípio da sabedoria, e o conhecimento do Santo é entendimento.",
            chapter = 9,
            verse = 10,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Os sábios acumulam conhecimento, mas a boca do insensato convida à ruína.",
            chapter = 10,
            verse = 14,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Quando vem o orgulho, chega a desgraça, mas a sabedoria está com os humildes.",
            chapter = 11,
            verse = 2,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O caminho do insensato parece-lhe justo, mas o sábio ouve os conselhos.",
            chapter = 12,
            verse = 15,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O ensinamento dos sábios é fonte de vida, e afasta a pessoa das armadilhas da morte.",
            chapter = 13,
            verse = 14,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O inexperiente acredita em qualquer coisa, mas o prudente examina bem os seus passos.",
            chapter = 14,
            verse = 15,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O temor do Senhor ensina a sabedoria, e a humildade antecede a honra.",
            chapter = 15,
            verse = 33,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Como é melhor adquirir sabedoria do que ouro! E melhor escolher o entendimento do que a prata!",
            chapter = 16,
            verse = 16,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Ouça o conselho e aceite a disciplina, para que ao final você se torne sábio.",
            chapter = 19,
            verse = 20,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Compre a verdade e não abra mão dela; compre sabedoria, disciplina e discernimento.",
            chapter = 23,
            verse = 23,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Com sabedoria se constrói a casa, e com entendimento ela se firma.",
            chapter = 24,
            verse = 3,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Saiba que a sabedoria também é boa para a sua alma; se você a encontrar, haverá futuro e a sua esperança não será frustrada.",
            chapter = 24,
            verse = 14,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Quem confia em si mesmo é insensato, mas quem anda segundo a sabedoria não corre perigo.",
            chapter = 28,
            verse = 26,
            theme = ProverbTheme.SABEDORIA
        ),

        // Trabalho e Diligência (28)
        Proverb(
            text = "Vá observar a formiga, preguiçoso! Considere os caminhos dela e seja sábio.",
            chapter = 6,
            verse = 6,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Até quando você vai ficar deitado, preguiçoso? Quando se levantará de seu sono?",
            chapter = 6,
            verse = 9,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "As mãos preguiçosas empobrecem, mas as mãos diligentes enriquecem.",
            chapter = 10,
            verse = 4,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Aquele que faz a colheita no verão é filho sensato, mas aquele que dorme durante a ceifa é filho que causa vergonha.",
            chapter = 10,
            verse = 5,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Há quem dê generosamente e veja aumentar suas riquezas; outros retêm o que deveriam dar e caem na pobreza.",
            chapter = 11,
            verse = 24,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O generoso prosperará; quem dá alívio aos outros, alívio receberá.",
            chapter = 11,
            verse = 25,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Quem cultiva a sua terra terá pão com fartura, mas quem corre atrás de fantasias não tem juízo.",
            chapter = 12,
            verse = 11,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "A mão dos diligentes governará, mas a preguiça leva à escravidão.",
            chapter = 12,
            verse = 24,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O preguiçoso não aproveita a sua caça, mas o diligente dá valor aos seus bens.",
            chapter = 12,
            verse = 27,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O preguiçoso deseja e nada consegue, mas o desejo dos diligentes será plenamente satisfeito.",
            chapter = 13,
            verse = 4,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O dinheiro ganho com desonestidade diminuirá, mas quem o ajunta aos poucos terá cada vez mais.",
            chapter = 13,
            verse = 11,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Onde não há bois, o celeiro fica vazio, mas com a força do boi vem a grande colheita.",
            chapter = 14,
            verse = 4,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Todo trabalho árduo traz proveito, mas o só falar leva à pobreza.",
            chapter = 14,
            verse = 23,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O caminho do preguiçoso é cheio de espinhos, mas o caminho do justo é uma estrada plana.",
            chapter = 15,
            verse = 19,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Consagre ao Senhor tudo o que você faz, e os seus planos serão bem-sucedidos.",
            chapter = 16,
            verse = 3,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Quem é negligente no seu trabalho é irmão daquele que destrói.",
            chapter = 18,
            verse = 9,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "A preguiça leva ao sono profundo, e o indolente passa fome.",
            chapter = 19,
            verse = 15,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O preguiçoso não ara a terra na estação própria; mas na época da colheita procura, e não acha nada.",
            chapter = 20,
            verse = 4,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Não ame o sono, para que você não empobreça; abra os olhos e terá alimento de sobra.",
            chapter = 20,
            verse = 13,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Os planos do diligente levam à fartura, mas a pressa excessiva conduz à pobreza.",
            chapter = 21,
            verse = 5,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Na casa do sábio há comida e azeite armazenados, mas o tolo devora tudo o que pode.",
            chapter = 21,
            verse = 20,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Você conhece alguém habilidoso no seu trabalho? Ele servirá diante de reis; não servirá diante de pessoas comuns.",
            chapter = 22,
            verse = 29,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Não esgote suas forças tentando ficar rico; tenha bom senso!",
            chapter = 23,
            verse = 4,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Primeiro termine o seu trabalho fora e deixe pronta a sua lavoura; depois construa a sua casa.",
            chapter = 24,
            verse = 27,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Como a porta gira nos seus gonzos, assim o preguiçoso se revira na sua cama.",
            chapter = 26,
            verse = 14,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "O preguiçoso acha-se mais sábio do que sete homens que respondem com bom senso.",
            chapter = 26,
            verse = 16,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Procure conhecer bem a condição das suas ovelhas e cuide com atenção dos seus rebanhos.",
            chapter = 27,
            verse = 23,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Quem lavra a sua terra terá comida com fartura, mas quem persegue fantasias se fartará de miséria.",
            chapter = 28,
            verse = 19,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),

        // Palavras e Prudência (28)
        Proverb(
            text = "Afaste da sua boca as palavras perversas; fique longe dos seus lábios a maldade.",
            chapter = 4,
            verse = 24,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "A boca do justo é fonte de vida, mas a boca dos ímpios abriga a violência.",
            chapter = 10,
            verse = 11,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quando há muitas palavras, o erro está presente, mas quem controla a língua é sábio.",
            chapter = 10,
            verse = 19,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "As palavras dos justos dão sustento a muitos, mas os insensatos morrem por falta de juízo.",
            chapter = 10,
            verse = 21,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "O homem que não tem juízo ridiculariza o seu próximo, mas o que tem entendimento refreia a língua.",
            chapter = 11,
            verse = 12,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quem muito fala trai a confidência, mas quem merece confiança guarda o segredo.",
            chapter = 11,
            verse = 13,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Há palavras que ferem como espada, mas a língua dos sábios traz cura.",
            chapter = 12,
            verse = 18,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "O coração ansioso abate o ânimo, mas uma palavra bondosa o alegra.",
            chapter = 12,
            verse = 25,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quem guarda a sua boca guarda a sua vida, mas quem fala demais acaba se arruinando.",
            chapter = 13,
            verse = 3,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quem é paciente dá prova de grande entendimento, mas quem se precipita revela insensatez.",
            chapter = 14,
            verse = 29,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "A resposta branda desvia o furor, mas a palavra áspera desperta a ira.",
            chapter = 15,
            verse = 1,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "A língua dos sábios torna atraente o conhecimento, mas a boca dos tolos derrama insensatez.",
            chapter = 15,
            verse = 2,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "A língua que traz paz é árvore de vida, mas a língua perversa quebra o espírito.",
            chapter = 15,
            verse = 4,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "É grande alegria dar a resposta certa; como é boa a palavra dita na hora certa!",
            chapter = 15,
            verse = 23,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "O coração do justo pesa bem as respostas, mas a boca dos ímpios jorra maldade.",
            chapter = 15,
            verse = 28,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "O coração do sábio ensina a sua boca, e os seus lábios promovem a instrução.",
            chapter = 16,
            verse = 23,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "As palavras agradáveis são como um favo de mel: são doces para a alma e trazem cura para os ossos.",
            chapter = 16,
            verse = 24,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quem é sábio modera as suas palavras, e quem tem entendimento mantém a calma.",
            chapter = 17,
            verse = 27,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Até o insensato parece sábio quando fica em silêncio, e prudente quando mantém os lábios fechados.",
            chapter = 17,
            verse = 28,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Responder antes de ouvir é estultícia e vergonha.",
            chapter = 18,
            verse = 13,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Do fruto da boca o homem enche o estômago; o produto dos lábios o satisfaz.",
            chapter = 18,
            verse = 20,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "A língua tem poder sobre a vida e sobre a morte; os que gostam de usá-la comerão do seu fruto.",
            chapter = 18,
            verse = 21,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Ouro há e muitos rubis, mas os lábios que transmitem conhecimento são joias raras.",
            chapter = 20,
            verse = 15,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Quem guarda a boca e a língua guarda a sua vida de muitas aflições.",
            chapter = 21,
            verse = 23,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Como maçãs de ouro em bandeja de prata é a palavra dita no tempo certo.",
            chapter = 25,
            verse = 11,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Com muita paciência pode-se convencer uma autoridade, e a língua branda quebra até ossos.",
            chapter = 25,
            verse = 15,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Como uma cidade com seus muros derrubados, assim é quem não sabe dominar-se.",
            chapter = 25,
            verse = 28,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),
        Proverb(
            text = "Você já viu alguém que se precipita no falar? Há mais esperança para o insensato do que para ele.",
            chapter = 29,
            verse = 20,
            theme = ProverbTheme.PALAVRAS_E_PRUDENCIA
        ),

        // Família e Amizade (28)
        Proverb(
            text = "Ouça, meu filho, a instrução de seu pai e não despreze o ensino de sua mãe.",
            chapter = 1,
            verse = 8,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Que o amor e a fidelidade nunca o abandonem; prenda-os ao redor do seu pescoço, escreva-os na tábua do seu coração.",
            chapter = 3,
            verse = 3,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Seja bendita a sua fonte! Alegre-se com a esposa da sua juventude.",
            chapter = 5,
            verse = 18,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Meu filho, obedeça aos mandamentos de seu pai e não abandone o ensino de sua mãe.",
            chapter = 6,
            verse = 20,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "O filho sábio traz alegria ao pai, mas o filho insensato é a tristeza da mãe.",
            chapter = 10,
            verse = 1,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "O ódio provoca dissensão, mas o amor cobre todos os pecados.",
            chapter = 10,
            verse = 12,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Quem é bondoso faz bem a si mesmo, mas o cruel prejudica a própria carne.",
            chapter = 11,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "A mulher exemplar é a coroa do seu marido, mas a de comportamento vergonhoso é como podridão em seus ossos.",
            chapter = 12,
            verse = 4,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Quem anda com os sábios se torna sábio, mas o companheiro dos insensatos sofre prejuízo.",
            chapter = 13,
            verse = 20,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "A mulher sábia edifica a sua casa, mas com as próprias mãos a insensata derruba a sua.",
            chapter = 14,
            verse = 1,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "É melhor um prato de hortaliças onde há amor do que carne gorda onde há ódio.",
            chapter = 15,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "O perverso provoca dissensão, e o que espalha boatos afasta bons amigos.",
            chapter = 16,
            verse = 28,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Melhor é um pedaço de pão seco com paz e tranquilidade do que uma casa onde há banquetes e brigas.",
            chapter = 17,
            verse = 1,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Os netos são a coroa dos idosos, e os pais são o orgulho dos seus filhos.",
            chapter = 17,
            verse = 6,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Quem perdoa uma ofensa promove o amor, mas quem insiste em lembrá-la afasta o melhor amigo.",
            chapter = 17,
            verse = 9,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "O amigo ama em todos os momentos; é um irmão na adversidade.",
            chapter = 17,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Quem tem muitos amigos pode chegar à ruína, mas existe amigo mais apegado que um irmão.",
            chapter = 18,
            verse = 24,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Casas e riquezas herdam-se dos pais, mas a esposa prudente vem do Senhor.",
            chapter = 19,
            verse = 14,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Ensine a criança no caminho em que deve andar, e mesmo quando envelhecer não se desviará dele.",
            chapter = 22,
            verse = 6,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Não se associe com quem vive de mau humor, nem ande em companhia de quem facilmente se ira.",
            chapter = 22,
            verse = 24,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Ouça o seu pai, que o gerou; não despreze sua mãe quando ela envelhecer.",
            chapter = 23,
            verse = 22,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Leais são as feridas feitas pelo amigo, mas os beijos do inimigo são enganosos.",
            chapter = 27,
            verse = 6,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "O perfume e o incenso alegram o coração; da mesma forma, a doçura do amigo traz bom conselho.",
            chapter = 27,
            verse = 9,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Não abandone o seu amigo nem o amigo de seu pai; melhor é o vizinho próximo do que o irmão distante.",
            chapter = 27,
            verse = 10,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Assim como o ferro afia o ferro, o ser humano afia o seu semelhante.",
            chapter = 27,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Discipline seu filho, e este lhe dará paz; trará grande prazer à sua alma.",
            chapter = 29,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Uma mulher exemplar; feliz quem a achar! É muito mais valiosa que os rubis.",
            chapter = 31,
            verse = 10,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Fala com sabedoria e ensina com amor.",
            chapter = 31,
            verse = 26,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),

        // Integridade (28)
        Proverb(
            text = "Quanto lhe for possível, não deixe de fazer o bem a quem dele precisa.",
            chapter = 3,
            verse = 27,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Acima de tudo, guarde o seu coração, pois dele depende toda a sua vida.",
            chapter = 4,
            verse = 23,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Olhe sempre para a frente, mantenha o olhar fixo no que está diante de você.",
            chapter = 4,
            verse = 25,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Obedeça aos meus mandamentos e você terá vida; guarde os meus ensinos como a pupila dos seus olhos.",
            chapter = 7,
            verse = 2,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Os tesouros ilícitos de nada aproveitam, mas a retidão livra da morte.",
            chapter = 10,
            verse = 2,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem anda com integridade anda seguro, mas quem segue caminhos tortuosos será descoberto.",
            chapter = 10,
            verse = 9,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "O Senhor detesta balanças desonestas, mas o peso justo lhe agrada.",
            chapter = 11,
            verse = 1,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "A integridade dos justos os guia, mas a falsidade dos infiéis os destrói.",
            chapter = 11,
            verse = 3,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "O Senhor detesta os lábios mentirosos, mas se agrada daqueles que falam a verdade.",
            chapter = 12,
            verse = 22,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "A retidão protege o homem íntegro, mas a impiedade derruba o pecador.",
            chapter = 13,
            verse = 6,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Aquele que oprime o pobre despreza o Criador, mas quem trata com bondade o necessitado honra a Deus.",
            chapter = 14,
            verse = 31,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Os olhos do Senhor estão em todo lugar, observando tanto os maus como os bons.",
            chapter = 15,
            verse = 3,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "É melhor ter pouco com retidão do que muito com injustiça.",
            chapter = 16,
            verse = 8,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "O orgulho precede a destruição, e o espírito arrogante, a queda.",
            chapter = 16,
            verse = 18,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Melhor é o pobre que vive com integridade do que o insensato de lábios perversos.",
            chapter = 19,
            verse = 1,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem trata bem os pobres empresta ao Senhor, e ele o recompensará.",
            chapter = 19,
            verse = 17,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "O justo leva uma vida íntegra; felizes são os filhos que lhe seguem os passos.",
            chapter = 20,
            verse = 7,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Pesos adulterados e medidas falsas são coisas que o Senhor detesta.",
            chapter = 20,
            verse = 10,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Praticar a justiça e o direito é mais agradável ao Senhor do que oferecer sacrifícios.",
            chapter = 21,
            verse = 3,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem segue a justiça e a lealdade encontra vida, justiça e honra.",
            chapter = 21,
            verse = 21,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "A boa reputação vale mais do que grandes riquezas; ser estimado é melhor do que prata e ouro.",
            chapter = 22,
            verse = 1,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Não se alegre quando o seu inimigo cair, nem exulte o seu coração quando ele tropeçar.",
            chapter = 24,
            verse = 17,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Se o seu inimigo tiver fome, dê-lhe de comer; se tiver sede, dê-lhe de beber.",
            chapter = 25,
            verse = 21,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem cava uma cova cairá nela; se alguém faz rolar uma pedra, esta rolará de volta sobre ele.",
            chapter = 26,
            verse = 27,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Melhor é o pobre que vive com integridade do que o rico que vive perversamente.",
            chapter = 28,
            verse = 6,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem esconde os seus pecados não prospera, mas quem os confessa e os abandona encontra misericórdia.",
            chapter = 28,
            verse = 13,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Os justos se preocupam com a justiça para os pobres, mas os ímpios não têm essa preocupação.",
            chapter = 29,
            verse = 7,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Afasta de mim a falsidade e a mentira; não me dês pobreza nem riqueza; dá-me apenas o alimento necessário.",
            chapter = 30,
            verse = 8,
            theme = ProverbTheme.INTEGRIDADE
        ),

        // Fé e Confiança (28)
        Proverb(
            text = "Mas quem me ouvir viverá em segurança e estará tranquilo, sem temer nenhum mal.",
            chapter = 1,
            verse = 33,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Ele reserva a verdadeira sabedoria para os retos; como escudo protege quem anda com integridade.",
            chapter = 2,
            verse = 7,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Confie no Senhor de todo o seu coração e não se apoie no seu próprio entendimento.",
            chapter = 3,
            verse = 5,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Reconheça o Senhor em todos os seus caminhos, e ele endireitará as suas veredas.",
            chapter = 3,
            verse = 6,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Honre o Senhor com todos os seus recursos e com os primeiros frutos de todas as suas plantações.",
            chapter = 3,
            verse = 9,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Meu filho, não despreze a disciplina do Senhor nem se magoe com a sua repreensão.",
            chapter = 3,
            verse = 11,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Quando se deitar, não terá medo, e o seu sono será tranquilo.",
            chapter = 3,
            verse = 24,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Pois o Senhor será a sua segurança e impedirá que o seu pé caia em armadilha.",
            chapter = 3,
            verse = 26,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "A vereda dos justos é como a luz da alvorada, que brilha cada vez mais até a plena claridade do dia.",
            chapter = 4,
            verse = 18,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Pois quem me encontra encontra a vida e recebe o favor do Senhor.",
            chapter = 8,
            verse = 35,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "A bênção do Senhor traz riqueza e não inclui dor alguma.",
            chapter = 10,
            verse = 22,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O temor do Senhor prolonga a vida, mas a vida do ímpio é abreviada.",
            chapter = 10,
            verse = 27,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O homem bom obtém o favor do Senhor, mas o homem que planeja maldades o Senhor condena.",
            chapter = 12,
            verse = 2,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "No temor do Senhor há segura fortaleza; ele é refúgio para os seus filhos.",
            chapter = 14,
            verse = 26,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O Senhor detesta o sacrifício dos ímpios, mas a oração do justo o agrada.",
            chapter = 15,
            verse = 8,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O Senhor está longe dos ímpios, mas ouve a oração dos justos.",
            chapter = 15,
            verse = 29,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Quando os caminhos de um homem são agradáveis ao Senhor, ele faz que até os seus inimigos vivam em paz com ele.",
            chapter = 16,
            verse = 7,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Em seu coração o ser humano planeja o seu caminho, mas o Senhor determina os seus passos.",
            chapter = 16,
            verse = 9,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Quem examina cada questão com cuidado prospera, e feliz é aquele que confia no Senhor.",
            chapter = 16,
            verse = 20,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O coração alegre é bom remédio, mas o espírito abatido seca os ossos.",
            chapter = 17,
            verse = 22,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O nome do Senhor é uma torre forte; para ela corre o justo e está seguro.",
            chapter = 18,
            verse = 10,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Muitos são os planos no coração humano, mas o propósito do Senhor prevalece.",
            chapter = 19,
            verse = 21,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Os passos do homem são dirigidos pelo Senhor. Como poderia alguém discernir o seu próprio caminho?",
            chapter = 20,
            verse = 24,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Prepara-se o cavalo para o dia da batalha, mas a vitória pertence ao Senhor.",
            chapter = 21,
            verse = 31,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "A recompensa da humildade e do temor do Senhor são a riqueza, a honra e a vida.",
            chapter = 22,
            verse = 4,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "O medo das pessoas é uma armadilha, mas quem confia no Senhor está seguro.",
            chapter = 29,
            verse = 25,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Cada palavra de Deus é comprovadamente pura; ele é escudo para quem nele se refugia.",
            chapter = 30,
            verse = 5,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "A beleza é enganosa, e a formosura é passageira; mas a mulher que teme ao Senhor será elogiada.",
            chapter = 31,
            verse = 30,
            theme = ProverbTheme.FE_E_CONFIANCA
        )
    )

    fun proverbsFor(theme: ProverbTheme): List<Proverb> {
        return if (theme == ProverbTheme.TODOS) {
            allProverbs
        } else {
            allProverbs.filter { it.theme == theme }
        }
    }
}
