package com.example.front_proa_percepta.ui.screens.PlanosScreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.VerdePercepta

// Cores da identidade visual Percepta
private val RoxoAcao = Color(0xFF6D4FD8)
private val Lilas = Color(0xFFA78BFA)
private val Lavanda = Color(0xFFEFE9FF)
private val Pessego = Color(0xFFFAA261)

@Composable
fun PlanosScreen(
    onVoltar: () -> Unit,
    onAssinarPremium: () -> Unit,
    onToggleTheme: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CorFundo)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        // Cabeçalho com Voltar + Brand Logo + Theme Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = onVoltar) {
                    Text(
                        text = "← Voltar",
                        color = VerdePercepta,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                com.example.front_proa_percepta.ui.components.CamaleaoLogo(modifier = Modifier.size(26.dp))
                Text(
                    text = "PERCEPTA",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = CorTitulo
                )
            }

            com.example.front_proa_percepta.ui.components.ThemeToggleButton(onToggleTheme = onToggleTheme)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Apresentação
        Text(
            text = "Invista na sua evolução.",
            fontSize = 30.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = CorTitulo
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Desenvolva sua comunicação e descubra " +
                    "novas possibilidades com o Percepta.",
            fontSize = 15.sp,
            lineHeight = 22.sp,
            color = CorSubTitulo
        )

        Spacer(modifier = Modifier.height(28.dp))

        PlanoAtualCard(
            analisesUtilizadas = 2,
            limiteMensal = 3
        )

        Spacer(modifier = Modifier.height(36.dp))

        // Título da seção com detalhe de cor
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(24.dp)
                    .clip(RoundedCornerShape(50))
                    .background(VerdePercepta)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Escolha seu plano",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        PlanoOpcaoCard(
            nome = "Percepta Free",
            preco = "Grátis",
            limite = "3 análises por mês",
            descricao = "Comece a desenvolver sua comunicação.",
            premium = false,
            onClick = {}
        )

        Spacer(modifier = Modifier.height(16.dp))

        PlanoOpcaoCard(
            nome = "Percepta Premium",
            preco = "Em breve",
            limite = "30 análises por mês",
            descricao = "Aprofunde sua evolução com mais oportunidades de prática.",
            premium = true,
            onClick = onAssinarPremium
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun PlanoOpcaoCard(
    nome: String,
    preco: String,
    limite: String,
    descricao: String,
    premium: Boolean,
    onClick: () -> Unit
) {
    val corTexto = if (premium) Color.White else CorTitulo
    val corSecundaria = if (premium) Color.White.copy(alpha = 0.85f) else CorSubTitulo

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (premium) Color.Transparent
            else MaterialTheme.colorScheme.surface
        ),
        border = if (premium) null
        else BorderStroke(1.dp, VerdePercepta.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (premium) 8.dp else 2.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (premium) Modifier.background(
                        Brush.linearGradient(listOf(RoxoAcao, Lilas))
                    ) else Modifier
                )
        ) {
            // Círculo decorativo no Premium
            if (premium) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 40.dp, y = (-40).dp)
                        .size(130.dp)
                        .clip(RoundedCornerShape(65.dp))
                        .background(Color.White.copy(alpha = 0.15f))
                )
            }

            Column(modifier = Modifier.padding(24.dp)) {

                // Linha do nome + selo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = nome,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = corTexto,
                        modifier = Modifier.weight(1f)
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (premium) Pessego else VerdePercepta.copy(alpha = 0.18f))
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = if (premium) "RECOMENDADO" else "ATUAL",
                            fontSize = 10.sp,
                            letterSpacing = 1.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (premium) Color(0xFF1E2938) else VerdePercepta
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = preco,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = corTexto
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Limite em formato de "chip"
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (premium) Color.White.copy(alpha = 0.22f) else Lavanda.copy(alpha = 0.12f)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = limite,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = corTexto
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = descricao,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = corSecundaria
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onClick,
                    enabled = premium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = RoxoAcao,
                        disabledContainerColor = VerdePercepta.copy(alpha = 0.15f),
                        disabledContentColor = VerdePercepta
                    )
                ) {
                    Text(
                        text = if (premium) "Conhecer Premium" else "Plano atual",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}