package com.exemplo.cameraxdemo.apresentacao

import com.exemplo.cameraxdemo.dominio.ResultadoAnalise

sealed interface EstadoAnalise {
    object Ocioso : EstadoAnalise
    object Processando : EstadoAnalise
    data class Sucesso(val resultado: ResultadoAnalise) : EstadoAnalise
    data class Erro(val mensagem: String) : EstadoAnalise
}


//update @nyxaev 12/11