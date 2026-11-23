package com.example.front_proa_percepta.ui.screens.feedback

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.ChevronLeft
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.PersonStanding
import com.composables.icons.lucide.Shirt
import com.example.front_proa_percepta.ui.components.Card
import com.example.front_proa_percepta.ui.components.CardEstatisticas
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.VerdePercepta


@Composable
fun ResultadoScreen(
    flow: AnaliseFlowViewModel,
    onReavaliar: () -> Unit,
    onComparar: () -> Unit,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onVerAjustes: () -> Unit = {},
    onVerMissoes: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        containerColor = CorFundo,
        topBar = { ResultadoNav(onVoltar = onVoltar) },
        bottomBar = { ResultadoFooter(onVerAjustes = onVerAjustes, onVerMissoes = onVerMissoes) }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(CorFundo)
        ) {
            Text(
                "Sua intenção,\n" + "mais presente.",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )
            Text(
                "Confiante e acessível · Trabalho",
                fontSize = 17.sp,
                color = CorSubTitulo
            ) //dado estatico por hora.

            CardEstatisticas(
                porcentagem = 78,
                Title = "Alinhamento com sua intenção",
                Message = "Uma referência do momento, não uma nota sobre você."
            )

            Card(
                Label = "Roupa",
                Icone = {
                    Icon(
                        imageVector = Lucide.Shirt,
                        contentDescription = "Roupa",
                        modifier = Modifier.size(15.dp)
                    )
                },
                Title = "Organização e clareza",
                Message = "O caimento e os tons neutros trazem clareza. Um detalhe pessoal pode aproximar."
            )

            Card(
                Label = "Postura",
                Icone = {
                    Icon(
                        imageVector = Lucide.PersonStanding,
                        contentDescription = "Postura",
                        modifier = Modifier.size(15.dp),
                        tint = CorTitulo
                    )
                },
                Title = "Presença com leve reserva",
                Message = "Seu olhar está à frente. Relaxar os ombros pode deixar a expressão mais aberta."
            )

            Text(
                "Percepções variam com o contexto. Esta leitura é orientativa, não clínica.",
                fontSize = 12.sp,
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Composable
fun ResultadoNav(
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
                .size(32.dp)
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
            "Sua leitura",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = CorTitulo,
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            "3 de 4",
            fontSize = 12.sp,
            color = CorSubTitulo,
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

@Composable
fun ResultadoFooter(
    onVerAjustes: () -> Unit,
    onVerMissoes: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxWidth()
            .background(FundoRodape)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Button(
            onClick = onVerAjustes,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePercepta,
                contentColor = CorFundo
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Ver meus ajustes", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
        Text(
            "Ver minhas missões",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = VerdePercepta,
            modifier = Modifier.clickable { onVerMissoes() }
        )
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun ResultadoPreview() {
    ResultadoScreen(
        flow = AnaliseFlowViewModel(),
        onReavaliar = {},
        onComparar = {}
    )
}