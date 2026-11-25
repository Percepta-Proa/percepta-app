package com.example.front_proa_percepta.data.camera

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import com.example.front_proa_percepta.domain.CalculadoraVoz
import com.example.front_proa_percepta.domain.MetricasVoz
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.log10

class CapturadorVoz {

    private var gravadorAudio: AudioRecord? = null
    private var jobCaptura: Job? = null
    private val amostrasDb = mutableListOf<Float>()

    @SuppressLint("MissingPermission")
    fun iniciarCaptura(escopo: CoroutineScope, duracaoMs: Long = 3000L, aoConcluir: (MetricasVoz) -> Unit) {
        pararCaptura()
        amostrasDb.clear()

        val taxaAmostragem = 44100
        val canal = AudioFormat.CHANNEL_IN_MONO
        val formatoPCM = AudioFormat.ENCODING_PCM_16BIT

        val tamanhoBufferMinimo = AudioRecord.getMinBufferSize(taxaAmostragem, canal, formatoPCM)
        if (tamanhoBufferMinimo <= 0) {
            aoConcluir(CalculadoraVoz.calcular(emptyList()))
            return
        }

        try {
            gravadorAudio = AudioRecord(
                MediaRecorder.AudioSource.MIC,
                taxaAmostragem,
                canal,
                formatoPCM,
                tamanhoBufferMinimo * 2
            )

            gravadorAudio?.startRecording()
        } catch (e: Exception) {
            aoConcluir(CalculadoraVoz.calcular(emptyList()))
            return
        }

        jobCaptura = escopo.launch(Dispatchers.IO) {
            val buffer = ShortArray(tamanhoBufferMinimo)
            val inicio = System.currentTimeMillis()

            while (isActive && (System.currentTimeMillis() - inicio) < duracaoMs) {
                val lidos = gravadorAudio?.read(buffer, 0, buffer.size) ?: 0
                if (lidos > 0) {
                    var somaQuadrados = 0.0
                    for (i in 0 until lidos) {
                        val valor = buffer[i].toDouble()
                        somaQuadrados += valor * valor
                    }
                    val rms = Math.sqrt(somaQuadrados / lidos)
                    val db = if (rms > 0) 20 * log10(rms / 32767.0) else -80.0
                    synchronized(amostrasDb) {
                        amostrasDb.add(db.toFloat())
                    }
                }
                delay(50)
            }

            pararCaptura()
            val resultado = synchronized(amostrasDb) {
                CalculadoraVoz.calcular(amostrasDb)
            }
            aoConcluir(resultado)
        }
    }

    fun pararCaptura() {
        jobCaptura?.cancel()
        jobCaptura = null

        try {
            if (gravadorAudio?.state == AudioRecord.STATE_INITIALIZED) {
                gravadorAudio?.stop()
            }
        } catch (_: Exception) {
        } finally {
            gravadorAudio?.release()
            gravadorAudio = null
        }
    }
}
