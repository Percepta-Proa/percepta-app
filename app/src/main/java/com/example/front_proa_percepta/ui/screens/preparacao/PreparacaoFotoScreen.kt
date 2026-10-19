package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

@Composable
fun PreparacaoFotoScreen(
    flow: AnaliseFlowViewModel,
    onEnviar: () -> Unit
){
    TelaEmConstrucao(
        titulo = "Preparacao da foto",
        textoBotao = "Enviar",
        onBotao = onEnviar
    )
}