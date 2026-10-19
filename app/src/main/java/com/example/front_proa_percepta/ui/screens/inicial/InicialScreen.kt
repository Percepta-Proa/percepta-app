package com.example.front_proa_percepta.ui.screens.inicial

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao

@Composable
fun InicialScreen(
    onIniciar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Tela inicial",
        textoBotao = "Iniciar",
        onBotao = onIniciar
    )
}