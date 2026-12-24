package com.fontedesabedoria.app.data

/**
 * Base interna 100% offline com 72 versículos do livro de Provérbios em português.
 */
object ProverbsRepository {

    val allProverbs: List<Proverb> = listOf(
        // Sabedoria (12)
        Proverb(
            text = "O temor do Senhor é o princípio do conhecimento; os insensatos desprezam a sabedoria e a disciplina.",
            chapter = 1,
            verse = 7,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Porque o Senhor é quem dá sabedoria; da sua boca procedem o conhecimento e o entendimento.",
            chapter = 2,
            verse = 6,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Feliz é quem encontra a sabedoria, quem adquire entendimento.",
            chapter = 3,
            verse = 13,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O princípio da sabedoria é este: adquira sabedoria; com tudo o que você possui, adquira entendimento.",
            chapter = 4,
            verse = 7,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "Pois a sabedoria é mais preciosa do que rubis; nada do que você possa desejar se compara a ela.",
            chapter = 8,
            verse = 11,
            theme = ProverbTheme.SABEDORIA
        ),
        Proverb(
            text = "O temor do Senhor é o princípio da sabedoria, e o conhecimento do Santo é entendimento.",
            chapter = 9,
            verse = 10,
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

        // Trabalho e Diligência (12)
        Proverb(
            text = "Vá observar a formiga, preguiçoso! Considere os caminhos dela e seja sábio.",
            chapter = 6,
            verse = 6,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "As mãos preguiçosas empobrecem, mas as mãos diligentes enriquecem.",
            chapter = 10,
            verse = 4,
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
            text = "O preguiçoso deseja e nada consegue, mas o desejo dos diligentes será plenamente satisfeito.",
            chapter = 13,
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
            text = "Consagre ao Senhor tudo o que você faz, e os seus planos serão bem-sucedidos.",
            chapter = 16,
            verse = 3,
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
            text = "Você conhece alguém habilidoso no seu trabalho? Ele servirá diante de reis; não servirá diante de pessoas comuns.",
            chapter = 22,
            verse = 29,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Primeiro termine o seu trabalho fora e deixe pronta a sua lavoura; depois construa a sua casa.",
            chapter = 24,
            verse = 27,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),
        Proverb(
            text = "Procure conhecer bem a condição das suas ovelhas e cuide com atenção dos seus rebanhos.",
            chapter = 27,
            verse = 23,
            theme = ProverbTheme.TRABALHO_E_DILIGENCIA
        ),

        // Palavras e Prudência (12)
        Proverb(
            text = "Quando há muitas palavras, o erro está presente, mas quem controla a língua é sábio.",
            chapter = 10,
            verse = 19,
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
            text = "A resposta branda desvia o furor, mas a palavra áspera desperta a ira.",
            chapter = 15,
            verse = 1,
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
            text = "A língua tem poder sobre a vida e sobre a morte; os que gostam de usá-la comerão do seu fruto.",
            chapter = 18,
            verse = 21,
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

        // Família e Amizade (12)
        Proverb(
            text = "O filho sábio traz alegria ao pai, mas o filho insensato é a tristeza da mãe.",
            chapter = 10,
            verse = 1,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Quem anda com os sábios se torna sábio, mas o companheiro dos insensatos sofre prejuízo.",
            chapter = 13,
            verse = 20,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "É melhor um prato de hortaliças onde há amor do que carne gorda onde há ódio.",
            chapter = 15,
            verse = 17,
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
            text = "Ensine a criança no caminho em que deve andar, e mesmo quando envelhecer não se desviará dele.",
            chapter = 22,
            verse = 6,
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
            text = "Assim como o ferro afia o ferro, o ser humano afia o seu semelhante.",
            chapter = 27,
            verse = 17,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),
        Proverb(
            text = "Fala com sabedoria e ensina com amor.",
            chapter = 31,
            verse = 26,
            theme = ProverbTheme.FAMILIA_E_AMIZADE
        ),

        // Integridade (12)
        Proverb(
            text = "Acima de tudo, guarde o seu coração, pois dele depende toda a sua vida.",
            chapter = 4,
            verse = 23,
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
            text = "Os olhos do Senhor estão em todo lugar, observando tanto os maus como os bons.",
            chapter = 15,
            verse = 3,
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
            text = "O justo leva uma vida íntegra; felizes são os filhos que lhe seguem os passos.",
            chapter = 20,
            verse = 7,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Praticar a justiça e o direito é mais agradável ao Senhor do que oferecer sacrifícios.",
            chapter = 21,
            verse = 3,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "A boa reputação vale mais do que grandes riquezas; ser estimado é melhor do que prata e ouro.",
            chapter = 22,
            verse = 1,
            theme = ProverbTheme.INTEGRIDADE
        ),
        Proverb(
            text = "Quem esconde os seus pecados não prospera, mas quem os confessa e os abandona encontra misericórdia.",
            chapter = 28,
            verse = 13,
            theme = ProverbTheme.INTEGRIDADE
        ),

        // Fé e Confiança (12)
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
            text = "A vereda dos justos é como a luz da alvorada, que brilha cada vez mais até a plena claridade do dia.",
            chapter = 4,
            verse = 18,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "No temor do Senhor há segura fortaleza; ele é refúgio para os seus filhos.",
            chapter = 14,
            verse = 26,
            theme = ProverbTheme.FE_E_CONFIANCA
        ),
        Proverb(
            text = "Em seu coração o ser humano planeja o seu caminho, mas o Senhor determina os seus passos.",
            chapter = 16,
            verse = 9,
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
            text = "Prepara-se o cavalo para o dia da batalha, mas a vitória pertence ao Senhor.",
            chapter = 21,
            verse = 31,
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
