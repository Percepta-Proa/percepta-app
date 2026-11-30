package com.example.front_proa_percepta.data.remote

import android.util.Log
import com.example.front_proa_percepta.BuildConfig
import com.example.front_proa_percepta.domain.MetricasPose
import com.example.front_proa_percepta.domain.MetricasVoz
import com.example.front_proa_percepta.domain.ResultadoAnalise
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class ClienteAnaliseApi(
    private val urlEndpoint: String = BuildConfig.URL_API
) {

    private val clienteOkHttp = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(10, TimeUnit.SECONDS)
        .build()

    private val jsonConfig = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    suspend fun enviarAnalise(requisicao: RequisicaoAnalise): ResultadoAnalise = withContext(Dispatchers.IO) {
        try {
            val payloadJson = jsonConfig.encodeToString(requisicao)
            val mediaType = "application/json; charset=utf-8".toMediaType()
            val corpo = payloadJson.toRequestBody(mediaType)

            val request = Request.Builder()
                .url(urlEndpoint)
                .post(corpo)
                .build()

            clienteOkHttp.newCall(request).execute().use { resposta ->
                val corpoString = resposta.body?.string() ?: ""

                if (!resposta.isSuccessful) {
                    return@withContext ResultadoAnalise(
                        status = "erro_http_${resposta.code}",
                        recomendacao = "Servidor respondeu com código de erro ${resposta.code}.",
                        resumo = "Erro HTTP: ${resposta.message}",
                        pose = null,
                        voz = null,
                        luminanciaMedia = requisicao.luminanciaMedia,
                        payloadJsonBruto = corpoString
                    )
                }

                val respostaParseada = ParserRespostaAnalise.parsear(corpoString)
                ParserRespostaAnalise.construirResultadoAnalise(
                    requisicao = requisicao,
                    respostaServidor = respostaParseada,
                    rawJson = corpoString
                )
            }
        } catch (e: Exception) {
            Log.d("CameraX", "API remota indisponível (${e.localizedMessage}). Gerando análise local com dados reais dos frames.")

            val resumoReal = StringBuilder()
            val recomendacoesReal = StringBuilder()

            val luminancia = requisicao.luminanciaMedia ?: 0.0
            resumoReal.append("Luminância: %.0f%%. ".format(luminancia.coerceIn(0.0, 100.0)))

            if (luminancia < 25.0) {
                recomendacoesReal.append("Aumente a iluminação do ambiente. ")
            } else if (luminancia > 90.0) {
                recomendacoesReal.append("Ambiente muito claro; ajuste a posição da luz. ")
            } else {
                recomendacoesReal.append("Nível de iluminação bom. ")
            }

            val poseDto = requisicao.metricasPose
            val metricasPoseDomain = poseDto?.let {
                MetricasPose(
                    posturaClassificacao = it.classificacao,
                    inclinacaoOmbrosGraus = it.inclinacaoOmbrosGraus,
                    inclinacaoCabecaGraus = it.inclinacaoCabecaGraus,
                    aberturaBracosNormalizada = it.aberturaBracos,
                    distanciaOmbrosNormalizada = it.distanciaOmbros,
                    confiancaMedia = it.confiancaMedia
                )
            }

            if (poseDto != null) {
                resumoReal.append("Postura: ${poseDto.classificacao}. ")
                if (poseDto.inclinacaoOmbrosGraus > 8.0) {
                    recomendacoesReal.append("Manter ombros alinhados. ")
                } else {
                    recomendacoesReal.append("Ombros bem posicionados! ")
                }
            } else {
                resumoReal.append("Postura não detectada. ")
                recomendacoesReal.append("Posicione-se em frente à câmera. ")
            }

            val vozDto = requisicao.metricasVoz
            val metricasVozDomain = vozDto?.let {
                MetricasVoz(
                    volumeMedioDb = it.volumeMedioDb,
                    volumePicoDb = it.volumePicoDb,
                    taxaSilencio = it.taxaSilencio,
                    estabilidadeTom = it.estabilidadeTom
                )
            }

            if (vozDto != null) {
                resumoReal.append("Voz: %.1f dB.".format(vozDto.volumeMedioDb))
            }

            ResultadoAnalise(
                status = "sucesso_local",
                recomendacao = recomendacoesReal.toString().trim(),
                resumo = resumoReal.toString().trim(),
                pose = metricasPoseDomain,
                voz = metricasVozDomain,
                luminanciaMedia = luminancia,
                payloadJsonBruto = null
            )
        }
    }
}
