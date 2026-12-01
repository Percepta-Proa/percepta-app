package com.example.front_proa_percepta.ui.screens.feedback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryAnalise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ResultadoUiState {
    data object Carregando : ResultadoUiState
    data class Erro(val mensagem: String) : ResultadoUiState
    data class Sucesso(val resultado: ResultadoAnalise) : ResultadoUiState
}

class ResultadoViewModel(
    private val repositoryAnalise: RepositoryAnalise = RepositoryAnalise()
) : ViewModel() {

    private val _state = MutableStateFlow<ResultadoUiState>(ResultadoUiState.Carregando)
    val state: StateFlow<ResultadoUiState> = _state.asStateFlow()

    fun carregarAnalise(analiseIdURL: String?, analiseAtiva: ResultadoAnalise?) {
        if (!analiseIdURL.isNullOrEmpty() && analiseIdURL != analiseAtiva?.id) {
            _state.value = ResultadoUiState.Carregando
            viewModelScope.launch {
                when (val r = repositoryAnalise.obterAnalisePorId(analiseIdURL)) {
                    is ResultadoRede.Sucesso -> {
                        _state.value = ResultadoUiState.Sucesso(r.dado)
                    }
                    is ResultadoRede.Falha -> {
                        if (analiseAtiva != null) {
                            _state.value = ResultadoUiState.Sucesso(analiseAtiva)
                        } else {
                            _state.value = ResultadoUiState.Erro(r.erro.mensagem)
                        }
                    }
                }
            }
        } else if (analiseAtiva != null) {
            _state.value = ResultadoUiState.Sucesso(analiseAtiva)
        } else {
            _state.value = ResultadoUiState.Erro("Nenhuma análise encontrada.")
        }
    }
}
