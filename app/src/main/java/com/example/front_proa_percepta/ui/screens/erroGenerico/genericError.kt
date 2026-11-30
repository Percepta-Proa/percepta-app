package com.example.front_proa_percepta.ui.screens.erroGenerico

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.R
import com.example.front_proa_percepta.ui.theme.Purple40

@Composable
fun ErroGenerico(
    onTentarNovamente: () -> Unit,
    onVoltarInicio: () -> Unit,
    modifier:Modifier= Modifier){
    Column(modifier = modifier
        .fillMaxSize()
        .background(Color.White)
        .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center)
    {

        Image(
            painter = painterResource(R.drawable.camale_o_roxo_com_sinal_de_aten__o),
            contentDescription = null,
            modifier = Modifier
                .size(300.dp)
        )

            Text(
                text = "Houve um imprevisto.",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )

        Text(
                text = "Parece que algo não funcionou como esperado. " +
                        "Não se preocupe, tente novamente.",
                color = Color.Black,
                fontSize = 25.sp,
                textAlign = TextAlign.Center,
            modifier= Modifier
                .padding(12.dp)
            )
        Spacer(modifier = Modifier.height(28.dp))

        Button(onClick = onTentarNovamente,
            modifier = Modifier
                .height(50.dp)
                .fillMaxWidth(0.5f))
        {
            Text(
                text = "Tentar novamente",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

        }
        Spacer(modifier = Modifier.height(10.dp))

        TextButton(
            onClick =  onVoltarInicio,
            border = BorderStroke(1.dp, Color.Black)
        )
        {
            Text(
                text = "Voltar ao início",
                fontSize = 18.sp
            )
        }
    }
        }

@Preview
@Composable
fun ErroPreview() {
    ErroGenerico(onTentarNovamente = {}, onVoltarInicio = {})
}
