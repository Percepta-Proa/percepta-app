package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CardEstatisticas(
    porcentagem: Int,
    Title: String,
    Message: String,
    modifier: Modifier = Modifier
){
    Row(
        modifier = Modifier
    ) {
        CirculoPorcentagem(
            porcentagem = porcentagem,
            modifier = Modifier
        )

        Column(
            modifier = Modifier
        ) {
            Text("$Title")
            Text("$Message")
        }

    }
}