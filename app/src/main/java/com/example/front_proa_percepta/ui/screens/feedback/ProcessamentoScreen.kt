package com.example.front_proa_percepta.ui.screens.feedback

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.components.CarregandoTela
import com.example.front_proa_percepta.ui.components.ErroTela
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

@Composable
fun ProcessamentoScreen(
    flow: AnaliseFlowViewModel,
    onConcluido: () -> Unit,
    onVoltar: () -> Unit = {},
    viewModel: ProcessamentoViewModel = viewModel()
) {
    val estado by viewModel.estado.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.iniciar(flow.formulario.value, flow.fotoParaEnvio())
    }

    LaunchedEffect(estado) {
        val sucesso = estado as? ProcessamentoUiState.Sucesso ?: return@LaunchedEffect
        flow.guardarResultado(sucesso.resultado)
        // Já foi analisada: a foto não é mais necessária em lugar nenhum.
        flow.descartarFoto()
        onConcluido()
    }

    // Bloqueia o botão de voltar enquanto a análise está no ar
    BackHandler(enabled = estado is ProcessamentoUiState.Enviando) { }

    when (val e = estado) {
        is ProcessamentoUiState.Enviando,
        is ProcessamentoUiState.Sucesso -> CarregandoTela()

        is ProcessamentoUiState.Erro -> Box(modifier = Modifier.fillMaxSize()) {
            ErroTela(
                mensagem = e.mensagem,
                onTentarNovamente = {
                    viewModel.tentarNovamente(flow.formulario.value, flow.fotoParaEnvio())
                }
            )
            TextButton(
                onClick = onVoltar,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp)
            ) {
                Text("Voltar")
            }
        }
    }
}