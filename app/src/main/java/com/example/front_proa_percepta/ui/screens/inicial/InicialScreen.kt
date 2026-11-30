package com.example.front_proa_percepta.ui.screens.inicial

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composables.icons.lucide.Briefcase
import com.composables.icons.lucide.ChevronRight
import com.composables.icons.lucide.Flame
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.TrendingUp
import com.example.front_proa_percepta.ui.components.CamaleaoLogo
import com.example.front_proa_percepta.ui.components.rememberLightSelectionHaptic
import com.example.front_proa_percepta.ui.components.ThemeToggleButton
import com.example.front_proa_percepta.ui.screens.ofensiva.DiaDaSemana
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaUiState
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@Composable
fun InicialScreen(
    ofensivaViewModel: OfensivaViewModel = viewModel(),
    onNavegarOfensiva: () -> Unit = {},
    onNavegarEvolucao: () -> Unit = {},
    onTrocarSituacao: () -> Unit = {},
    onCapturarMomento: () -> Unit = {},
    onNavegarPlanos: () -> Unit = {},
    onToggleTheme: () -> Unit = {}
)  {
    val ofensivaState by ofensivaViewModel.uiState.collectAsStateWithLifecycle()
    val selectionHaptic = rememberLightSelectionHaptic()

    InicialContent(
        ofensivaState = ofensivaState,
        onNavegarOfensiva = {
            selectionHaptic()
            onNavegarOfensiva()
        },
        onNavegarEvolucao = {
            selectionHaptic()
            onNavegarEvolucao()
        },
        onTrocarSituacao = {
            selectionHaptic()
            onTrocarSituacao()
        },
        onCapturarMomento = {
            selectionHaptic()
            onCapturarMomento()
        },
        onNavegarPlanos = {
            selectionHaptic()
            onNavegarPlanos()
        },
        onToggleTheme = {
            selectionHaptic()
            onToggleTheme()
        }
    )
}

@Composable
fun InicialContent(
    ofensivaState: OfensivaUiState,
    onNavegarOfensiva: () -> Unit = {},
    onNavegarEvolucao: () -> Unit = {},
    onTrocarSituacao: () -> Unit = {},
    onCapturarMomento: () -> Unit = {},
    onNavegarPlanos: () -> Unit = {},
    onToggleTheme: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CorFundo)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Top Header: Logo Brand + PERCEPTA + Theme Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CamaleaoLogo(modifier = Modifier.size(32.dp))
                    Text(
                        text = "PERCEPTA",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp,
                        color = CorTitulo
                    )
                }

                ThemeToggleButton(onToggleTheme = onToggleTheme)
            }

            // Header: Saudação
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Olá, Marcos.",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = CorTitulo
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Seja percebido, Seja você",
                        fontSize = 15.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = CorSubTitulo
                    )
                }
            }

            CardIntencao(onTrocarSituacao = onTrocarSituacao)

            MiniStreakCard(
                ofensivaState = ofensivaState,
                onClick = onNavegarOfensiva
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Testar · Observar · Escolher",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CorSubTitulo,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Pequenos ajustes. Sempre no seu ritmo.",
                    fontSize = 13.sp,
                    color = CorSubTitulo,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(4.dp))

                // Card de Evolução
                CardEvolucaoAtalho(onClick = onNavegarEvolucao)

                Button(
                    onClick = onNavegarPlanos,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdePercepta,
                        contentColor = CardWhite
                    )
                ) {
                    Text("Conhecer planos", color = CardWhite)
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Button(
                    onClick = onCapturarMomento,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdePercepta,
                        contentColor = CardWhite
                    )
                ) {
                    Text(
                        text = "Capturar meu momento",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = CardWhite
                    )
                }

                Text(
                    text = "Uma leitura gentil, sem julgamentos.",
                    fontSize = 13.sp,
                    color = CorSubTitulo,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun CardIntencao(
    onTrocarSituacao: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(16.dp)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(CardWhite)
            .border(1.dp, BordaPercepta, forma)
            .padding(18.dp)
    ) {
        Text(
            text = "SUA INTENÇÃO HOJE",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            color = CorSubTitulo
        )

        Text(
            text = "Confiante e acessível",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )

        Text(
            text = "Não é sobre mudar quem você é.",
            fontSize = 14.sp,
            color = CorSubTitulo
        )

        Spacer(Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(BordaPercepta)
        )
        Spacer(Modifier.height(4.dp))

        Text(
            text = "PARA ESTE MOMENTO",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            color = CorSubTitulo
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Lucide.Briefcase,
                contentDescription = null,
                tint = VerdePercepta,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Apresentação no trabalho",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = CorTitulo
            )
        }

        Spacer(Modifier.height(2.dp))

        Text(
            text = "Trocar situação",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = VerdePercepta,
            modifier = Modifier.clickable(onClick = onTrocarSituacao)
        )
    }
}

