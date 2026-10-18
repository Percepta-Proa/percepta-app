package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

// Card: Fluxo de preparacao da analise (Front)
// Tela unica com 3 passos: contexto, objetivo e foto.
// Ao terminar, chame flow.atualizarFormulario(...) e depois onEnviar().
@Composable
fun PreparacaoScreen(
    flow: AnaliseFlowViewModel,
    onEnviar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Fluxo de preparacao",
        textoBotao = "Enviar",
        onBotao = onEnviar
    )
}
