package com.example.front_proa_percepta.ui.screens.missoes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composables.icons.lucide.Check
import com.composables.icons.lucide.ChevronLeft
import com.composables.icons.lucide.Lucide
import com.example.front_proa_percepta.data.model.Missao
import com.example.front_proa_percepta.ui.components.CarregandoTela
import com.example.front_proa_percepta.ui.components.ErroTela
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@Composable
fun MissoesScreen(
    flow: AnaliseFlowViewModel,
    viewModel: MissoesViewModel,
    analiseId: String,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onContinuar: () -> Unit = {},
    onMissaoConcluida: () -> Unit = {}
) {
    val resultado by flow.resultado.collectAsStateWithLifecycle()
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.carregarMissoes(analiseId ?: "", resultado) }

    MissoesContent(
        estado = estado,
        onConcluir = { id ->
            val missaoAntes = (estado as? MissoesUiState.Sucesso)?.missoes?.find { it.id == id }
            viewModel.alternarConclusao(id)
            if (missaoAntes != null && !missaoAntes.concluida) {
                onMissaoConcluida()
            }
        },
        onTentarNovamente = { viewModel.gerar(resultado, forcar = true) },
        onVoltar = onVoltar,
        onContinuar = onContinuar,
        modifier = modifier
    )
}

@Composable
fun MissoesContent(
    estado: MissoesUiState,
    onConcluir: (String) -> Unit,
    onTentarNovamente: () -> Unit,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onContinuar: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        containerColor = CorFundo,
        topBar = { MissoesNav(onVoltar = onVoltar) },
        bottomBar = {
            if (estado is MissoesUiState.Sucesso && estado.missoes.isNotEmpty()) {
                MissoesFooter(estado.missoes, onContinuar)
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when (estado) {
                is MissoesUiState.Carregando -> CarregandoTela()

                is MissoesUiState.Erro -> ErroTela(
                    mensagem = estado.mensagem,
                    onTentarNovamente = onTentarNovamente
                )

                is MissoesUiState.Vazio -> EstadoVazioMissoes()

                is MissoesUiState.Sucesso -> {
                    if (estado.missoes.isEmpty()) {
                        EstadoVazioMissoes()
                    } else {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .padding(horizontal = 24.dp, vertical = 4.dp)
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                "Pequenas missões,\n" + "no seu ritmo.",
                                fontSize = 26.sp,
                                lineHeight = 30.sp,
                                fontWeight = FontWeight.Bold,
                                color = CorTitulo
                            )
                            Text(
                                "Toque na missão para marcar como concluída.",
                                fontSize = 15.sp,
                                color = CorSubTitulo
                            )

                            estado.missoes.forEach { missao ->
                                MissaoCard(
                                    missao = missao,
                                    onConcluir = { onConcluir(missao.id) }
                                )
                            }

                            Text(
                                "Percepções variam com o contexto. Esta leitura é orientativa, não clínica.",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Light
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EstadoVazioMissoes(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Nenhuma missão por aqui ainda",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Faça sua primeira análise para receber missões personalizadas.",
            fontSize = 14.sp,
            color = CorSubTitulo,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun MissaoCard(
    missao: Missao,
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier
) {
    val concluida = missao.concluida
    val forma = RoundedCornerShape(8.dp)

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(if (concluida) FundoSelecao else CardWhite)
            .border(1.dp, if (concluida) VerdePercepta else BordaPercepta, forma)
            .clickable(onClick = onConcluir)
            .padding(12.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(if (concluida) VerdePercepta else CardWhite)
                .border(1.5.dp, if (concluida) VerdePercepta else BordaPercepta, CircleShape)
        ) {
            if (concluida) {
                Icon(
                    imageVector = Lucide.Check,
                    contentDescription = "Missão concluída",
                    modifier = Modifier.size(16.dp),
                    tint = CorFundo
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
            Text(
                missao.titulo,
                fontWeight = FontWeight.SemiBold,
                color = if (concluida) CorSubTitulo else CorTitulo,
                textDecoration = if (concluida) TextDecoration.LineThrough else null
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(BordaPercepta)
            )
            Text(missao.descricao, color = CorSubTitulo, fontSize = 14.sp)
            Text(missao.orientacaoPratica, color = CorTitulo, fontSize = 13.sp)
            if (concluida) {
                Text("Concluída", fontSize = 12.sp, color = VerdePercepta)
            }
        }
    }
}

@Composable
private fun MissoesNav(
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(CorFundo)
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(40.dp)
                .clip(CircleShape)
                .background(CorFundo)
                .clickable { onVoltar() }
        ) {
            Icon(
                imageVector = Lucide.ChevronLeft,
                contentDescription = "Voltar",
                modifier = Modifier.size(18.dp),
                tint = CorTitulo
            )
        }

        Text(
            "Suas missões",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = CorTitulo,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun MissoesFooter(
    missoes: List<Missao>,
    onContinuar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val concluidas = missoes.count { it.concluida }
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxWidth()
            .background(FundoRodape)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(
            "$concluidas de ${missoes.size} concluídas",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = CorTitulo
        )
        LinearProgressIndicator(
            progress = { if (missoes.isEmpty()) 0f else concluidas / missoes.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(CircleShape),
            color = VerdePercepta,
            trackColor = BordaPercepta
        )
        Button(
            onClick = onContinuar,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePercepta,
                contentColor = CorFundo
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Ver minha evolução", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MissoesPreview() {
    MissoesContent(
        estado = MissoesUiState.Sucesso(
            listOf(
                Missao(id = "1", analiseId = "a1", titulo = "Dê espaço aos ombros", descricao = "Perceba onde seus ombros estão.", orientacaoPratica = "Relaxe por 1 minuto.", concluida = true),
                Missao(id = "2", analiseId = "a1", titulo = "Traga um detalhe seu", descricao = "Um toque pessoal aproxima.", orientacaoPratica = "Escolha um acessório.")
            )
        ),
        onConcluir = {},
        onTentarNovamente = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun MissoesCarregandoPreview() {
    MissoesContent(estado = MissoesUiState.Carregando, onConcluir = {}, onTentarNovamente = {})
}
