package com.example.front_proa_percepta.ui.screens.evolucao

import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

@Composable
fun EvolucaoScreen(
    flow: AnaliseFlowViewModel,
    onVoltar: () -> Unit
){
    TelaEmConstrucao(
        "Evolucao da analise",
        "Voltar",
        onVoltar
    )
}