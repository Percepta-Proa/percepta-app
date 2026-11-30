package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.Contexto
import com.example.front_proa_percepta.data.model.Objetivo
import com.example.front_proa_percepta.data.remote.ErroApi
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.remote.ehInesperado
import com.example.front_proa_percepta.data.repository.RepositoryContexto
import com.example.front_proa_percepta.data.repository.RepositoryObjetivo
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface ContextoUiState {
    data object Carregando : ContextoUiState
    data object Vazio : ContextoUiState
    data class Erro(val erro: ErroApi) : ContextoUiState
    data class Sucesso(val contextos: List<Contexto>) : ContextoUiState
}

sealed interface ObjetivoUiState {
    data object Carregando : ObjetivoUiState
    data object Vazio : ObjetivoUiState
    data class Erro(val mensagem: String) : ObjetivoUiState
    data class Sucesso(val objetivos: List<Objetivo>) : ObjetivoUiState
}

data class PreparacaoUiState(
    val imagensSelecionadas: List<String> = emptyList(),
    val contextoSelecionado: String? = null,
    val contextoSelecionadoId: String? = null
) {
    val podeContinuar: Boolean
        get() = imagensSelecionadas.isNotEmpty() && contextoSelecionado != null
}

class PreparacaoViewModel(
    private val repositoryContexto: RepositoryContexto = RepositoryContexto(),
    private val repositoryObjetivo: RepositoryObjetivo = RepositoryObjetivo()
) : ViewModel() {

    private val _contextoState = MutableStateFlow<ContextoUiState>(ContextoUiState.Carregando)
    val contextoState = _contextoState.asStateFlow()

    private val _objetivoState = MutableStateFlow<ObjetivoUiState>(ObjetivoUiState.Carregando)
    val objetivoState = _objetivoState.asStateFlow()

    private val _erroInesperado = Channel<Unit>(Channel.BUFFERED)
    val erroInesperado = _erroInesperado.receiveAsFlow()

    init {
        carregarContextos()
        carregarObjetivos()
    }

    fun carregarContextos() {
        _contextoState.value = ContextoUiState.Carregando
        viewModelScope.launch {
            _contextoState.value = when (val r = repositoryContexto.listar_contexto()) {
                is ResultadoRede.Falha -> {
                    if (r.erro.ehInesperado) _erroInesperado.trySend(Unit)
                    ContextoUiState.Erro(r.erro)
                }
                is ResultadoRede.Sucesso ->
                    if (r.dado.isEmpty()) ContextoUiState.Vazio
                    else ContextoUiState.Sucesso(r.dado)
            }
        }
    }

    fun carregarObjetivos() {
        _objetivoState.value = ObjetivoUiState.Carregando
        viewModelScope.launch {
            _objetivoState.value = when (val r = repositoryObjetivo.listarObjetivos()) {
                is ResultadoRede.Falha -> ObjetivoUiState.Erro(r.erro.mensagem)
                is ResultadoRede.Sucesso ->
                    if (r.dado.isEmpty()) ObjetivoUiState.Vazio
                    else ObjetivoUiState.Sucesso(r.dado)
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
                        imagensSelecionadas = estado.imagensSelecionadas - imagem
                    )

                estado.imagensSelecionadas.size < 2 ->
                    estado.copy(
                        imagensSelecionadas = estado.imagensSelecionadas + imagem,
                    )

                else -> estado
            }
        }
    }

    fun selecionarContexto(contextoNome: String, contextoId: String? = null) {
        _uiState.update {
            it.copy(
                contextoSelecionado = contextoNome,
                contextoSelecionadoId = contextoId
            )
        }
    }
}
