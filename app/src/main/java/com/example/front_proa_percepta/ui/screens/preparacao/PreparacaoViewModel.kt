package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.remote.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class PreparacaoUiState(
    val imagensSelecionadas: List<String> = emptyList(),
    val contextoSelecionado: String? = null
) {
    val podeContinuar: Boolean
        get() = imagensSelecionadas.isNotEmpty() &&
                contextoSelecionado != null
}

class PreparacaoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PreparacaoUiState())
    val uiState = _uiState.asStateFlow()

    fun alternarImagem(imagem: String) {
        _uiState.update { estado ->
            when {
                imagem in estado.imagensSelecionadas ->
                    estado.copy(
                        imagensSelecionadas =
                            estado.imagensSelecionadas - imagem
                    )

                estado.imagensSelecionadas.size < 2 ->
                    estado.copy(
                        imagensSelecionadas =
                            estado.imagensSelecionadas + imagem
                    )

                else -> estado
            }
        }
    }

    fun selecionarContexto(contexto: String) {
        _uiState.update {
            it.copy(contextoSelecionado = contexto)
        }
    }
}
