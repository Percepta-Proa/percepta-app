package com.example.front_proa_percepta.ui.screens.evolucao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.AjustesSugeridos
import com.example.front_proa_percepta.data.model.EstadoPrincipal
import com.example.front_proa_percepta.data.model.Metricas
import com.example.front_proa_percepta.data.model.NotasPostura
import com.example.front_proa_percepta.data.model.NotasRoupa
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryAnalise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface EvolucaoUiState {
    data object Carregando : EvolucaoUiState
    data object Vazio : EvolucaoUiState
    data class Erro(val mensagem: String) : EvolucaoUiState
    data class Sucesso(val analises: List<ResultadoAnalise>) : EvolucaoUiState
}

class EvolucaoViewModel(
    private val repositoryAnalise: RepositoryAnalise = RepositoryAnalise()
) : ViewModel() {

    private val _uiState = MutableStateFlow<EvolucaoUiState>(EvolucaoUiState.Carregando)
    val uiState: StateFlow<EvolucaoUiState> = _uiState.asStateFlow()

    init {
        carregarAnalises()
    }

    fun carregarAnalises(resultadoParam: ResultadoAnalise? = null) {
        val resultadoAtivo = resultadoParam ?: com.example.front_proa_percepta.data.local.CacheAnalise.ultimoResultado
        _uiState.value = EvolucaoUiState.Carregando
        viewModelScope.launch {
            when (val r = repositoryAnalise.listarAnalises()) {
                is ResultadoRede.Sucesso -> {
                    val lista = r.dado.toMutableList()
                    if (resultadoAtivo != null && lista.none { it.id == resultadoAtivo.id }) {
                        lista.add(0, resultadoAtivo)
                    }
                    if (lista.isEmpty()) {
                        val mockLocais = listarAnalisesLocais(resultadoAtivo)
                        _uiState.value = EvolucaoUiState.Sucesso(mockLocais)
                    } else {
                        _uiState.value = EvolucaoUiState.Sucesso(lista)
                    }
                }
                is ResultadoRede.Falha -> {
                    val mockLocais = listarAnalisesLocais(resultadoAtivo)
                    _uiState.value = EvolucaoUiState.Sucesso(mockLocais)
                }
            }
        }
    }

    private fun listarAnalisesLocais(resultadoAtivo: ResultadoAnalise? = null): List<ResultadoAnalise> {
        val lista = mutableListOf<ResultadoAnalise>()
        if (resultadoAtivo != null) {
            lista.add(resultadoAtivo)
        }
        lista.addAll(stubsFixos)
        return lista
    }

    private val stubsFixos: List<ResultadoAnalise>
        get() = listOf(
            ResultadoAnalise(
                id = "6af076f75d16bd962a6ce70a",
                idUsuario = "6af076f75d16bd962a6ce70c",
                fotoUtilizavel = true,
                motivoSeNao = null,
                compatibilidadeContextoAlvo = 88,
                metricas = Metricas(88, 85, 90, 82),
                roupa = NotasRoupa(85, 88, 90, 82),
                postura = NotasPostura(88, 85, 90),
                observacoes = null,
                interpretacaoContextual = "Postura confiante e alinhada para apresentações profissionais.",
                pontosFortes = listOf("Excelente alinhamento de ombros", "Expressão facial amigável"),
                ajustesSugeridos = AjustesSugeridos(
                    roupa = listOf("Dobre suavemente as mangas"),
                    postura = listOf("Relaxe levemente o pescoço")
                ),
                investimento = null,
                estadoPrincipal = EstadoPrincipal.PROFISSIONALISMO,
                situacaoObjetivo = null
            ),
            ResultadoAnalise(
                id = "6af076f75d16bd962a6ce70b",
                idUsuario = "6af076f75d16bd962a6ce70c",
                fotoUtilizavel = true,
                motivoSeNao = null,
                compatibilidadeContextoAlvo = 75,
                metricas = Metricas(75, 80, 70, 78),
                roupa = NotasRoupa(75, 80, 70, 78),
                postura = NotasPostura(75, 80, 70),
                observacoes = null,
                interpretacaoContextual = "Comunicação clara e tom acolhedor em conversas do dia a dia.",
                pontosFortes = listOf("Tom de voz equilibrado", "Boa presença de olhar"),
                ajustesSugeridos = AjustesSugeridos(
                    roupa = listOf("Ajustar colarinho da camisa"),
                    postura = listOf("Manter coluna ereta ao sentar")
                ),
                investimento = null,
                estadoPrincipal = EstadoPrincipal.CONFIANCA,
                situacaoObjetivo = null
            )
        )
}
