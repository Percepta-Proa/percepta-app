package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.VerdePorcentagem
import com.example.front_proa_percepta.ui.theme.CorTitulo

@Composable
fun CirculoPorcentagem(
    porcentagem: Int,
    size: Dp = 100.dp,
    tamalhoLinha: Dp = 8.dp,
    modifier: Modifier = Modifier
){
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(size)
    ) {
        CircularProgressIndicator(
            progress = { porcentagem / 100f },
            strokeWidth = tamalhoLinha,
            color = VerdePorcentagem,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.size(size)
        )

        Text(
            "$porcentagem%",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )
    }
}

@Preview
@Composable
fun CirculoPorcentagemPreview(){
    CirculoPorcentagem(
        porcentagem = 75
    )
}