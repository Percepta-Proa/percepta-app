package com.example.front_proa_percepta.ui.screens.ofensiva

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.local.OfensivaRepository
import com.example.front_proa_percepta.data.utils.RegistroOfensiva
import com.example.front_proa_percepta.data.utils.calcularOfensiva
import com.example.front_proa_percepta.data.utils.gerarSequencia
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate

// Um dia da semana na faixa "Seg ... Dom" da tela.
data class DiaDaSemana(
    val letra: String,
    val concluido: Boolean,
    val hoje: Boolean
)

sealed interface OfensivaUiState {
    data object Carregando : OfensivaUiState
    data class Sucesso(
        val atual: Int,
        val maior: Int,
        val concluidoHoje: Boolean,
        val semana: List<DiaDaSemana>
    ) : OfensivaUiState
}

// ViewModel da ofensiva. Fica no nivel do app (ver PerceptaNavHost) para que a tela de Missoes
// (que registra a conclusao) e a tela de Ofensiva (que exibe) usem o MESMO objeto.
// Os dados de verdade ficam no DataStore, entao sobrevivem a fechar e abrir o app.
class OfensivaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = OfensivaRepository(application)

    val uiState: StateFlow<OfensivaUiState> = repository.registro
        .map { montarEstado(it, LocalDate.now()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), OfensivaUiState.Carregando)

    // Chamado quando o usuario marca uma missao como concluida.
    fun registrarConclusaoHoje() {
        viewModelScope.launch { repository.registrarConclusao(LocalDate.now()) }
    }

    private fun montarEstado(registro: RegistroOfensiva, hoje: LocalDate): OfensivaUiState.Sucesso {
        val ofensiva = calcularOfensiva(registro, hoje)

        // Dias da sequencia atual (vazia se a ofensiva ja foi perdida).
        val diasDaSequencia: Set<LocalDate> =
            if (ofensiva.atual > 0) gerarSequencia(registro.primeiroDia!!, registro.ultimoDia!!).toSet()
            else emptySet()

        val segunda = hoje.minusDays((hoje.dayOfWeek.value - DayOfWeek.MONDAY.value).toLong())
        val semana = (0L..6L).map { deslocamento ->
            val dia = segunda.plusDays(deslocamento)
            DiaDaSemana(
                letra = LETRAS[deslocamento.toInt()],
                concluido = dia in diasDaSequencia,
                hoje = dia == hoje
            )
        }

        return OfensivaUiState.Sucesso(
            atual = ofensiva.atual,
            maior = ofensiva.maior,
            concluidoHoje = registro.ultimoDia == hoje,
            semana = semana
        )
    }

    private companion object {
        val LETRAS = listOf("S", "T", "Q", "Q", "S", "S", "D")
    }
}
