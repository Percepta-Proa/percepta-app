package com.example.front_proa_percepta.data.utils

import java.time.LocalDate

data class Ofensiva(
    val atual: Int,
    val maior: Int
)


data class RegistroOfensiva(
    val primeiroDia: LocalDate? = null,
    val ultimoDia: LocalDate? = null,
    val maior: Int = 0
)

fun calcularOfensiva(
    maior: Int,
    primeiroDiaSequencia: LocalDate,
    ultimoDiaSequencia: LocalDate,
    hoje: LocalDate
): Ofensiva {
    val ativa = ultimoDiaSequencia == hoje || ultimoDiaSequencia.plusDays(1) == hoje
    val atual = if (ativa) gerarSequencia(primeiroDiaSequencia, ultimoDiaSequencia).size else 0
    return Ofensiva(atual = atual, maior = maxOf(atual, maior))
}

fun calcularOfensiva(registro: RegistroOfensiva, hoje: LocalDate): Ofensiva {
    val primeiro = registro.primeiroDia
    val ultimo = registro.ultimoDia
    if (primeiro == null || ultimo == null) return Ofensiva(atual = 0, maior = registro.maior)
    return calcularOfensiva(registro.maior, primeiro, ultimo, hoje)
}

fun registrarDia(registro: RegistroOfensiva, hoje: LocalDate): RegistroOfensiva {
    val primeiro = registro.primeiroDia
    val ultimo = registro.ultimoDia

    val novo = when {
        primeiro == null || ultimo == null -> RegistroOfensiva(hoje, hoje, registro.maior)
        ultimo == hoje -> registro
        ultimo.isAfter(hoje) -> registro // relogio do aparelho voltou no tempo: nao mexe
        ultimo.plusDays(1) == hoje -> registro.copy(ultimoDia = hoje)
        else -> RegistroOfensiva(hoje, hoje, registro.maior)
    }

    val tamanho = gerarSequencia(novo.primeiroDia!!, novo.ultimoDia!!).size
    return novo.copy(maior = maxOf(novo.maior, tamanho))
}

fun gerarSequencia(inicio: LocalDate, fim: LocalDate): List<LocalDate> {
    if (inicio.isAfter(fim)) return emptyList()

    return generateSequence(inicio) { it.plusDays(1) }
        .takeWhile { !it.isAfter(fim) }
        .toList()
}
