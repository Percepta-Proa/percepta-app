package com.example.front_proa_percepta.ui.screens.evolucao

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.data.model.NavBarItem
import com.example.front_proa_percepta.ui.components.NavBar
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel


// TELA

@Composable
fun EvolucaoScreen(
    onVoltar: () -> Unit
) {
    EvolucaoContent(onVoltar = onVoltar)
}
    @Composable
    fun EvolucaoContent(
        onVoltar: () -> Unit
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8F6))
        ) {


            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {

                // 1. TÍTULO

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "‹",
                        fontSize = 30.sp,
                        color = Color(0xFF9C27B0),
                        modifier = Modifier.clickable { onVoltar() }
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Evolução",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF173D32)
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))


                // 2. INTRODUÇÃO

                Text(
                    text = "Seu caminho, no seu ritmo.",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF173D32)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Cada registro conta uma parte da sua história.",
                    fontSize = 14.sp,
                    color = Color(0xFF65766E)
                )

                Spacer(modifier = Modifier.height(22.dp))


                // 3. FILTROS

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    listOf("Semana", "Mês", "Tudo").forEach { periodo ->

                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (periodo == "Semana")
                                Color(0xFFDCEFE5)
                            else
                                Color.White
                        ) {

                            Text(
                                text = periodo,
                                modifier = Modifier.padding(
                                    horizontal = 16.dp,
                                    vertical = 10.dp
                                ),
                                fontSize = 13.sp,
                                color = Color(0xFF673AB7)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))


                // 4. CARTÃO DE PROGRESSO

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text = "Seu progresso",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "68%",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF000000)
                        )

                        Text(
                            text = "+120 pontos neste período",
                            fontSize = 13.sp,
                            color = Color(0xFF65766E)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        LinearProgressIndicator(
                            progress = { 0.68f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp),
                            color = Color(0xFF6D4FD8),
                            trackColor = Color(0xFFE4EAE6)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))


                // 5. ÁREA DO GRÁFICO

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Sua constância",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .background(
                                    Color(0xFFF2F7F3),
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "Gráfico de evolução",
                                fontSize = 13.sp,
                                color = Color(0xFF65766E)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Seg Ter Qua Qui Sex Sáb Dom",
                            fontSize = 11.sp,
                            color = Color(0xFF65766E)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))


                // 6. REGISTROS RECENTES

                Text(
                    text = "Registros recentes",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF673AB7)
                )

                Spacer(modifier = Modifier.height(12.dp))


                // Primeiro registro

                RegistroEvolucao(
                    titulo = "Missão de comunicação",
                    descricao = "Hoje • Concluída",
                    pontos = "+20 pts"
                )

                // Segundo registro

                RegistroEvolucao(
                    titulo = "Organização pessoal",
                    descricao = "Ontem • Concluída",
                    pontos = "+15 pts"
                )

                // Terceiro registro

                RegistroEvolucao(
                    titulo = "Autoconhecimento",
                    descricao = "Segunda-feira • Concluída",
                    pontos = "+30 pts"
                )
            }
        }
    }


// 8. COMPONENTE DOS REGISTROS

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
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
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
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF000000)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = descricao,
                        fontSize = 12.sp,
                        color = Color(0xFF65766E)
                    )
                }

                Text(
                    text = pontos,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6D4FD8)
                )
            }
        }
    }


// 9. PREVIEW

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun EvolucaoScreenPreview() {
        EvolucaoContent(onVoltar = {})
    }