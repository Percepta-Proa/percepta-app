package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryContexto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface ContextoUiState {
    data object Carregando : ContextoUiState
    data object Vazio : ContextoUiState
    data class Erro(val mensagem: String) : ContextoUiState
    data class Sucesso(val contextos: List<Contexto>) : ContextoUiState
}

data class PreparacaoUiState(
    val imagensSelecionadas: List<String> = emptyList(),
    val contextoSelecionado: String? = null
) {
        val podeContinuar: Boolean
        get() = imagensSelecionadas.isNotEmpty() &&
                contextoSelecionado != null
}

class PreparacaoViewModel(
    private val repository: RepositoryContexto = RepositoryContexto()
) : ViewModel() {

    private val _contextoState = MutableStateFlow<ContextoUiState>(ContextoUiState.Carregando)
    val contextoState = _contextoState.asStateFlow()

    init {carregarContextos()}

    fun carregarContextos(){
        _contextoState.value = ContextoUiState.Carregando


        viewModelScope.launch {
            _contextoState.value = when (val r = repository.listar_contexto()) {
               is ResultadoRede.Falha -> ContextoUiState.Erro(r.erro.mensagem)
               is ResultadoRede.Sucesso ->
                   if(r.dado.isEmpty()) ContextoUiState.Vazio
                   else ContextoUiState.Sucesso(r.dado)
            }
        }
    }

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
