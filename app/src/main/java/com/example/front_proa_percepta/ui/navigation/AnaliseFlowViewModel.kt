package com.example.front_proa_percepta.ui.navigation

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// O que o usuario escolheu no Fluxo de preparacao.
// fotoUri aponta para a foto JA reduzida e comprimida (arquivo no cache do app).
data class FormularioAnalise(
    val objetivoId: String? = null,
    val contextoId: String? = null,
    val fotoUri: Uri? = null,
    // Preenchido pelo Reavaliar: id da analise anterior (vai junto no envio).
    val analiseOrigemId: String? = null
)

// ViewModel COMPARTILHADO entre Preparacao, Processamento, Resultado e Comparacao.
// Ele so carrega os dados que passam de uma tela para a outra.
// Cada tela continua com o seu proprio ViewModel para o estado dela.
class AnaliseFlowViewModel : ViewModel() {

    private val _formulario = MutableStateFlow(FormularioAnalise())
    val formulario: StateFlow<FormularioAnalise> = _formulario.asStateFlow()

    private val _resultado = MutableStateFlow<ResultadoAnalise?>(null)
    val resultado: StateFlow<ResultadoAnalise?> = _resultado.asStateFlow()

    fun atualizarFormulario(novo: FormularioAnalise) {
        _formulario.value = novo
    }

    fun guardarResultado(resultado: ResultadoAnalise) {
        _resultado.value = resultado
    }
}
