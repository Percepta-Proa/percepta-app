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
    val objetivos: List<Objetivo> = emptyList(),
    val contextos: List<Contexto> = emptyList(),
    val objetivoSelecionadoId: String? = null,
    val contextoSelecionadoId: String? = null,
    val carregando: Boolean = false,
    val erro: String? = null
) {
    val podeContinuar: Boolean
        get() = objetivoSelecionadoId != null &&
                contextoSelecionadoId != null
}

class PreparacaoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PreparacaoUiState())
    val uiState: StateFlow<PreparacaoUiState> = _uiState.asStateFlow()

    fun carregarOpcoes() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(carregando = true, erro = null)
            }

            try {
                val objetivos = ApiClient.api.listarObjetivos()
                val contextos = ApiClient.api.listarContextos()

                _uiState.update {
                    it.copy(
                        objetivos = objetivos,
                        contextos = contextos,
                        carregando = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        carregando = false,
                        erro = "Não foi possível carregar as opções. Tente novamente."
                    )
                }
            }
        }
    }

    fun selecionarObjetivo(id: String) {
        _uiState.update {
            it.copy(objetivoSelecionadoId = id)
        }
    }

    fun selecionarContexto(id: String) {
        _uiState.update {
            it.copy(contextoSelecionadoId = id)
        }
    }
}