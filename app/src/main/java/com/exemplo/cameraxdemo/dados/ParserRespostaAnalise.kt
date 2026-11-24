package com.exemplo.cameraxdemo.dados

import com.exemplo.cameraxdemo.dominio.ResultadoAnalise
import kotlinx.serialization.json.Json

object ParserRespostaAnalise {

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    fun parsear(corpoResposta: String): RespostaAnalise {
        return try {
            json.decodeFromString<RespostaAnalise>(corpoResposta)
        } catch (e: Exception) {
            RespostaAnalise(
                status = "erro_parse",
                recomendacao = "Falha ao processar payload retornado pelo servidor.",
                resumo = "Erro: ${e.localizedMessage}"
            )
        }
    }

    fun construirResultadoAnalise(
        requisicao: RequisicaoAnalise,
        respostaServidor: RespostaAnalise,
        rawJson: String
    ): ResultadoAnalise {
        return ResultadoAnalise(
            status = respostaServidor.status,
            recomendacao = respostaServidor.recomendacao,
            resumo = respostaServidor.resumo,
            pose = null,
            voz = null,
            luminanciaMedia = requisicao.luminanciaMedia,
            payloadJsonBruto = rawJson
        )
    }
}
