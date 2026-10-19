package com.example.front_proa_percepta.ui.screens.feedback

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

@Composable
fun PlanoDeAjusteScreen(
    flow: AnaliseFlowViewModel,
    onVoltar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Plano de ajuste",
        textoBotao = "Voltar",
        onBotao = onVoltar
    )
}