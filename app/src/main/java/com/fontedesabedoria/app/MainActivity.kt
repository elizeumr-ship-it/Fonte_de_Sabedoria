package com.fontedesabedoria.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fontedesabedoria.app.ui.ProverbScreen
import com.fontedesabedoria.app.ui.ProverbViewModel
import com.fontedesabedoria.app.ui.theme.FonteDeSabedoriaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FonteDeSabedoriaTheme {
                val viewModel: ProverbViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                ProverbScreen(
                    uiState = uiState,
                    onSelectTheme = viewModel::selectTheme,
                    onNextProverb = viewModel::showNextProverb
                )
            }
        }
    }
}
