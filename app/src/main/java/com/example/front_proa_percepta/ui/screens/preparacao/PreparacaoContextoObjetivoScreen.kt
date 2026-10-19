package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

// Card: Fluxo de preparacao da analise (Front)
// Tela unica com 2 passos: contexto e objetivo. (Antes eram 3, mas por desições tecnicas alterei para 2 telas tela 1:objetivo e contexto e tela 2: foto)

@Composable
fun PreparacaoContextoObjetivoScreen(
    flow: AnaliseFlowViewModel,
    onNext: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Fluxo de preparacao",
        textoBotao = "Proximo Passo",
        onBotao = onNext
    )
}
