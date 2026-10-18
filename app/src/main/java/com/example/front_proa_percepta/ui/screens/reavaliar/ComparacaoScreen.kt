package com.example.front_proa_percepta.ui.screens.reavaliar

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

// Card: Reavaliar. Compara o resultado atual com a analise anterior guardada no aparelho.
@Composable
fun ComparacaoScreen(
    flow: AnaliseFlowViewModel,
    onVoltar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Comparacao antes e depois",
        textoBotao = "Voltar",
        onBotao = onVoltar
    )
}
