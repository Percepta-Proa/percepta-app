package com.example.front_proa_percepta.ui.screens.preparacao
import androidx.compose.runtime.Composable
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.R
import com.example.front_proa_percepta.ui.theme.BordaFoto
import com.example.front_proa_percepta.ui.theme.FundoImagem
import com.example.front_proa_percepta.ui.theme.FundoRodapeFoto
import com.example.front_proa_percepta.ui.theme.TextoFoto
import com.example.front_proa_percepta.ui.theme.TextoFotoSecundario
import com.example.front_proa_percepta.ui.theme.VerdeBotaoFoto

@Composable
fun PreparacaoFotoScreen(
    flow: AnaliseFlowViewModel,
    onEnviar: () -> Unit,
    onVoltar: () -> Unit
) {
    PreparacaoFotoContent(
        onEnviar = onEnviar,
        onVoltar = onVoltar
    )
}

@Composable
private fun PreparacaoFotoContent(
    onEnviar: () -> Unit = {},
    onVoltar: () -> Unit = {}
) {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .statusBarsPadding()

    ){
        Cabecalho(onVoltar = onVoltar)
        AreaImagem(modifier = Modifier.weight(1f))
        RodapeBotao(onEnviar = onEnviar)
    }
}

@Composable
fun Cabecalho(onVoltar: () -> Unit = {}) {
    Row( //preparando espaços para o que vem embaixo (icones, textos)
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //iconBotao
        //pq o bota ta em box?
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, BordaFoto, CircleShape)
                .clickable(onClick = onVoltar),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_voltar),
                contentDescription = "Voltar", //acessibilidade e afins
                tint = TextoFoto
            )
        }
        Text(
            text = "Scan do seu look",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = TextoFoto
        )
        Text(
            text= "2 de 4",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            color = TextoFotoSecundario
        )

    }
}

@Composable
fun AreaImagem (modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(FundoImagem)
    ) {
        Image(//foto
            painter = painterResource(R.drawable.meninoperc),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .border(1.5.dp, Color.White, RoundedCornerShape(40.dp))
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(48.dp)
                .border(1.5.dp, Color.White, RoundedCornerShape(32.dp))
        )
    }
}
@Composable
fun RodapeBotao(onEnviar: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(FundoRodapeFoto)
            .padding(horizontal = 24.dp,vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Button(
            onClick = onEnviar,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdeBotaoFoto )
        ) {
            Text(
                text = "Analisar meu momento",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(Modifier.height(12.dp))

        Text(
            text = "Confiante e acessível · Trabalho",
            fontSize = 15.sp,
            color = TextoFotoSecundario
        )
    }
}

@Preview
    (showBackground = true,showSystemUi = true)
@Composable
fun TelaEnvioPreview(){
    PreparacaoFotoContent()
}