@Composable
private fun MiniStreakCard(
    ofensivaState: OfensivaUiState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(16.dp)

    val (atual, maior, semana) = when (ofensivaState) {
        is OfensivaUiState.Sucesso -> Triple(ofensivaState.atual, ofensivaState.maior, ofensivaState.semana)
        else -> Triple(0, 0, emptyList())
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(CardWhite)
            .border(1.dp, BordaPercepta, forma)
            .clickable(onClick = onClick)
            .padding(18.dp)
    ) {
        // Cabeçalho do Mini-Streak Card
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Lucide.Flame,
                    contentDescription = "Ofensiva",
                    tint = if (atual > 0) VerdePercepta else CorSubTitulo,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Sequência atual",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CorSubTitulo
                )
            }

            Icon(
                imageVector = Lucide.ChevronRight,
                contentDescription = "Ver ofensiva completa",
                tint = CorSubTitulo,
                modifier = Modifier.size(18.dp)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(if (atual > 0) FundoSelecao else FundoRodape)
                    .border(1.5.dp, if (atual > 0) VerdePercepta else BordaPercepta, CircleShape)
            ) {
                Text(
                    text = "$atual",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (atual > 0) VerdePercepta else CorSubTitulo
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = if (atual == 1) "1 dia seguido" else "$atual dias seguidos",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo
                )
                Text(
                    text = "Recorde: $maior ${if (maior == 1) "dia" else "dias"}",
                    fontSize = 13.sp,
                    color = CorSubTitulo
                )
            }
        }

        if (semana.isNotEmpty()) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                semana.forEach { dia ->
                    DiaDot(dia = dia)
                }
            }
        } else {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf("D", "S", "T", "Q", "Q", "S", "S").forEach { label ->
                    Text(text = label, color = CorSubTitulo, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun DiaDot(dia: DiaDaSemana) {
    val forma = CircleShape
    val corFundoDot = when {
        dia.concluido -> VerdePercepta
        dia.hoje -> FundoSelecao
        else -> FundoRodape
    }
    val corBordaDot = when {
        dia.concluido -> VerdePercepta
        dia.hoje -> VerdePercepta
        else -> BordaPercepta
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = dia.letra,
            fontSize = 11.sp,
            fontWeight = if (dia.hoje) FontWeight.Bold else FontWeight.Normal,
            color = if (dia.hoje) VerdePercepta else CorSubTitulo
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(forma)
                .background(corFundoDot)
                .border(1.dp, corBordaDot, forma)
        ) {
            if (dia.concluido) {
                Text(
                    text = "✓",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = CardWhite
                )
            }
        }
    }
}

@Composable
private fun CardEvolucaoAtalho(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(16.dp)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(CardWhite)
            .border(1.dp, BordaPercepta, forma)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(FundoSelecao)
            ) {
                Icon(
                    imageVector = Lucide.TrendingUp,
                    contentDescription = null,
                    tint = VerdePercepta,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = "Sua Evolução",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo
                )
                Text(
                    text = "Acompanhe seus progressos",
                    fontSize = 12.sp,
                    color = CorSubTitulo
                )
            }
        }

        Icon(
            imageVector = Lucide.ChevronRight,
            contentDescription = "Ver evolução",
            tint = CorSubTitulo,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun InicialScreenPreview() {
    InicialContent(
        ofensivaState = OfensivaUiState.Sucesso(atual = 3, maior = 7, concluidoHoje = true, semana = emptyList())
    )
}