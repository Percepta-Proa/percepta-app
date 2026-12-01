package com.example.front_proa_percepta.ui.screens.evolucao

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.ui.components.CamaleaoLogo
import com.example.front_proa_percepta.ui.components.CarregandoTela
import com.example.front_proa_percepta.ui.components.ErroTela
import com.example.front_proa_percepta.ui.components.rememberLightSelectionHaptic
import com.example.front_proa_percepta.ui.components.ThemeToggleButton
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@Composable
fun EvolucaoScreen(
    flow: AnaliseFlowViewModel? = null,
    onVoltar: () -> Unit,
    onNavegarResultado: (String) -> Unit = {},
    onNavegarMissoes: (String) -> Unit = {},
    onToggleTheme: () -> Unit = {},
    viewModel: EvolucaoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val resultadoAtivo by flow?.resultado?.collectAsStateWithLifecycle() ?: remember { mutableStateOf(null) }

    LaunchedEffect(resultadoAtivo) {
        viewModel.carregarAnalises(resultadoAtivo)
    }

    EvolucaoContent(
        uiState = uiState,
        onVoltar = onVoltar,
        onNavegarResultado = onNavegarResultado,
        onNavegarMissoes = onNavegarMissoes,
        onTentarNovamente = { viewModel.carregarAnalises(resultadoAtivo) },
        onToggleTheme = onToggleTheme
    )
}

@Composable
fun EvolucaoContent(
    uiState: EvolucaoUiState,
    onVoltar: () -> Unit,
    onNavegarResultado: (String) -> Unit = {},
    onNavegarMissoes: (String) -> Unit = {},
    onTentarNovamente: () -> Unit = {},
    onToggleTheme: () -> Unit = {}
) {
    var periodoSelecionado by remember { mutableStateOf("Tudo") }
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
                        text = "EVOLUÇÃO",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = CorTitulo
                    )
                }

                ThemeToggleButton(onToggleTheme = onToggleTheme)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Histórico de Análises",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Acompanhe seus registros e revise orientações passadas.",
                fontSize = 14.sp,
                color = CorSubTitulo
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Tudo", "Semana", "Mês").forEach { periodo ->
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

            when (uiState) {
                is EvolucaoUiState.Carregando -> CarregandoTela()

                is EvolucaoUiState.Erro -> ErroTela(
                    mensagem = uiState.mensagem,
                    onTentarNovamente = onTentarNovamente
                )

                is EvolucaoUiState.Vazio -> Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Você ainda não possui histórico de análises.",
                        fontSize = 15.sp,
                        color = CorSubTitulo,
                        textAlign = TextAlign.Center
                    )
                }

                is EvolucaoUiState.Sucesso -> {
                    val analises = uiState.analises
                    if (analises.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Nenhuma análise encontrada para este período.",
                                fontSize = 15.sp,
                                color = CorSubTitulo,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        analises.forEachIndexed { index, analise ->
                            ItemAnaliseHistorico(
                                analise = analise,
                                index = index,
                                onVerResultado = { onNavegarResultado(analise.id) },
                                onVerMissoes = { onNavegarMissoes(analise.id) }
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ItemAnaliseHistorico(
    analise: ResultadoAnalise,
    index: Int,
    onVerResultado: () -> Unit,
    onVerMissoes: () -> Unit
) {
    val compatibilidade = analise.compatibilidadeContextoAlvo ?: 80
    val estadoNome = analise.estadoPrincipal?.name?.lowercase()?.replaceFirstChar { it.uppercase() } ?: "Análise ${index + 1}"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, BordaPercepta)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Foco: $estadoNome",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CorTitulo
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = analise.interpretacaoContextual ?: "Registro de presença e postura",
                        fontSize = 13.sp,
                        color = CorSubTitulo,
                        maxLines = 2
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = FundoSelecao
                ) {
                    Text(
                        text = "$compatibilidade%",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = VerdePercepta
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                /*
                OutlinedButton(
                    onClick = onVerResultado,
                    modifier = Modifier.weight(1f).height(44.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, BordaPercepta)
                ) {
                    Text("Ver Resultado", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = CorTitulo)
                }
                */

                Button(
                    onClick = onVerMissoes,
                    modifier = Modifier.fillMaxWidth().height(44.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePercepta)
                ) {
                    Text("Ver Missões", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EvolucaoScreenPreview() {
    EvolucaoContent(
        uiState = EvolucaoUiState.Sucesso(emptyList()),
        onVoltar = {}
    )
}
