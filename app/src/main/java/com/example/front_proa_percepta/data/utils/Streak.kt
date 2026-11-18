package com.example.Percepta.utils

import java.time.LocalDate

data class Ofensiva(
    val atual: Int,
    val maior: Int
)

fun calcularOfensiva(
    maior: Int,
    primeiroDiaSequencia: LocalDate,
    ultimoDiaSequencia: LocalDate,
    hoje: LocalDate
): Ofensiva {
    val dias = if (ultimoDiaSequencia.plusDays(1) == hoje) {
        gerarSequencia(primeiroDiaSequencia, ultimoDiaSequencia)
    } else {
        emptyList()
    }

    if (dias.isEmpty()) return Ofensiva(atual = 0, maior = 0)

    val atual = dias.size
    return Ofensiva(atual = atual, maior = maxOf(atual, maior))
}

fun gerarSequencia(inicio: LocalDate, fim: LocalDate): List<LocalDate> {
    if (inicio.isAfter(fim)) return emptyList()

    return generateSequence(inicio) { it.plusDays(1) }
        .takeWhile { !it.isAfter(fim) }
        .toList()
}
