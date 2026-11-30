package com.example.front_proa_percepta.ui.screens.PlanosScreen

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.*

// Cores da identidade visual Percepta
private val VerdePastel = Color(0xFF7FD1B9)
private val Menta = Color(0xFFB5E8D8)

@Composable
fun PlanoAtualCard(
    analisesUtilizadas: Int,
    limiteMensal: Int
) {
    val progresso = if (limiteMensal > 0) {
        (analisesUtilizadas.toFloat() / limiteMensal).coerceIn(0f, 1f)
    } else {
        0f
    }
    val restantes = (limiteMensal - analisesUtilizadas).coerceAtLeast(0)

    // Anima a barra de progresso ao abrir a tela
    var iniciar by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { iniciar = true }
    val progressoAnimado by animateFloatAsState(
        targetValue = if (iniciar) progresso else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "progressoPlano"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(VerdePercepta, VerdePastel, Menta)
                    )
                )
        ) {
            // Círculos decorativos suaves ao fundo
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 40.dp, y = (-40).dp)
                    .size(140.dp)
                    .clip(RoundedCornerShape(70.dp))
                    .background(Color.White.copy(alpha = 0.18f))
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = (-30).dp, y = 30.dp)
                    .size(100.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(Color.White.copy(alpha = 0.12f))
            )

            Column(modifier = Modifier.padding(24.dp)) {

                // Selo "Seu plano atual"
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(CorFundo.copy(alpha = 0.14f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "SEU PLANO ATUAL",
                        color = CorFundo,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Percepta Free",
                    color = CorFundo,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Análises de IA utilizadas",
                            color = CorFundo.copy(alpha = 0.8f),
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "$analisesUtilizadas",
                                color = CorFundo,
                                fontSize = 40.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = " de $limiteMensal",
                                color = CorFundo.copy(alpha = 0.8f),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(bottom = 7.dp)
                            )
                        }
                    }

                    // Contador de restantes
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.35f))
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = if (restantes == 1) "Resta 1" else "Restam $restantes",
                            color = CorFundo,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Barra de progresso
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50))
                        .background(CorFundo.copy(alpha = 0.18f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progressoAnimado)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(50))
                            .background(CorFundo)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${(progresso * 100).toInt()}% do limite utilizado",
                    color = CorFundo.copy(alpha = 0.85f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}