package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo

@Composable
fun CardEstatisticas(
    porcentagem: Int,
    Title: String,
    Message: String,
    modifier: Modifier = Modifier
        .clip(RoundedCornerShape(16.dp))
        .background(color = CardWhite)
        .border(1.dp, color = BordaPercepta, shape = RoundedCornerShape(16.dp))
        .padding(18.dp),
){
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CirculoPorcentagem(
            porcentagem = porcentagem,
            modifier = Modifier
                .padding(8.dp)
        )

        Column(
            modifier = Modifier
                .padding(8.dp)

        ) {
            Text("$Title", fontWeight = FontWeight.SemiBold, color = CorTitulo)

            Text("$Message", color = CorSubTitulo)
        }
    }
}

@Preview
@Composable
fun CardEstatisticasPreview(){
    CardEstatisticas(
        porcentagem = 75,
        Title = "Estatística",
        Message = "Esta é uma mensagem de exemplo."
    )
}