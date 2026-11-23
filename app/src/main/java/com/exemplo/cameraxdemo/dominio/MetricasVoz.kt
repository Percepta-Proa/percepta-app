package com.exemplo.cameraxdemo.dominio

data class MetricasVoz(
    val volumeMedioDb: Float,
    val volumePicoDb: Float,
    val taxaSilencio: Float,
    val estabilidadeTom: Float
)
