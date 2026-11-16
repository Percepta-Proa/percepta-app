package com.example.front_proa_percepta.ui.screens.missoes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.Missao
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Os 4 estados da tela: carregando, vazio, erro e sucesso (com a lista).
sealed interface MissoesUiState {
    data object Carregando : MissoesUiState
    data object Vazio : MissoesUiState
    data class Erro(val mensagem: String) : MissoesUiState
    data class Sucesso(val missoes: List<Missao>) : MissoesUiState
}

// ViewModel (FAKE) das missoes: gera 3 missoes locais, sem chamar o backend.
// Quando a rede ficar pronta, troque so o corpo de buscarMissoes().
// Pertence ao grafo "analise" (ver PerceptaNavHost) para nao perder as missoes concluidas ao voltar.
class MissoesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<MissoesUiState>(MissoesUiState.Carregando)
    val uiState: StateFlow<MissoesUiState> = _uiState.asStateFlow()

    // Chamado ao chegar da tela de resultado. Se ja tem missoes, nao gera de novo.
    fun gerar(resultado: ResultadoAnalise?, forcar: Boolean = false) {
        if (!forcar && _uiState.value is MissoesUiState.Sucesso) return
        _uiState.value = MissoesUiState.Carregando
        viewModelScope.launch {
            try {
                val missoes = buscarMissoes(resultado)
                _uiState.value =
                    if (missoes.isEmpty()) MissoesUiState.Vazio else MissoesUiState.Sucesso(missoes)
            } catch (e: Exception) {
                _uiState.value = MissoesUiState.Erro("Não foi possível carregar suas missões.")
            }
        }
    }

    // Marca a missao como concluida (e desmarca se tocar de novo).
    fun alternarConclusao(id: String) {
        _uiState.update { estado ->
            if (estado is MissoesUiState.Sucesso) {
                estado.copy(
                    missoes = estado.missoes.map {
                        if (it.id == id) it.copy(concluida = !it.concluida) else it
                    }
                )
            } else estado
        }
    }

    // FAKE: simula a espera da rede e devolve 3 missoes fixas.
    @Suppress("UNUSED_PARAMETER")
    private suspend fun buscarMissoes(resultado: ResultadoAnalise?): List<Missao> {
        delay(800)
        return listOf(
            Missao(
                id = "1",
                titulo = "Dê espaço aos ombros",
                descricao = "Perceba onde seus ombros estão e deixe-os descer.",
                orientacao = "Hoje, antes de uma conversa, solte o ar devagar e relaxe os ombros por 1 minuto."
            ),
            Missao(
                id = "2",
                titulo = "Traga um detalhe seu",
                descricao = "Um toque pessoal aproxima as pessoas da sua intenção.",
                orientacao = "Escolha um acessório ou dobre as mangas da roupa que vai usar hoje."
            ),
            Missao(
                id = "3",
                titulo = "Olhar à frente",
                descricao = "Manter o olhar aberto transmite presença e calma.",
                orientacao = "Em uma conversa de hoje, sustente o olhar por alguns segundos antes de responder."
            )
        )
    }
}
