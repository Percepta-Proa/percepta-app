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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel

private val VerdePercepta = Color(0xFF3D916F)
private val FundoPercepta = Color(0xFFE8F5EF)
private val TextoPercepta = Color(0xFF24342D)
private val TextoSecundario = Color(0xFF7C8C84)
private val BordaPercepta = Color(0xFFDDE8E1)

@Composable
fun PreparacaoScreen(
    flow: AnaliseFlowViewModel,
    onEnviar: () -> Unit
) {
    val opcoesImagem = listOf(
        "Confiante",
        "Acessível",
        "Criativa",
        "Autêntica",
        "Elegante",
        "Descontraída"
    )

    val contextos = listOf(
        "Apresentação no trabalho",
        "Entrevista de emprego",
        "Encontro social"
    )

    val imagensSelecionadas = remember {
        mutableStateListOf<String>()
    }

    var contextoSelecionado by remember {
        mutableStateOf<String?>(null)
    }

    var menuContextoAberto by remember {
        mutableStateOf(false)
    }

    val podeContinuar =
        imagensSelecionadas.isNotEmpty() &&
                contextoSelecionado != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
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
                tint = TextoSecundario
            )

            Text(
                text = "Sua intenção",
                modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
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
                fontSize = 27.sp,
                lineHeight = 30.sp,
                fontWeight = FontWeight.Bold,
                color = TextoPercepta
            )

            Text(
                text = "Não existe uma resposta certa. Escolha o que faz sentido hoje.",
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Título e contador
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
                    text = "${imagensSelecionadas.size} de 2 opções",
                    fontSize = 10.sp,
                    color = TextoSecundario
                )
            }

            // Grade de opções: duas colunas
            Column(
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                opcoesImagem.chunked(2).forEach { linha ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        linha.forEach { opcao ->
                            val selecionada =
                                opcao in imagensSelecionadas

                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(42.dp)
                                    .clickable {
                                        if (selecionada) {
                                            imagensSelecionadas.remove(opcao)
                                        } else if (
                                            imagensSelecionadas.size < 2
                                        ) {
                                            imagensSelecionadas.add(opcao)
                                        }
                                    },
                                shape = RoundedCornerShape(13.dp),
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
                                    horizontalArrangement =
                                        Arrangement.SpaceBetween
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
                                            imageVector =
                                                Icons.Default.CheckCircle,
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

            // Seletor de contexto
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
                                text = contextoSelecionado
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
                            text = "Vou conhecer uma equipe nova e quero transmitir presença e abertura.",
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
                                Text(contexto)
                            },
                            onClick = {
                                contextoSelecionado = contexto
                                menuContextoAberto = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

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
                .background(Color(0xFFF9FCFA))
                .padding(horizontal = 16.dp)
                .padding(top = 10.dp, bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = onEnviar,
                enabled = podeContinuar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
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
