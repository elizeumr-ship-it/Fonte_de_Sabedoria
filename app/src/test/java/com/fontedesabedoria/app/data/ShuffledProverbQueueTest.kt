package com.fontedesabedoria.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

class ShuffledProverbQueueTest {

    private val expectedCountsAllChapters = mapOf(
        1 to 33,
        2 to 22,
        3 to 35,
        4 to 27,
        5 to 23,
        6 to 35,
        7 to 27,
        8 to 36,
        9 to 18,
        10 to 32,
        11 to 31,
        12 to 28,
        13 to 25,
        14 to 35,
        15 to 33,
        16 to 33,
        17 to 28,
        18 to 24,
        19 to 29,
        20 to 30,
        21 to 31,
        22 to 29,
        23 to 35,
        24 to 34,
        25 to 28,
        26 to 28,
        27 to 27,
        28 to 28,
        29 to 27,
        30 to 33,
        31 to 31
    )

    private fun loadAssetProverbs(): List<Proverb> {
        val candidates = listOf(
            File("src/main/assets/${ProverbsRepository.ASSET_FILE_NAME}"),
            File("app/src/main/assets/${ProverbsRepository.ASSET_FILE_NAME}")
        )
        val file = candidates.firstOrNull { it.exists() }
            ?: error("Arquivo ${ProverbsRepository.ASSET_FILE_NAME} não encontrado nos diretórios esperados")
        return ProverbsJsonParser.parse(file.readText(Charsets.UTF_8))
    }

    @Test
    fun jsonAssetContainsAllNineHundredFifteenUniqueVerses() {
        val all = loadAssetProverbs()
        assertEquals("O livro de Provérbios completo deve conter exatamente 915 versículos", 915, all.size)

        val uniqueReferences = all.map { it.chapter to it.verse }.toSet()
        assertEquals("Não deve haver versículos duplicados por capítulo e versículo", all.size, uniqueReferences.size)
        assertTrue(all.all { it.text.isNotBlank() && it.chapter in 1..31 && it.verse > 0 })
        assertTrue(all.none { it.theme == ProverbTheme.TODOS })
    }

    @Test
    fun allThirtyOneChaptersAreCompleteWithNoSkippedVerses() {
        val all = loadAssetProverbs()
        assertEquals((1..31).toSet(), all.map { it.chapter }.toSet())
        expectedCountsAllChapters.forEach { (chapter, expectedCount) ->
            val versesInChapter = all
                .filter { it.chapter == chapter }
                .map { it.verse }
                .sorted()
            assertEquals(
                "Capítulo $chapter incompleto ou com saltos",
                (1..expectedCount).toList(),
                versesInChapter
            )
        }
    }

    @Test
    fun everySpecificThemeHasProverbs() {
        val all = loadAssetProverbs()
        ProverbTheme.entries
            .filter { it != ProverbTheme.TODOS }
            .forEach { theme ->
                val count = all.count { it.theme == theme }
                assertTrue("O tema ${theme.displayName} deve possuir provérbios (atual: $count)", count > 0)
            }
    }

    @Test
    fun allThemeQueueShowsEveryVerseWithoutRepeatingInCycle() {
        val all = loadAssetProverbs()
        val queue = ShuffledProverbQueue(allProverbs = all, random = Random(42))
        val total = all.size
        val seen = mutableSetOf<Proverb>()

        repeat(total) { index ->
            val selection = queue.next(ProverbTheme.TODOS)
            assertEquals(index + 1, selection.seenCount)
            assertEquals(total, selection.totalCount)
            assertTrue("Provérbio repetido dentro do ciclo: ${selection.proverb.reference}", seen.add(selection.proverb))
        }

        assertEquals(total, seen.size)
    }

    @Test
    fun nextCycleDoesNotRepeatLastVerseImmediately() {
        val all = loadAssetProverbs()
        val queue = ShuffledProverbQueue(allProverbs = all, random = Random(7))
        val theme = ProverbTheme.SABEDORIA
        val total = all.count { it.theme == theme }

        var lastOfCycle: Proverb? = null
        repeat(5) {
            repeat(total) { index ->
                val current = queue.next(theme).proverb
                if (index == 0 && lastOfCycle != null) {
                    assertNotEquals(
                        "Primeiro versículo do novo ciclo não deve repetir o último do anterior",
                        lastOfCycle,
                        current
                    )
                }
                if (index == total - 1) {
                    lastOfCycle = current
                }
            }
        }
    }

    @Test
    fun queuesAreIndependentPerTheme() {
        val all = loadAssetProverbs()
        val queue = ShuffledProverbQueue(allProverbs = all, random = Random(99))
        val firstAll = queue.next(ProverbTheme.TODOS)
        val firstWork = queue.next(ProverbTheme.TRABALHO_E_DILIGENCIA)

        assertEquals(ProverbTheme.TRABALHO_E_DILIGENCIA, firstWork.proverb.theme)
        assertEquals(firstAll, queue.currentOrNext(ProverbTheme.TODOS))
        assertEquals(firstWork, queue.currentOrNext(ProverbTheme.TRABALHO_E_DILIGENCIA))
    }

    @Test
    fun initialOrderIsNotStrictlySequentialByChapter() {
        val all = loadAssetProverbs()
        val queue = ShuffledProverbQueue(allProverbs = all, random = Random(123))
        val order = List(all.size) { queue.next(ProverbTheme.TODOS).proverb }

        val strictlySequential = order.zipWithNext().all { (a, b) ->
            a.chapter < b.chapter || (a.chapter == b.chapter && a.verse <= b.verse)
        }
        assertFalse("A fila embaralhada não deve seguir ordem sequencial de capítulo", strictlySequential)
    }

    @Test
    fun proverbFormattingMatchesExpectedPattern() {
        val all = loadAssetProverbs()
        val proverb = all.first { it.chapter == 3 && it.verse == 5 }
        assertEquals("Provérbios 3:5", proverb.reference)
        assertEquals("\"${proverb.text}\"\n— Provérbios 3:5", proverb.formattedForSharing)
    }
}
