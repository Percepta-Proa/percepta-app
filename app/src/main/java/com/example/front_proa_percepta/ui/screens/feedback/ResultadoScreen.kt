package com.example.front_proa_percepta.ui.screens.feedback

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

// Card: Feedback (parte 2). Le flow.resultado e mostra metricas e ilustracao.
@Composable
fun ResultadoScreen(
    flow: AnaliseFlowViewModel,
    onReavaliar: () -> Unit,
    onComparar: () -> Unit,
    onPlanejar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Resultado da analise",
        textoBotao = "Reavaliar",
        onBotao = onReavaliar,
        textoBotaoSecundario = "Comparar",
        onBotaoSecundario = onComparar
    )
}
