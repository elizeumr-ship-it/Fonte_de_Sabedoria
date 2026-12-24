package com.fontedesabedoria.app.data

import kotlin.random.Random

/**
 * Snapshot da exibição atual de um provérbio junto ao progresso do ciclo do tema.
 */
data class ProverbSelection(
    val proverb: Proverb,
    val seenCount: Int,
    val totalCount: Int
)

/**
 * Gerencia uma fila embaralhada independente por tema, garantindo que nenhum provérbio
 * seja repetido até que todos os versículos daquele tema tenham sido exibidos.
 */
class ShuffledProverbQueue(
    private val allProverbs: List<Proverb> = ProverbsRepository.allProverbs,
    private val random: Random = Random.Default
) {
    private class ThemeQueueState(
        val pool: List<Proverb>,
        val queue: ArrayDeque<Proverb> = ArrayDeque(),
        var lastShown: Proverb? = null,
        var seenInCycle: Int = 0
    )

    private val states: MutableMap<ProverbTheme, ThemeQueueState> = mutableMapOf()

    /**
     * Retorna o provérbio atualmente selecionado para o tema, sorteando o primeiro
     * caso o tema ainda não tenha sido acessado.
     */
    fun currentOrNext(theme: ProverbTheme): ProverbSelection {
        val state = getOrCreateState(theme)
        val current = state.lastShown ?: return next(theme)
        return ProverbSelection(
            proverb = current,
            seenCount = state.seenInCycle,
            totalCount = state.pool.size
        )
    }

    /**
     * Avança para o próximo provérbio aleatório do tema, reembaralhando ao concluir o ciclo
     * sem repetir imediatamente o último versículo exibido.
     */
    fun next(theme: ProverbTheme): ProverbSelection {
        val state = getOrCreateState(theme)
        require(state.pool.isNotEmpty()) {
            "Nenhum provérbio disponível para o tema: ${theme.displayName}"
        }

        if (state.queue.isEmpty()) {
            refillQueue(state)
            state.seenInCycle = 0
        }

        val proverb = state.queue.removeFirst()
        state.lastShown = proverb
        state.seenInCycle += 1

        return ProverbSelection(
            proverb = proverb,
            seenCount = state.seenInCycle,
            totalCount = state.pool.size
        )
    }

    private fun getOrCreateState(theme: ProverbTheme): ThemeQueueState {
        return states.getOrPut(theme) {
            val pool = if (theme == ProverbTheme.TODOS) {
                allProverbs
            } else {
                allProverbs.filter { it.theme == theme }
            }
            ThemeQueueState(pool = pool)
        }
    }

    private fun refillQueue(state: ThemeQueueState) {
        val shuffled = state.pool.shuffled(random).toMutableList()

        // Evita ordem estritamente crescente por capítulo/versículo quando houver 3 ou mais itens
        if (shuffled.size >= 3 && isStrictlySequential(shuffled)) {
            shuffled.swap(0, shuffled.lastIndex)
        }

        // Garante que o início do novo ciclo não repita o último versículo visto
        val previousLast = state.lastShown
        if (previousLast != null && shuffled.size > 1 && shuffled.first() == previousLast) {
            val swapIndex = 1 + random.nextInt(shuffled.size - 1)
            shuffled.swap(0, swapIndex)
        }

        state.queue.addAll(shuffled)
    }

    private fun isStrictlySequential(list: List<Proverb>): Boolean {
        return list.zipWithNext().all { (a, b) ->
            a.chapter < b.chapter || (a.chapter == b.chapter && a.verse <= b.verse)
        }
    }

    private fun <T> MutableList<T>.swap(firstIndex: Int, secondIndex: Int) {
        val temp = this[firstIndex]
        this[firstIndex] = this[secondIndex]
        this[secondIndex] = temp
    }
}
