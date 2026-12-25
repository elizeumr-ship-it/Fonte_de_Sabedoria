package com.fontedesabedoria.app.data

import android.content.Context

/**
 * Repositório 100% offline que carrega os versículos de Provérbios a partir de
 * app/src/main/assets/proverbios.json com cache em memória.
 *
 * Texto bíblico: Bíblia Livre (BLIVRE), Copyright © 2018 Diego Santos, Mario Sérgio e Marco Teles,
 * http://sites.google.com/site/biblialivre/ - Licença Creative Commons Atribuição 4.0 Brasil
 * (http://creativecommons.org/licenses/by/4.0/br/). Fonte: eBible.org.
 */
object ProverbsRepository {

    const val ASSET_FILE_NAME = "proverbios.json"

    @Volatile
    private var cachedProverbs: List<Proverb>? = null

    fun load(context: Context): List<Proverb> {
        cachedProverbs?.let { return it }
        return synchronized(this) {
            cachedProverbs ?: context.applicationContext.assets
                .open(ASSET_FILE_NAME)
                .bufferedReader(Charsets.UTF_8)
                .use { reader -> ProverbsJsonParser.parse(reader.readText()) }
                .also { cachedProverbs = it }
        }
    }
}
