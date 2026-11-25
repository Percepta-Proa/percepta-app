package com.example.front_proa_percepta.data.remote

import android.util.Log
import com.google.gson.Gson
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

private val gson = Gson()

private class RespostaVaziaException(mensagem: String? = null) : RuntimeException(mensagem ?: "A resposta não trouxe dados")

suspend fun <T : Any> chamarApi(bloco: suspend () -> ApiResponse<T>): ResultadoRede<T> =
    executar {
        val resposta = bloco()
        resposta.data ?: throw RespostaVaziaException(resposta.message)
    }

suspend fun chamarApiSemDado(bloco: suspend () -> ApiResponse<Unit>): ResultadoRede<Unit> =
    executar {
        bloco()
        Unit
    }

private suspend fun <R> executar(bloco: suspend () -> R): ResultadoRede<R> =
    withContext(Dispatchers.IO) {
        try {
            ResultadoRede.Sucesso(bloco())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Log.e("PerceptaApi", "Falha na chamada", e)
            ResultadoRede.Falha(traduzir(e))
        }
    }

private fun traduzir(erro: Throwable): ErroApi = when (erro) {
    is RespostaVaziaException -> ErroApi(TipoErro.DESCONHECIDO, erro.message ?: "A resposta não trouxe dados.")
    is HttpException -> traduzirHttp(erro)
    is SocketTimeoutException -> ErroApi(
        TipoErro.TEMPO_ESGOTADO,
        "A resposta demorou mais que o esperado. Tente novamente."
    )
    is IOException -> ErroApi(
        TipoErro.SEM_CONEXAO,
        "Sem conexão com o servidor. Verifique sua internet."
    )
    else -> ErroApi(TipoErro.DESCONHECIDO, "Algo inesperado aconteceu. Tente novamente.")
}

private fun traduzirHttp(erro: HttpException): ErroApi {
    val corpo = lerCorpo(erro)
    val codigo = erro.code()
    return when (codigo) {
        400 -> ErroApi(TipoErro.VALIDACAO, corpo?.message ?: "Dados inválidos.", codigo, corpo?.errors.orEmpty())
        404 -> ErroApi(TipoErro.NAO_ENCONTRADO, corpo?.message ?: "Não encontrado.", codigo)
        409 -> ErroApi(TipoErro.CONFLITO, corpo?.message ?: "Este registro já existe.", codigo)
        413 -> ErroApi(TipoErro.FOTO_GRANDE, "A foto é grande demais (máximo de 5 MB).", codigo)
        415 -> ErroApi(TipoErro.FOTO_FORMATO, "Envie a foto em JPEG, PNG ou WebP.", codigo)
        422 -> ErroApi(TipoErro.FOTO_INUTILIZAVEL, corpo?.message ?: "Não foi possível usar esta foto.", codigo)
        429 -> ErroApi(TipoErro.IA_OCUPADA, "Muita gente usando agora. Tente de novo em instantes.", codigo)
        502, 503 -> ErroApi(TipoErro.INDISPONIVEL, "O serviço está indisponível no momento.", codigo)
        else -> ErroApi(TipoErro.SERVIDOR, "Erro no servidor. Tente novamente mais tarde.", codigo)
    }
}

private fun lerCorpo(erro: HttpException): ErroCorpo? =
    try {
        erro.response()?.errorBody()?.string()?.let { gson.fromJson(it, ErroCorpo::class.java) }
    } catch (e: Exception) {
        null
    }
