package com.example.front_proa_percepta.ui.screens.termo

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao

// Card: Termo e consentimento (front)
@Composable
fun TermoScreen(onAceito: () -> Unit) {
    TelaEmConstrucao(
        titulo = "Termo e consentimento",
        textoBotao = "Aceitar",
        onBotao = onAceito
    )
}
