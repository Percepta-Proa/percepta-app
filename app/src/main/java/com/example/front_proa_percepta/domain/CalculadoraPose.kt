package com.example.front_proa_percepta.domain

import com.google.mlkit.vision.pose.Pose
import com.google.mlkit.vision.pose.PoseLandmark
import kotlin.math.atan2
import kotlin.math.hypot

object CalculadoraPose {

    fun calcular(pose: Pose, larguraImagem: Int, alturaImagem: Int): MetricasPose? {
        val ombroEsquerdo = pose.getPoseLandmark(PoseLandmark.LEFT_SHOULDER)
        val ombroDireito = pose.getPoseLandmark(PoseLandmark.RIGHT_SHOULDER)
        val orelhaEsquerda = pose.getPoseLandmark(PoseLandmark.LEFT_EAR)
        val orelhaDireita = pose.getPoseLandmark(PoseLandmark.RIGHT_EAR)

        if (ombroEsquerdo == null || ombroDireito == null) return null

        val dxOmbro = (ombroDireito.position.x - ombroEsquerdo.position.x).toDouble()
        val dyOmbro = (ombroDireito.position.y - ombroEsquerdo.position.y).toDouble()
        val inclinacaoOmbros = Math.toDegrees(atan2(dyOmbro, dxOmbro))

        val inclinacaoCabeca = if (orelhaEsquerda != null && orelhaDireita != null) {
            val dxOrelha = (orelhaDireita.position.x - orelhaEsquerda.position.x).toDouble()
            val dyOrelha = (orelhaDireita.position.y - orelhaEsquerda.position.y).toDouble()
            Math.toDegrees(atan2(dyOrelha, dxOrelha))
        } else {
            0.0
        }

        val diagonalReferencia = hypot(larguraImagem.toDouble(), alturaImagem.toDouble()).coerceAtLeast(1.0)
        val distanciaOmbrosNormalizada = hypot(dxOmbro, dyOmbro) / diagonalReferencia

        val pulsoEsquerdo = pose.getPoseLandmark(PoseLandmark.LEFT_WRIST)
        val pulsoDireito = pose.getPoseLandmark(PoseLandmark.RIGHT_WRIST)
        val aberturaBracosNormalizada = if (pulsoEsquerdo != null && pulsoDireito != null) {
            val dxBracos = (pulsoDireito.position.x - pulsoEsquerdo.position.x).toDouble()
            val dyBracos = (pulsoDireito.position.y - pulsoEsquerdo.position.y).toDouble()
            hypot(dxBracos, dyBracos) / diagonalReferencia
        } else {
            0.0
        }

        val confiancaMedia = pose.allPoseLandmarks.map { it.inFrameLikelihood }.average().toFloat()

        val posturaClassificacao = when {
            Math.abs(inclinacaoOmbros) > 12.0 -> "Ombros Inclinados"
            Math.abs(inclinacaoCabeca) > 15.0 -> "Cabeça Inclinada"
            distanciaOmbrosNormalizada < 0.12 -> "Distante ou Encolhido"
            else -> "Postura Neutra/Alinhada"
        }

        return MetricasPose(
            posturaClassificacao = posturaClassificacao,
            inclinacaoOmbrosGraus = inclinacaoOmbros,
            inclinacaoCabecaGraus = inclinacaoCabeca,
            aberturaBracosNormalizada = aberturaBracosNormalizada,
            distanciaOmbrosNormalizada = distanciaOmbrosNormalizada,
            confiancaMedia = confiancaMedia
        )
    }
}
