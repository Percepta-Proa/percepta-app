package com.example.front_proa_percepta.ui.navigation

import androidx.lifecycle.ViewModel
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


data class FormularioAnalise(
    val objetivoId: String? = null,
    val contextoId: String? = null,
    val analiseOrigemId: String? = null
)

class AnaliseFlowViewModel : ViewModel() {

    private val _formulario = MutableStateFlow(FormularioAnalise())
    val formulario: StateFlow<FormularioAnalise> = _formulario.asStateFlow()

    private val _resultado = MutableStateFlow<ResultadoAnalise?>(null)
    val resultado: StateFlow<ResultadoAnalise?> = _resultado.asStateFlow()

    private var fotoJpeg: ByteArray? = null

    fun atualizarFormulario(novo: FormularioAnalise) { _formulario.value = novo }

    fun guardarResultado(resultado: ResultadoAnalise) {
        _resultado.value = resultado
        com.example.front_proa_percepta.data.local.CacheAnalise.ultimoResultado = resultado
    }

    fun guardarFoto(bytes: ByteArray) { fotoJpeg = bytes }

    fun fotoParaEnvio(): ByteArray? = fotoJpeg

    // Chamar assim que a análise terminar com sucesso.
    fun descartarFoto() { fotoJpeg = null }

    override fun onCleared() { fotoJpeg = null }
}