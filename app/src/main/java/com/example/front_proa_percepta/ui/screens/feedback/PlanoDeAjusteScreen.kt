package com.example.front_proa_percepta.ui.screens.feedback

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaAjuste
import com.example.front_proa_percepta.ui.theme.FundoAjuste
import com.example.front_proa_percepta.ui.theme.TextoAjuste
import com.example.front_proa_percepta.ui.theme.TextoAjusteSecundario
import com.example.front_proa_percepta.ui.theme.VerdeAjuste
import com.example.front_proa_percepta.ui.theme.VerdeAjusteClaro

data class Ajuste(
    val id: Int,
    val titulo: String,
    val descricao: String,
    val categoria: String,
    val duracao: String
)

val ajustes = listOf(
    Ajuste(
        1, "Dê espaço aos ombros",
        "Solte o ar e deixe os ombros descerem, sem forçar.",
        "Postura", "1 min"
    ),
    Ajuste(
        2, "Abra um pouco a postura",
        "Apoie os pés e deixe os braços confortáveis ao lado do corpo.",
        "Postura", "1 min"
    ),
    Ajuste(
        3, "Traga um detalhe seu",
        "Dobre as mangas ou escolha um acessório de que você gosta.",
        "Roupa", "1 min"
    )
)

@Composable
fun PlanoDeAjusteScreen(
    @Suppress("UNUSED_PARAMETER") flow: AnaliseFlowViewModel,
    onVoltar: () -> Unit
) {
    val experimentados: SnapshotStateList<Int> = remember { mutableStateListOf(1) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(VerdeAjusteClaro, FundoAjuste, Color.White)
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Conteúdo rolável
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp)
            ) {
                TopBar(onVoltar = onVoltar)

                Spacer(Modifier.height(24.dp))

                Text(
                    text = "Pequenos ajustes.\nGrandes mudanças.",
                    fontSize = 34.sp,
                    lineHeight = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextoAjuste
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Experimente um por vez e perceba o que combina com a sua intenção.",
                    fontSize = 18.sp,
                    lineHeight = 26.sp,
                    color = TextoAjusteSecundario
                )

                Spacer(Modifier.height(28.dp))

                Text(
                    text = "PARA ESTE MOMENTO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp,
                    color = TextoAjusteSecundario
                )

                Spacer(Modifier.height(10.dp))

                // Card com as opções
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        ajustes.forEachIndexed { index, ajuste ->
                            val marcado = ajuste.id in experimentados
                            AjusteItem(
                                ajuste = ajuste,
                                marcado = marcado,
                                onClick = {
                                    if (marcado) experimentados.remove(ajuste.id)
                                    else experimentados.add(ajuste.id)
                                }
                            )
                            if (index < ajustes.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(start = 48.dp),
                                    color = BordaAjuste
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                // Contador + "No seu tempo"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${experimentados.size} de ${ajustes.size} experimentados",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextoAjuste
                    )
                    Text(
                        text = "No seu tempo",
                        fontSize = 14.sp,
                        color = TextoAjusteSecundario
                    )
                }

                Spacer(Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { experimentados.size / ajustes.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(CircleShape),
                    color = VerdeAjuste,
                    trackColor = BordaAjuste
                )

                Spacer(Modifier.height(24.dp))
            }

            // Rodapé fixo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { onVoltar() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdeAjuste)
                ) {
                    Text(
                        text = "Registrar nova leitura",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }

                TextButton(onClick = { onVoltar() }) {
                    Text(
                        text = "Ver minha evolução",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = VerdeAjuste
                    )
                }
            }
        }
    }
}

@Composable
private fun TopBar(onVoltar: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
            .height(48.dp)
    ) {
        // Botão voltar
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(44.dp)
                .shadow(2.dp, CircleShape)
                .clip(CircleShape)
                .background(Color.White)
                .clickable(onClick = onVoltar),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "‹", fontSize = 26.sp, color = TextoAjuste)
        }

        Text(
            text = "Seus ajustes",
            modifier = Modifier.align(Alignment.Center),
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextoAjuste,
            textAlign = TextAlign.Center
        )

        Text(
            text = "4 de 4",
            modifier = Modifier.align(Alignment.CenterEnd),
            fontSize = 14.sp,
            color = TextoAjusteSecundario
        )
    }
}

@Composable
private fun AjusteItem(
    ajuste: Ajuste,
    marcado: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Círculo de seleção
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .then(
                    if (marcado) Modifier.background(VerdeAjuste)
                    else Modifier
                        .background(Color.White)
                        .border(BorderStroke(1.5.dp, BordaAjuste), CircleShape)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (marcado) {
                Text(text = "✓", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = ajuste.titulo,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextoAjuste
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = ajuste.descricao,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                color = TextoAjusteSecundario
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (marcado) "${ajuste.categoria} · Experimentado"
                else "${ajuste.categoria} · ${ajuste.duracao}",
                fontSize = 13.sp,
                color = if (marcado) VerdeAjuste else TextoAjusteSecundario
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SeusAjustesPreview() {
    MaterialTheme {
        PlanoDeAjusteScreen(
            flow = viewModel(),
            onVoltar = {}
        )
    }
}
