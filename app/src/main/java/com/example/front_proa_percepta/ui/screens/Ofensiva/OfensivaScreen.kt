package com.example.front_proa_percepta.ui.screens.ofensiva

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composables.icons.lucide.Check
import com.composables.icons.lucide.ChevronLeft
import com.composables.icons.lucide.Flame
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Trophy
import com.example.front_proa_percepta.ui.components.Card
import com.example.front_proa_percepta.ui.components.CarregandoTela
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

// Card: Front - guardar e exibir a ofensiva.
// Modelo visual: MissoesScreen / ResultadoScreen (Scaffold, topo com voltar, cards com borda, rodape com botao).
@Composable
fun OfensivaScreen(
    viewModel: OfensivaViewModel,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onContinuar: () -> Unit = {},
    onToggleTheme: () -> Unit = {}
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    OfensivaContent(
        estado = estado,
        onVoltar = onVoltar,
        onContinuar = onContinuar,
        onToggleTheme = onToggleTheme,
        modifier = modifier
    )
}

@Composable
fun OfensivaContent(
    estado: OfensivaUiState,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onContinuar: () -> Unit = {},
    onToggleTheme: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        containerColor = CorFundo,
        topBar = { OfensivaNav(onVoltar = onVoltar, onToggleTheme = onToggleTheme) },
        bottomBar = { OfensivaFooter(onContinuar = onContinuar) }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when (estado) {
                is OfensivaUiState.Carregando -> CarregandoTela()

                is OfensivaUiState.Sucesso -> Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .padding(horizontal = 24.dp, vertical = 8.dp)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        if (estado.atual > 0) "Você está\nem ofensiva." else "Comece sua\nofensiva hoje.",
                        fontSize = 30.sp,
                        lineHeight = 34.sp,
                        fontWeight = FontWeight.Bold,
                        color = CorTitulo
                    )
                    Text(
                        mensagemDeApoio(estado),
                        fontSize = 15.sp,
                        color = CorSubTitulo
                    )

                    OfensivaAtualCard(estado)
                    SemanaCard(estado.semana)

                    Card(
                        Label = "Maior sequência",
                        Icone = {
                            Icon(
                                imageVector = Lucide.Trophy,
                                contentDescription = "Maior sequência",
                                modifier = Modifier.size(15.dp),
                                tint = CorTitulo
                            )
                        },
                        Title = textoDias(estado.maior),
                        Message = if (estado.maior > 0) "Seu recorde até agora. Cada dia conta."
                        else "Conclua uma missão para registrar seu primeiro dia."
                    )

                    Text(
                        "A ofensiva conta os dias em que você concluiu ao menos uma missão.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light
                    )
                }
            }
        }
    }
}

private fun mensagemDeApoio(estado: OfensivaUiState.Sucesso): String = when {
    estado.concluidoHoje -> "Missão de hoje concluída. Até amanhã!"
    estado.atual > 0 -> "Conclua uma missão hoje para manter a sequência."
    estado.maior > 0 -> "Recomeçar também faz parte. Uma missão hoje já inicia outra sequência."
    else -> "Conclua uma missão para acender sua primeira chama."
}

private fun textoDias(dias: Int) = if (dias == 1) "1 dia" else "$dias dias"

// Cartao principal: chama + numero grande. Mesmo visual de borda/cantos do Card compartilhado.
@Composable
private fun OfensivaAtualCard(
    estado: OfensivaUiState.Sucesso,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(8.dp)
    val ativa = estado.atual > 0

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(CardWhite)
            .border(1.dp, if (estado.concluidoHoje) VerdePercepta else BordaPercepta, forma)
            .padding(18.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(if (ativa) FundoSelecao else FundoRodape)
                .border(1.5.dp, if (ativa) VerdePercepta else BordaPercepta, CircleShape)
        ) {
            Icon(
                imageVector = Lucide.Flame,
                contentDescription = "Ofensiva",
                modifier = Modifier.size(30.dp),
                tint = if (ativa) VerdePercepta else CorSubTitulo
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                "${estado.atual}",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )
            Text(
                if (estado.atual == 1) "dia seguido" else "dias seguidos",
                color = CorSubTitulo
            )
        }
    }
}

// Faixa Seg-Dom. Dia concluido: bolinha verde com check (igual a bolinha das missoes). Hoje: borda verde.
@Composable
private fun SemanaCard(
    semana: List<DiaDaSemana>,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(8.dp)

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(CardWhite)
            .border(1.dp, BordaPercepta, forma)
            .padding(16.dp)
    ) {
        Text("Esta semana", color = CorSubTitulo)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(BordaPercepta)
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            semana.forEach { dia -> DiaBolinha(dia) }
        }
    }
}

@Composable
private fun DiaBolinha(dia: DiaDaSemana) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            dia.letra,
            fontSize = 12.sp,
            fontWeight = if (dia.hoje) FontWeight.SemiBold else FontWeight.Normal,
            color = if (dia.hoje) CorTitulo else CorSubTitulo
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(if (dia.concluido) VerdePercepta else CardWhite)
                .border(
                    1.5.dp,
                    if (dia.concluido || dia.hoje) VerdePercepta else BordaPercepta,
                    CircleShape
                )
        ) {
            if (dia.concluido) {
                Icon(
                    imageVector = Lucide.Check,
                    contentDescription = "Dia concluído",
                    modifier = Modifier.size(16.dp),
                    tint = CorFundo
                )
            }
        }
    }
}

@Composable
private fun OfensivaNav(
    onVoltar: () -> Unit,
    onToggleTheme: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(CorFundo)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(FundoSelecao)
                    .clickable { onVoltar() }
            ) {
                Icon(
                    imageVector = Lucide.ChevronLeft,
                    contentDescription = "Voltar",
                    modifier = Modifier.size(18.dp),
                    tint = CorTitulo
                )
            }
            com.example.front_proa_percepta.ui.components.CamaleaoLogo(modifier = Modifier.size(26.dp))
            Text(
                "PERCEPTA",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = CorTitulo
            )
        }

        com.example.front_proa_percepta.ui.components.ThemeToggleButton(onToggleTheme = onToggleTheme)
    }
}

@Composable
private fun OfensivaFooter(
    onContinuar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(FundoRodape)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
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
private fun OfensivaAtivaPreview() {
    OfensivaContent(
        estado = OfensivaUiState.Sucesso(
            atual = 3,
            maior = 5,
            concluidoHoje = true,
            semana = listOf(
                DiaDaSemana("S", concluido = false, hoje = false),
                DiaDaSemana("T", concluido = true, hoje = false),
                DiaDaSemana("Q", concluido = true, hoje = false),
                DiaDaSemana("Q", concluido = true, hoje = true),
                DiaDaSemana("S", concluido = false, hoje = false),
                DiaDaSemana("S", concluido = false, hoje = false),
                DiaDaSemana("D", concluido = false, hoje = false)
            )
        )
    )
}

@Preview(showBackground = true)
@Composable
private fun OfensivaZeradaPreview() {
    OfensivaContent(
        estado = OfensivaUiState.Sucesso(
            atual = 0,
            maior = 4,
            concluidoHoje = false,
            semana = listOf("S", "T", "Q", "Q", "S", "S", "D").map { DiaDaSemana(it, false, false) }
        )
    )
}
