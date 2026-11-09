package com.example.front_proa_percepta.ui.screens.feedback

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

// Card: Feedback (parte 1)
// Esta tela e quem faz o envio da analise: le flow.formulario, chama
// ApiClient.api.enviarAnalise(...) e, no sucesso, faz flow.guardarResultado(...) e onConcluido().
// Estados: Carregando, Sucesso, Erro. Bloquear o botao de voltar enquanto carrega.
@Composable
fun ProcessamentoScreen(
    flow: AnaliseFlowViewModel,
    onConcluido: () -> Unit,
) {
    LaunchedEffect(Unit) {
        delay(1500.milliseconds)
        onConcluido()
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Text(text = "Processando...")
    }
}
