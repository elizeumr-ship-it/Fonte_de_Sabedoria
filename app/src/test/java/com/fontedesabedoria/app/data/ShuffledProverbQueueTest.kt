package com.fontedesabedoria.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ShuffledProverbQueueTest {

    @Test
    fun repositoryContainsAtLeastOneHundredFiftyUniqueProverbs() {
        val all = ProverbsRepository.allProverbs
        assertTrue("Esperado pelo menos 150 provérbios, encontrado ${all.size}", all.size >= 150)

        val uniqueReferences = all.map { it.chapter to it.verse }.toSet()
        assertEquals("Não deve haver versículos duplicados por capítulo e versículo", all.size, uniqueReferences.size)

        val uniqueTexts = all.map { it.text.trim() }.toSet()
        assertEquals("Não deve haver textos duplicados", all.size, uniqueTexts.size)

        assertTrue(all.all { it.text.isNotBlank() && it.chapter in 1..31 && it.verse > 0 })
        assertTrue(all.none { it.theme == ProverbTheme.TODOS })
    }

    @Test
    fun repositoryCoversAllThirtyOneChapters() {
        val coveredChapters = ProverbsRepository.allProverbs.map { it.chapter }.toSet()
        val missingChapters = (1..31).filter { it !in coveredChapters }
        assertTrue("Todos os 31 capítulos devem estar cobertos; faltam: $missingChapters", missingChapters.isEmpty())
    }

    @Test
    fun everySpecificThemeIsBalanced() {
        val counts = ProverbTheme.entries
            .filter { it != ProverbTheme.TODOS }
            .map { theme ->
                val count = ProverbsRepository.proverbsFor(theme).size
                assertTrue("O tema ${theme.displayName} deve possuir pelo menos 20 provérbios (atual: $count)", count >= 20)
                count
            }

        val spread = counts.max() - counts.min()
        assertTrue("Os temas devem estar distribuídos de forma equilibrada (diferença atual: $spread)", spread <= 2)
    }

    @Test
    fun allThemeQueueShowsEveryVerseWithoutRepeatingInCycle() {
        val queue = ShuffledProverbQueue(random = Random(42))
        val total = ProverbsRepository.allProverbs.size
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
        val queue = ShuffledProverbQueue(random = Random(7))
        val theme = ProverbTheme.SABEDORIA
        val total = ProverbsRepository.proverbsFor(theme).size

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
        val queue = ShuffledProverbQueue(random = Random(99))
        val firstAll = queue.next(ProverbTheme.TODOS)
        val firstWork = queue.next(ProverbTheme.TRABALHO_E_DILIGENCIA)

        assertEquals(ProverbTheme.TRABALHO_E_DILIGENCIA, firstWork.proverb.theme)
        assertEquals(firstAll, queue.currentOrNext(ProverbTheme.TODOS))
        assertEquals(firstWork, queue.currentOrNext(ProverbTheme.TRABALHO_E_DILIGENCIA))
    }

    @Test
    fun initialOrderIsNotStrictlySequentialByChapter() {
        val queue = ShuffledProverbQueue(random = Random(123))
        val total = ProverbsRepository.allProverbs.size
        val order = List(total) { queue.next(ProverbTheme.TODOS).proverb }

        val strictlySequential = order.zipWithNext().all { (a, b) ->
            a.chapter < b.chapter || (a.chapter == b.chapter && a.verse <= b.verse)
        }
        assertFalse("A fila embaralhada não deve seguir ordem sequencial de capítulo", strictlySequential)
    }

    @Test
    fun proverbFormattingMatchesExpectedPattern() {
        val proverb = ProverbsRepository.allProverbs.first { it.chapter == 13 && it.verse == 14 }
        assertEquals("Provérbios 13:14", proverb.reference)
        assertEquals("\"${proverb.text}\"\n— Provérbios 13:14", proverb.formattedForSharing)
    }
}
