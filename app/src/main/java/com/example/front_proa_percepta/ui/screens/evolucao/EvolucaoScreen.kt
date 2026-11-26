package com.example.front_proa_percepta.ui.screens.evolucao

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.components.CamaleaoLogo
import com.example.front_proa_percepta.ui.components.rememberLightSelectionHaptic
import com.example.front_proa_percepta.ui.components.ThemeToggleButton
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@Composable
fun EvolucaoScreen(
    onVoltar: () -> Unit,
    onToggleTheme: () -> Unit = {}
) {
    EvolucaoContent(
        onVoltar = onVoltar,
        onToggleTheme = onToggleTheme
    )
}

@Composable
fun EvolucaoContent(
    onVoltar: () -> Unit,
    onToggleTheme: () -> Unit = {}
) {
    var periodoSelecionado by remember { mutableStateOf("Semana") }
    val selectionHaptic = rememberLightSelectionHaptic()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CorFundo)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // 1. TÍTULO E HEADER COM MARCA E TOGGLE DE TEMA
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Voltar",
                        tint = CorSubTitulo,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable {
                                selectionHaptic()
                                onVoltar()
                            }
                    )
                    CamaleaoLogo(modifier = Modifier.size(28.dp))
                    Text(
                        text = "PERCEPTA",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = CorTitulo
                    )
                }

                ThemeToggleButton(onToggleTheme = onToggleTheme)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 2. INTRODUÇÃO
            Text(
                text = "Seu caminho, no seu ritmo.",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Cada registro conta uma parte da sua história.",
                fontSize = 14.sp,
                color = CorSubTitulo
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 3. FILTROS DE PERÍODO
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Semana", "Mês", "Tudo").forEach { periodo ->
                    val selecionado = periodo == periodoSelecionado
                    Surface(
                        onClick = {
                            if (!selecionado) {
                                selectionHaptic()
                            }
                            periodoSelecionado = periodo
                        },
                        shape = RoundedCornerShape(20.dp),
                        color = if (selecionado) FundoSelecao else CardWhite,
                        border = BorderStroke(1.dp, if (selecionado) VerdePercepta else BordaPercepta)
                    ) {
                        Text(
                            text = periodo,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            fontSize = 13.sp,
                            fontWeight = if (selecionado) FontWeight.Bold else FontWeight.Medium,
                            color = if (selecionado) VerdePercepta else CorTitulo
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 4. CARTÃO DE PROGRESSO
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                border = BorderStroke(1.dp, BordaPercepta)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        text = "Seu progresso",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CorSubTitulo
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "68%",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = CorTitulo
                    )

                    Text(
                        text = "+120 pontos neste período",
                        fontSize = 13.sp,
                        color = CorSubTitulo
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    LinearProgressIndicator(
                        progress = { 0.68f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = VerdePercepta,
                        trackColor = BordaPercepta
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 5. ÁREA DO GRÁFICO
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                border = BorderStroke(1.dp, BordaPercepta)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Sua constância",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CorTitulo
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(FundoSelecao, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Gráfico de evolução",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = VerdePercepta
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Seg   Ter   Qua   Qui   Sex   Sáb   Dom",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = CorSubTitulo
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // 6. REGISTROS RECENTES
            Text(
                text = "Registros recentes",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )

            Spacer(modifier = Modifier.height(12.dp))

            RegistroEvolucao(
                titulo = "Missão de comunicação",
                descricao = "Hoje • Concluída",
                pontos = "+20 pts"
            )

            RegistroEvolucao(
                titulo = "Organização pessoal",
                descricao = "Ontem • Concluída",
                pontos = "+15 pts"
            )

            RegistroEvolucao(
                titulo = "Autoconhecimento",
                descricao = "Segunda-feira • Concluída",
                pontos = "+30 pts"
            )
        }
    }
}

@Composable
fun RegistroEvolucao(
    titulo: String,
    descricao: String,
    pontos: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, BordaPercepta)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = titulo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CorTitulo
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = descricao,
                    fontSize = 12.sp,
                    color = CorSubTitulo
                )
            }

            Text(
                text = pontos,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = VerdePercepta
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EvolucaoScreenPreview() {
    EvolucaoContent(onVoltar = {})
}