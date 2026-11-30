package com.example.front_proa_percepta.ui.screens.missoes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.Missao
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryMissao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface MissoesUiState {
    data object Carregando : MissoesUiState
    data object Vazio : MissoesUiState
    data class Erro(val mensagem: String) : MissoesUiState
    data class Sucesso(val missoes: List<Missao>) : MissoesUiState
}

class MissoesViewModel(
    private val repository: RepositoryMissao = RepositoryMissao()
) : ViewModel() {

    private val _uiState = MutableStateFlow<MissoesUiState>(MissoesUiState.Carregando)
    val uiState: StateFlow<MissoesUiState> = _uiState.asStateFlow()

    fun carregarMissoes(analiseIdURL: String, analiseAtiva: ResultadoAnalise?) {
        if (analiseIdURL.isBlank() && analiseAtiva == null) {
            _uiState.value = MissoesUiState.Vazio
            return
        }

        if (analiseIdURL == analiseAtiva?.id || analiseIdURL.isBlank()) {
            gerar(analiseAtiva)
        } else {
            viewModelScope.launch {
                _uiState.value = MissoesUiState.Carregando
                when(val resposta = repository.listarMissoes(analiseIdURL)) {
                    is ResultadoRede.Falha -> _uiState.value = MissoesUiState.Erro(resposta.erro.mensagem)
                    is ResultadoRede.Sucesso -> _uiState.value =
                        if(resposta.dado.isEmpty()) MissoesUiState.Vazio
                        else MissoesUiState.Sucesso(resposta.dado)
                }
            }
        }
    }

    fun gerar(resultado: ResultadoAnalise?, forcar: Boolean = false) {
        if (!forcar && _uiState.value is MissoesUiState.Sucesso) return
        if (resultado == null || resultado.id.isBlank()) {
            _uiState.value = MissoesUiState.Vazio
            return
        }
        _uiState.value = MissoesUiState.Carregando

        viewModelScope.launch {
            _uiState.value = when(val missao = repository.gerarMissoes(resultado.id)) {
                is ResultadoRede.Falha -> MissoesUiState.Erro(missao.erro.mensagem)
                is ResultadoRede.Sucesso ->
                    if (missao.dado.isEmpty()) MissoesUiState.Vazio
                    else MissoesUiState.Sucesso(missao.dado)
            }
        }
    }

    fun alternarConclusao(id: String) {
        _uiState.update { estado ->
            if (estado is MissoesUiState.Sucesso) {
                viewModelScope.launch {
                    repository.completarMissao(id)
                }
                estado.copy(
                    missoes = estado.missoes.map {
                        if (it.id == id) it.copy(concluida = !it.concluida) else it
                    }
                )
            } else estado
        }
    }

    //stub
    private fun listarMissoes(resultado: ResultadoAnalise?): List<Missao> =
        listOf(
            Missao(
                id = "1",
                analiseId = resultado?.id ?: "",
                titulo = "Dê espaço aos ombros",
                descricao = "Perceba onde seus ombros estão e deixe-os descer.",
                orientacaoPratica = "Hoje, antes de uma conversa, solte o ar devagar e relaxe os ombros por 1 minuto."
            ),
            Missao(
                id = "2",
                analiseId = resultado?.id ?: "",
                titulo = "Traga um detalhe seu",
                descricao = "Um toque pessoal aproxima as pessoas da sua intenção.",
                orientacaoPratica = "Escolha um acessório ou dobre as mangas da roupa que vai usar hoje."
            ),
            Missao(
                id = "3",
                analiseId = resultado?.id ?: "",
                titulo = "Olhar à frente",
                descricao = "Manter o olhar aberto transmite presença e calma.",
                orientacaoPratica = "Em uma conversa de hoje, sustente o olhar por alguns segundos antes de responder."
            )
        )
}
