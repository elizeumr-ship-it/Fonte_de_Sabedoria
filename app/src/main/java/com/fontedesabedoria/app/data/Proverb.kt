package com.fontedesabedoria.app.data

/**
 * Categorias temáticas disponíveis para filtrar os provérbios.
 */
enum class ProverbTheme(val displayName: String) {
    TODOS("Todos"),
    SABEDORIA("Sabedoria"),
    TRABALHO_E_DILIGENCIA("Trabalho e Diligência"),
    PALAVRAS_E_PRUDENCIA("Palavras e Prudência"),
    FAMILIA_E_AMIZADE("Família e Amizade"),
    INTEGRIDADE("Integridade"),
    FE_E_CONFIANCA("Fé e Confiança")
}

/**
 * Representa um versículo individual do livro de Provérbios.
 */
data class Proverb(
    val text: String,
    val chapter: Int,
    val verse: Int,
    val theme: ProverbTheme
) {
    val reference: String
        get() = "Provérbios $chapter:$verse"

    val formattedForSharing: String
        get() = "\"$text\"\n— $reference"
}
