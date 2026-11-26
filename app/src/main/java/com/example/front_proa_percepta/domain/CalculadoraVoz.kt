package com.example.front_proa_percepta.domain

import kotlin.math.abs

object CalculadoraVoz {

    fun calcular(amostrasAmplas: List<Float>): MetricasVoz {
        if (amostrasAmplas.isEmpty()) {
            return MetricasVoz(
                volumeMedioDb = -80f,
                volumePicoDb = -80f,
                taxaSilencio = 1f,
                estabilidadeTom = 0f
            )
        }

        val volumeMedioDb = amostrasAmplas.average().toFloat()
        val volumePicoDb = amostrasAmplas.maxOrNull() ?: -80f

        val limiarSilencioDb = -45f
        val amostrasSilencio = amostrasAmplas.count { it < limiarSilencioDb }
        val taxaSilencio = amostrasSilencio.toFloat() / amostrasAmplas.size.toFloat()

        val variacoes = mutableListOf<Float>()
        for (i in 1 until amostrasAmplas.size) {
            variacoes.add(abs(amostrasAmplas[i] - amostrasAmplas[i - 1]))
        }

        val variacaoMedia = if (variacoes.isNotEmpty()) variacoes.average().toFloat() else 0f
        val estabilidadeTom = (1f - (variacaoMedia / 40f)).coerceIn(0f, 1f)

        return MetricasVoz(
            volumeMedioDb = volumeMedioDb,
            volumePicoDb = volumePicoDb,
            taxaSilencio = taxaSilencio,
            estabilidadeTom = estabilidadeTom
        )
    }
}
