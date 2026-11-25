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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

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
    flow: AnaliseFlowViewModel,
    onVerEvolucao: () -> Unit = {},
    onVoltar: () -> Unit
) {
    val experimentados: SnapshotStateList<Int> = remember { mutableStateListOf(1) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CorFundo)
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
                    fontSize = 32.sp,
                    lineHeight = 36.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CorTitulo
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Experimente um por vez e perceba o que combina com a sua intenção.",
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = CorSubTitulo
                )

                Spacer(Modifier.height(24.dp))

                Text(
                    text = "PARA ESTE MOMENTO",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp,
                    color = CorSubTitulo
                )

                Spacer(Modifier.height(10.dp))

                // Card com as opções
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    border = BorderStroke(1.dp, BordaPercepta),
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
                                    color = BordaPercepta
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
                        fontWeight = FontWeight.SemiBold,
                        color = CorTitulo
                    )
                    Text(
                        text = "No seu tempo",
                        fontSize = 13.sp,
                        color = CorSubTitulo
                    )
                }

                Spacer(Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { experimentados.size / ajustes.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = VerdePercepta,
                    trackColor = BordaPercepta
                )

                Spacer(Modifier.height(24.dp))
            }

            // Rodapé fixo adaptado ao tema
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(FundoRodape)
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { onVerEvolucao() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdePercepta,
                        contentColor = CardWhite
                    )
                ) {
                    Text(
                        text = "Ver minha evolução",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = CardWhite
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
                .size(40.dp)
                .clip(CircleShape)
                .background(FundoSelecao)
                .clickable(onClick = onVoltar),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "‹", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = CorTitulo)
        }

        Text(
            text = "Seus ajustes",
            modifier = Modifier.align(Alignment.Center),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = CorTitulo,
            textAlign = TextAlign.Center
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
                    if (marcado) Modifier.background(VerdePercepta)
                    else Modifier
                        .background(CardWhite)
                        .border(BorderStroke(1.5.dp, BordaPercepta), CircleShape)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (marcado) {
                Text(text = "✓", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = CardWhite)
            }
        }

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = ajuste.titulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = CorTitulo
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = ajuste.descricao,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = CorSubTitulo
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (marcado) "${ajuste.categoria} · Experimentado"
                else "${ajuste.categoria} · ${ajuste.duracao}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = if (marcado) VerdePercepta else CorSubTitulo
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SeusAjustesPreview() {
    PlanoDeAjusteScreen(
        flow = viewModel(),
        onVoltar = {}
    )
}
