package com.example.front_proa_percepta.ui.screens.feedback

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

// Card: Feedback (parte 1)
// Esta tela e quem faz o envio da analise: le flow.formulario, chama
// ApiClient.api.enviarAnalise(...) e, no sucesso, faz flow.guardarResultado(...) e onConcluido().
// Estados: Carregando, Sucesso, Erro. Bloquear o botao de voltar enquanto carrega.
@Composable
fun ProcessamentoScreen(
    flow: AnaliseFlowViewModel,
    onConcluido: () -> Unit,
    onVoltar: () -> Unit
) {
    TelaEmConstrucao(
        titulo = "Processando analise",
        textoBotao = "Simular resultado",
        onBotao = onConcluido,
        textoBotaoSecundario = "Voltar",
        onBotaoSecundario = onVoltar
    )
}
