package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.PersonStanding
import com.example.front_proa_percepta.ui.theme.CardWhite

@Composable
fun Card(
    Icone: @Composable () -> Unit,
    Label: String,
    Title: String,
    Message: String,
    modifier: Modifier = Modifier
        .clip(RoundedCornerShape(8.dp))
        .background(color = CardWhite)
        .padding(16.dp),
){
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
        ) {
            Icone()
            Text(Label, fontWeight = FontWeight.Light)
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier
        ) {
            Text(Title, fontWeight = FontWeight.Bold)
            Text(Message)
        }
    }
}

@Preview
@Composable
fun CardPreview(){
    Card(
        Label = "Postura",
        Icone = {
            Icon(
                imageVector = Lucide.PersonStanding,
                contentDescription = "Roupa",
                modifier = Modifier.size(20.dp),
                tint = Color.Black.copy(alpha = 0.9f)
            )
        },
        Title = "Presença com leve reserva",
        Message = "Seu olhar está à frente. Relaxar os ombros pode deixar a expressão mais aberta."
    )
}