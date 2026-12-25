package com.fontedesabedoria.app.share

import com.fontedesabedoria.app.data.Proverb
import com.fontedesabedoria.app.data.ProverbTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProverbImageSpecTest {

    @Test
    fun imageDimensionsUseHighQualityPortraitRatio() {
        assertEquals(1080, ProverbImageSpec.WIDTH)
        assertEquals(1350, ProverbImageSpec.HEIGHT)
        assertTrue(ProverbImageSpec.MAX_TEXT_WIDTH > 0)
        assertTrue(ProverbImageSpec.MAX_TEXT_HEIGHT > 0)
        assertEquals("Fonte de Sabedoria", ProverbImageSpec.APP_SIGNATURE)
        assertEquals("shared_proverbs", ProverbImageSpec.CACHE_SUBDIR)
    }

    @Test
    fun chooseFontSizeReturnsMaxSizeWhenTextFitsComfortably() {
        val selected = ProverbImageSpec.chooseFontSize(
            maxWidth = 820,
            maxHeight = 590,
            maxSize = 62f,
            minSize = 30f,
            step = 2f
        ) { fontSize, _ -> (fontSize * 3).toInt() }

        assertEquals(62f, selected, 0.001f)
    }

    @Test
    fun chooseFontSizeShrinksUntilTextFitsMaxHeight() {
        val selected = ProverbImageSpec.chooseFontSize(
            maxWidth = 820,
            maxHeight = 590,
            maxSize = 62f,
            minSize = 30f,
            step = 2f
        ) { fontSize, _ -> (fontSize * 12).toInt() }

        // 48 * 12 = 576 <= 590, while 50 * 12 = 600 > 590
        assertEquals(48f, selected, 0.001f)
    }

    @Test
    fun chooseFontSizeRespectsMinimumSizeForVeryLongText() {
        val selected = ProverbImageSpec.chooseFontSize(
            maxWidth = 820,
            maxHeight = 200,
            maxSize = 62f,
            minSize = 30f,
            step = 2f
        ) { fontSize, _ -> (fontSize * 20).toInt() }

        assertEquals(30f, selected, 0.001f)
    }

    @Test
    fun buildCacheFileNameIncludesReferenceAndTimestamp() {
        val proverb = Proverb(
            text = "Confia no SENHOR com todo o teu coração, e não te apoies no teu próprio entendimento.",
            chapter = 3,
            verse = 5,
            theme = ProverbTheme.FE_E_CONFIANCA
        )
        val fileName = ProverbImageSpec.buildCacheFileName(proverb, timestampMs = 1700000000000L)

        assertEquals("proverbio_3_5_1700000000000.png", fileName)
        assertTrue(fileName.endsWith(".png"))
    }
}
