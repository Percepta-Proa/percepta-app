package com.example.front_proa_percepta.ui.screens.feedback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.remote.ResultadoRede
import com.example.front_proa_percepta.data.repository.RepositoryAnalise
import com.example.front_proa_percepta.ui.navigation.FormularioAnalise
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProcessamentoUiState {
    data object Enviando : ProcessamentoUiState
    data class Erro(val mensagem: String) : ProcessamentoUiState
    data class Sucesso(val resultado: ResultadoAnalise) : ProcessamentoUiState
}

class ProcessamentoViewModel(
    private val repository: RepositoryAnalise = RepositoryAnalise()
) : ViewModel() {

    private val _estado = MutableStateFlow<ProcessamentoUiState>(ProcessamentoUiState.Enviando)
    val estado: StateFlow<ProcessamentoUiState> = _estado.asStateFlow()

    private var iniciado = false
    private var job: Job? = null

    // Chamada uma única vez ao abrir a tela (girar o aparelho não reenvia a foto).
    fun iniciar(formulario: FormularioAnalise, fotoJpeg: ByteArray?) {
        if (iniciado) return
        iniciado = true
        enviar(formulario, fotoJpeg)
    }

    fun tentarNovamente(formulario: FormularioAnalise, fotoJpeg: ByteArray?) {
        enviar(formulario, fotoJpeg)
    }

    private fun enviar(formulario: FormularioAnalise, fotoJpeg: ByteArray?) {
        if (job?.isActive == true) return

        val objetivoId = formulario.objetivoId
        val contextoId = formulario.contextoId
        if (fotoJpeg == null || objetivoId == null || contextoId == null) {
            _estado.value = ProcessamentoUiState.Erro(
                "Faltam dados para a análise. Volte e confira objetivo, contexto e foto."
            )
            return
        }

        _estado.value = ProcessamentoUiState.Enviando
        job = viewModelScope.launch {
            _estado.value = when (
                val r = repository.analisar(fotoJpeg, objetivoId, contextoId, formulario.analiseOrigemId)
            ) {
                is ResultadoRede.Falha -> ProcessamentoUiState.Erro(r.erro.mensagem)
                is ResultadoRede.Sucesso -> ProcessamentoUiState.Sucesso(r.dado)
            }
        }
    }
}