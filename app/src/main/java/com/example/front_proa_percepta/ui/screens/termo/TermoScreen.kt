package com.example.front_proa_percepta.ui.screens.termo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.Background
import com.example.front_proa_percepta.ui.theme.CardBackground
import com.example.front_proa_percepta.ui.theme.Dark
import com.example.front_proa_percepta.ui.theme.Gray
import com.example.front_proa_percepta.ui.theme.Green


// Card: Termo e consentimento (front)
@Composable
fun TermoScreen(
    onPrivacyClick: () -> Unit = {},
    onContinue: (Boolean) -> Unit = {}

) {
    var acceptedTerms by rememberSaveable {
        mutableStateOf(true)
    }

    var optionalData by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
    ){

        //Cabeçalho
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = "percepta",
                fontWeight = FontWeight.Bold,
                color = Green
            )

            Text(
                text = "4 de 4",
                fontSize = 12.sp,
                color = Green
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ){

            Text(
                text = "PRIVACIDADE, SEM COMPLICAÇÃO",
                fontSize = 11.sp,
                color = Green,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Seus dados, sua escolhas.",
                fontSize = 28.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Dark
            )

            Text(
                text = "Antes de começar, queremos explicar como suas informações poderão ser ultizadas.",
                fontSize = 14.sp,
                color = Gray
            )

            //Cartão de dados necessários
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardBackground
                )
            ){
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    Text(
                        text = "Usamos seus dados de cadastro para manter sua conta segura e oferecer as funções do app.",
                        fontSize = 13.sp,
                        color = Gray
                    )
                }
            }

            //Cartão de dados opcionais
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardBackground
                )
            ){
                Column(
                    modifier = Modifier.padding(16.dp)
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            text = "Opcional",
                            fontSize = 12.sp,
                            color = Gray,
                            modifier = Modifier.weight(1f)
                        )

                        Switch(
                            checked = optionalData,
                            onCheckedChange = {
                                optionalData = it
                            }
                        )
                    }

                    Text(
                        text = "Ajude o Percepta a melhorar",
                        fontWeight = FontWeight.Bold,
                        color = Dark
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = "Permita o uso de dados opcionais para entendermos o que funciona e melhorarmos sua experiência.",
                        fontSize = 13.sp,
                        color = Gray
                    )
                }
            }

            Text(
                text = "Você pode mudar de ideia a qualquer momentos nas configuracoes de privacidade.",
                fontSize = 12.sp,
                color = Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            TextButton(
                onClick = {
                    onPrivacyClick()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Ler Política de Privacidade",
                    color = Green,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    textDecoration = TextDecoration.Underline
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { acceptedTerms = !acceptedTerms },
                verticalAlignment = Alignment.CenterVertically
            ){
                Checkbox(
                    checked = acceptedTerms,
                    onCheckedChange = {
                        acceptedTerms = it
                    }
                )

                Text(
                    text = "Li e aceito os Termos de Uso.",
                    fontSize = 13.sp,
                    color = Dark
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                onContinue(optionalData)
            },
            enabled = acceptedTerms,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Green
            )
        ) {
            Text("Confirmar e começar →")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TermoScreenPreview(){
    TermoScreen()
}