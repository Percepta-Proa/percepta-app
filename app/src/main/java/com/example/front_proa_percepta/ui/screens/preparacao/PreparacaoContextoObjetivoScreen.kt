
package com.example.front_proa_percepta.ui.screens.preparacao

import android.annotation.SuppressLint
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoDesabilitado
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@Composable
fun PreparacaoContextoObjetivoScreen(
    flow: AnaliseFlowViewModel,
    onNext: () -> Unit,
    onVoltar: () -> Unit,
    preparacaoViewModel: PreparacaoViewModel = viewModel()
) {
    val estado by preparacaoViewModel.uiState.collectAsState()
    val contextoState by preparacaoViewModel.contextoState.collectAsState()
    val objetivoState by preparacaoViewModel.objetivoState.collectAsState()

    val listaObjetivos = when (val o = objetivoState) {
        is ObjetivoUiState.Sucesso -> o.objetivos
        else -> emptyList()
    }

    val opcoesImagem = listaObjetivos.map { it.nome }

    val listaContextos = when (val c = contextoState) {
        is ContextoUiState.Sucesso -> c.contextos
        else -> emptyList()
    }

    var menuContextoAberto by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CorFundo)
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
                tint = CorSubTitulo,
                modifier = Modifier
                    .size(22.dp)
                    .clickable(onClick = onVoltar)
            )

            Text(
                text = "Sua intenção",
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = CorTitulo
            )

        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Como você quer\nse apresentar?",
                fontSize = 24.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )

            Text(
                text = "Não existe uma resposta certa. Escolha o que faz sentido hoje.",
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = CorSubTitulo
            )

            Spacer(modifier = Modifier.height(2.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "IMAGEM DESEJADA",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorSubTitulo
                )

                Text(
                    text = "${estado.imagensSelecionadas.size} de 2 opções",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = CorSubTitulo
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                opcoesImagem.chunked(2).forEach { linha ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        linha.forEach { opcao ->
                            val selecionada = opcao in estado.imagensSelecionadas

                            ChipOpcao(
                                opcao = opcao,
                                selecionada = selecionada,
                                onClick = { preparacaoViewModel.alternarImagem(opcao) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "EM QUAL MOMENTO?",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = CorSubTitulo
            )

            Box {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (contextoState is ContextoUiState.Erro) {
                                preparacaoViewModel.carregarContextos()
                            } else if (contextoState is ContextoUiState.Sucesso) {
                                menuContextoAberto = true
                            }
                        },
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, BordaPercepta)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.WorkOutline,
                                contentDescription = null,
                                tint = VerdePercepta,
                                modifier = Modifier.size(20.dp)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = when (contextoState) {
                                    is ContextoUiState.Carregando -> "Carregando contextos..."
                                    is ContextoUiState.Erro -> "Não foi possível carregar os contextos"
                                    else -> estado.contextoSelecionado ?: "Selecione um contexto"
                                },
                                modifier = Modifier.weight(1f),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (contextoState is ContextoUiState.Erro) CorSubTitulo else CorTitulo
                            )

                            if (contextoState is ContextoUiState.Carregando) {
                                androidx.compose.material3.CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = VerdePercepta
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.ExpandMore,
                                    contentDescription = "Escolher contexto",
                                    tint = CorSubTitulo
                                )
                            }
                        }

                        Text(
                            text = when (contextoState) {
                                is ContextoUiState.Erro -> "Toque para tentar carregar novamente."
                                else -> if (estado.contextoSelecionado == null) {
                                    "Escolha o momento em que você deseja transmitir essa imagem."
                                } else {
                                    "Contexto escolhido para orientar sua análise."
                                }
                            },
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            color = CorSubTitulo
                        )
                    }
                }

                DropdownMenu(
                    expanded = menuContextoAberto,
                    onDismissRequest = { menuContextoAberto = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    listaContextos.forEach { contextoObj ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = contextoObj.nome,
                                    color = CorTitulo,
                                    fontWeight = FontWeight.Medium
                                )
                            },
                            onClick = {
                                preparacaoViewModel.selecionarContexto(contextoObj.nome, contextoObj.id)
                                menuContextoAberto = false
                            }
                        )
                    }
                }
            }

            Text(
                text = "A intenção é sua. O Percepta só ajuda a encontrar caminhos para expressá-la.",
                fontSize = 11.sp,
                lineHeight = 15.sp,
                color = CorSubTitulo
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(FundoRodape)
                .padding(horizontal = 20.dp)
                .padding(top = 12.dp, bottom = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    val objetivoId = listaObjetivos
                        .firstOrNull { it.nome == estado.imagensSelecionadas.firstOrNull() }?.id
                    flow.atualizarFormulario(
                        flow.formulario.value.copy(
                            objetivoId = objetivoId,
                            contextoId = estado.contextoSelecionadoId
                        )
                    )
                    onNext()
                },
                enabled = estado.podeContinuar
                        && listaObjetivos.isNotEmpty()
                        && estado.contextoSelecionadoId != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdePercepta,
                    contentColor = Color.White,
                    disabledContainerColor = FundoDesabilitado,
                    disabledContentColor = Color.White
                )
            ) {
                Text(
                    text = "Continuar",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Você pode mudar de ideia a qualquer momento.",
                fontSize = 11.sp,
                color = CorSubTitulo
            )
        }
    }
}

@Composable
private fun ChipOpcao(
    opcao: String,
    selecionada: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selecionada) FundoSelecao else Color.White,
        animationSpec = tween(durationMillis = 150),
        label = "chipBg"
    )

    val borderColor by animateColorAsState(
        targetValue = if (selecionada) VerdePercepta else BordaPercepta,
        animationSpec = tween(durationMillis = 150),
        label = "chipBorder"
    )

    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        border = BorderStroke(width = 1.5.dp, color = borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = opcao,
                fontSize = 13.sp,
                color = if (selecionada) VerdePercepta else CorTitulo,
                fontWeight = if (selecionada) FontWeight.Bold else FontWeight.Medium
            )

            if (selecionada) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selecionada",
                    tint = VerdePercepta,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview
fun PreparacaoContextoObjetivoScreenPreview() {
    PreparacaoContextoObjetivoScreen(
        flow = AnaliseFlowViewModel(),
        onNext = {},
        onVoltar = {}
    )
}