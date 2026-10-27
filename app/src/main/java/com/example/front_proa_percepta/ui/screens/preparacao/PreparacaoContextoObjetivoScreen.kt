
package com.example.front_proa_percepta.ui.screens.preparacao

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

private val VerdePercepta = Color(0xFF3D916F)
private val FundoPercepta = Color(0xFFE8F5EF)
private val TextoPercepta = Color(0xFF24342D)
private val TextoSecundario = Color(0xFF7C8C84)
private val BordaPercepta = Color(0xFFDDE8E1)
private val FundoRodape = Color(0xFFF9FCFA)

@Composable
fun PreparacaoContextoObjetivoScreen(
    flow: AnaliseFlowViewModel,
    onNext: () -> Unit,
    onVoltar: () -> Unit,
    preparacaoViewModel: PreparacaoViewModel = viewModel()
) {
    val estado by preparacaoViewModel.uiState.collectAsState()

    val opcoesImagem = remember {
        listOf(
            "Confiante",
            "Acessível",
            "Criativa",
            "Autêntica",
            "Elegante",
            "Descontraída"
        )
    }

    val contextos = remember {
        listOf(
            "Apresentação no trabalho",
            "Entrevista de emprego",
            "Encontro social"
        )
    }

    var menuContextoAberto by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White
                    )
                )
     {
        // Cabeçalho
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = TextoSecundario,
                modifier = Modifier
                    .size(20.dp)
                    .clickable(onClick = onVoltar)
            )

            Text(
                text = "Sua intenção",
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = TextoPercepta
            )

            Text(
                text = "1 de 4",
                fontSize = 12.sp,
                color = TextoSecundario
            )
        }

        // Conteúdo principal
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Como você quer\nse apresentar?",
                fontSize = 23.sp,
                lineHeight = 26.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPercepta
            )

            Text(
                text = "Não existe uma resposta certa. Escolha o que faz sentido hoje.",
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Título e contador das opções
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "IMAGEM DESEJADA",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextoSecundario
                )

                Text(
                    text = "${estado.imagensSelecionadas.size} de 2 opções",
                    fontSize = 10.sp,
                    color = TextoSecundario
                )
            }

            // Opções em duas colunas
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                opcoesImagem.chunked(2).forEach { linha ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        linha.forEach { opcao ->
                            val selecionada =
                                opcao in estado.imagensSelecionadas

                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp)
                                    .clickable {
                                        preparacaoViewModel.alternarImagem(opcao)
                                    },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selecionada) {
                                    Color(0xFFE3F2EA)
                                } else {
                                    Color.White
                                },
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (selecionada) {
                                        VerdePercepta
                                    } else {
                                        BordaPercepta
                                    }
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = opcao,
                                        fontSize = 12.sp,
                                        color = if (selecionada) {
                                            VerdePercepta
                                        } else {
                                            TextoPercepta
                                        },
                                        fontWeight = if (selecionada) {
                                            FontWeight.SemiBold
                                        } else {
                                            FontWeight.Normal
                                        }
                                    )

                                    if (selecionada) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Selecionada",
                                            tint = VerdePercepta,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "EM QUAL MOMENTO?",
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = TextoSecundario
            )

            // Cartão de contexto
            Box {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            menuContextoAberto = true
                        },
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, BordaPercepta)
                ) {
                    Column(
                        modifier = Modifier.padding(13.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.WorkOutline,
                                contentDescription = null,
                                tint = TextoSecundario,
                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = estado.contextoSelecionado
                                    ?: "Selecione um contexto",
                                modifier = Modifier.weight(1f),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextoPercepta
                            )

                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Escolher contexto",
                                tint = TextoSecundario
                            )
                        }

                        Text(
                            text = if (estado.contextoSelecionado == null) {
                                "Escolha o momento em que você deseja transmitir essa imagem."
                            } else {
                                "Contexto escolhido para orientar sua análise."
                            },
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = TextoSecundario
                        )
                    }
                }

                DropdownMenu(
                    expanded = menuContextoAberto,
                    onDismissRequest = {
                        menuContextoAberto = false
                    },
                    modifier = Modifier.background(Color.White)
                ) {
                    contextos.forEach { contexto ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = contexto,
                                    color = TextoPercepta
                                )
                            },
                            onClick = {
                                preparacaoViewModel.selecionarContexto(contexto)
                                menuContextoAberto = false
                            }
                        )
                    }
                }
            }

            Text(
                text = "A intenção é sua. O Percepta só ajuda a encontrar caminhos para expressá-la.",
                fontSize = 11.sp,
                lineHeight = 16.sp,
                color = TextoSecundario
            )
        }

        // Rodapé
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(FundoRodape)
                .padding(horizontal = 16.dp)
                .padding(top = 10.dp, bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onNext,
                enabled = estado.podeContinuar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdePercepta,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFFB9D5C8),
                    disabledContentColor = Color.White
                )
            ) {
                Text(
                    text = "Continuar",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                text = "Você pode mudar de ideia a qualquer momento.",
                fontSize = 10.sp,
                color = TextoSecundario
            )
        }
    }
}
