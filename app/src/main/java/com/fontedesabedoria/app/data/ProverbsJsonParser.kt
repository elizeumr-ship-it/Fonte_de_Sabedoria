package com.fontedesabedoria.app.data

import org.json.JSONArray

/**
 * Parser offline baseado no org.json nativo do Android para o arquivo assets/proverbios.json.
 *
 * Esquema esperado por objeto:
 * { "capitulo": Int, "versiculo": Int, "texto": String, "tema": String }
 */
object ProverbsJsonParser {

    fun parse(jsonString: String): List<Proverb> {
        val jsonArray = JSONArray(jsonString)
        val result = ArrayList<Proverb>(jsonArray.length())

        for (index in 0 until jsonArray.length()) {
            val item = jsonArray.getJSONObject(index)
            val chapter = item.getInt("capitulo")
            val verse = item.getInt("versiculo")
            val text = item.getString("texto").trim()
            val themeName = item.getString("tema")

            require(chapter in 1..31) {
                "Capítulo inválido na posição $index: $chapter"
            }
            require(verse > 0) {
                "Versículo inválido em $chapter:$verse"
            }
            require(text.isNotEmpty()) {
                "Texto vazio em Provérbios $chapter:$verse"
            }

            result.add(
                Proverb(
                    text = text,
                    chapter = chapter,
                    verse = verse,
                    theme = ProverbTheme.fromJsonValue(themeName)
                )
            )
        }

        return result
    }
}
