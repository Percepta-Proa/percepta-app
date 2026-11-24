package com.example.front_proa_percepta.data.remote

sealed interface ResultadoRede<out T> {
    data class Sucesso<T>(val dado: T) : ResultadoRede<T>
    data class Falha(val erro: ErroApi) : ResultadoRede<Nothing>
}

inline fun <T, R> ResultadoRede<T>.mapear(transformar: (T) -> R): ResultadoRede<R> =
    when (this) {
        is ResultadoRede.Sucesso -> ResultadoRede.Sucesso(transformar(dado))
        is ResultadoRede.Falha -> this
    }
