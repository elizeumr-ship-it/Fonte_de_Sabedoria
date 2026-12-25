package com.fontedesabedoria.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.fontedesabedoria.app.data.Proverb
import com.fontedesabedoria.app.data.ProverbTheme
import com.fontedesabedoria.app.data.ProverbsRepository
import com.fontedesabedoria.app.data.ShuffledProverbQueue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado imutável da tela principal de provérbios.
 */
data class ProverbUiState(
    val selectedTheme: ProverbTheme = ProverbTheme.TODOS,
    val currentProverb: Proverb,
    val seenCount: Int,
    val totalCount: Int,
    val availableThemes: List<ProverbTheme> = ProverbTheme.entries
)

class ProverbViewModel(application: Application) : AndroidViewModel(application) {

    private val queue = ShuffledProverbQueue(
        allProverbs = ProverbsRepository.load(application)
    )

    private val _uiState = MutableStateFlow(createState(ProverbTheme.TODOS, advance = true))
    val uiState: StateFlow<ProverbUiState> = _uiState.asStateFlow()

    fun selectTheme(theme: ProverbTheme) {
        if (theme == _uiState.value.selectedTheme) return
        _uiState.value = createState(theme = theme, advance = false)
    }

    fun showNextProverb() {
        val currentTheme = _uiState.value.selectedTheme
        _uiState.value = createState(theme = currentTheme, advance = true)
    }

    private fun createState(theme: ProverbTheme, advance: Boolean): ProverbUiState {
        val selection = if (advance) {
            queue.next(theme)
        } else {
            queue.currentOrNext(theme)
        }
        return ProverbUiState(
            selectedTheme = theme,
            currentProverb = selection.proverb,
            seenCount = selection.seenCount,
            totalCount = selection.totalCount
        )
    }
}
