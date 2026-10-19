package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Tela provisoria para o app navegar de ponta a ponta desde o primeiro dia.
// Quem pegar a task APAGA o uso disto e monta a tela de verdade.
@Composable
fun TelaEmConstrucao(
    titulo: String,
    textoBotao: String,
    onBotao: () -> Unit,
    textoBotaoSecundario: String? = null,
    onBotaoSecundario: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = titulo, style = MaterialTheme.typography.titleLarge)
        Text(text = "Tela em construcao", modifier = Modifier.padding(vertical = 8.dp))
        Button(onClick = onBotao) { Text(textoBotao) }
        if (textoBotaoSecundario != null && onBotaoSecundario != null) {
            Button(onClick = onBotaoSecundario) { Text(textoBotaoSecundario) }
        }
    }
}
