package com.example.front_proa_percepta.ui.screens.camera

import com.example.front_proa_percepta.data.model.ResultadoAnalise

sealed interface EstadoAnalise {
    object Ocioso : EstadoAnalise
    object Processando : EstadoAnalise
    data class Sucesso(val resultado: ResultadoAnalise) : EstadoAnalise
    data class Erro(val mensagem: String) : EstadoAnalise
}


//update @nyxaev 12/11