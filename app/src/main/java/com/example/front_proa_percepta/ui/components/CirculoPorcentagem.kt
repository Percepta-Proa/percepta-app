package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun CirculoPorcentagem(
    porcentagem: Int,
    size: Dp = 100.dp,
    tamalhoLinha: Dp = 8.dp,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier.size(size)
    ) {
        CircularProgressIndicator(
            progress = { porcentagem / 100f },
            strokeWidth = tamalhoLinha,
            color = Color(0xFF4CAF50),
            strokeCap = StrokeCap.Round,
            modifier = Modifier.size(size)
        )


    }
}