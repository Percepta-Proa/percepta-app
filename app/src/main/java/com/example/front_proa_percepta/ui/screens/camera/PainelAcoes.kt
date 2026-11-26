package com.example.front_proa_percepta.ui.screens.camera

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import com.example.front_proa_percepta.domain.ModoAnalise

@Composable
fun PainelAcoes(
    aoExecutarAnalise: (ModoAnalise) -> Unit,
    aoCapturarVoz: () -> Unit,
    gravandoVoz: Boolean,
    desabilitado: Boolean
) {
    // Comentados botões de postura, roupa e áudio conforme solicitado:
    /*
    var modoSelecionado by remember { mutableStateOf(ModoAnalise.COMPLETA) }
    */

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CorFundo)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        /*
        // Grid simétrico 2x2 com cantos de 16dp e animação de 150-200ms
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BotaoModoSimetrico(
                rotulo = "Pose",
                modo = ModoAnalise.SOMENTE_POSE,
                selecionado = modoSelecionado == ModoAnalise.SOMENTE_POSE,
                desabilitado = desabilitado,
                onClick = {
                    modoSelecionado = ModoAnalise.SOMENTE_POSE
                    aoExecutarAnalise(ModoAnalise.SOMENTE_POSE)
                },
                modifier = Modifier.weight(1f)
            )

            BotaoModoSimetrico(
                rotulo = "Roupa",
                modo = ModoAnalise.SOMENTE_ROUPA,
                selecionado = modoSelecionado == ModoAnalise.SOMENTE_ROUPA,
                desabilitado = desabilitado,
                onClick = {
                    modoSelecionado = ModoAnalise.SOMENTE_ROUPA
                    aoExecutarAnalise(ModoAnalise.SOMENTE_ROUPA)
                },
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BotaoModoSimetrico(
                rotulo = if (gravandoVoz) "Gravando..." else "Voz",
                modo = ModoAnalise.SOMENTE_VOZ,
                selecionado = modoSelecionado == ModoAnalise.SOMENTE_VOZ || gravandoVoz,
                desabilitado = desabilitado,
                onClick = {
                    modoSelecionado = ModoAnalise.SOMENTE_VOZ
                    aoCapturarVoz()
                },
                modifier = Modifier.weight(1f)
            )

            BotaoModoSimetrico(
                rotulo = "Completa",
                modo = ModoAnalise.COMPLETA,
                selecionado = modoSelecionado == ModoAnalise.COMPLETA,
                desabilitado = desabilitado,
                onClick = {
                    modoSelecionado = ModoAnalise.COMPLETA
                    aoExecutarAnalise(ModoAnalise.COMPLETA)
                },
                modifier = Modifier.weight(1f)
            )
        }
        */

        // Botão completo renomeado para ícone de câmera (Analisar Completa)
        Button(
            onClick = { aoExecutarAnalise(ModoAnalise.COMPLETA) },
            enabled = !desabilitado,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePercepta,
                disabledContainerColor = Color(0xFFF2F4F3)
            )
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Câmera",
                    tint = Color.White
                )
                Text(
                    text = "Analisar",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun BotaoModoSimetrico(
    rotulo: String,
    modo: ModoAnalise,
    selecionado: Boolean,
    desabilitado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val corFundo by animateColorAsState(
        targetValue = when {
            selecionado -> VerdePercepta
            desabilitado -> FundoSelecao
            else -> CardWhite
        },
        animationSpec = tween(durationMillis = 180),
        label = "modoBg"
    )

    val corTexto by animateColorAsState(
        targetValue = when {
            selecionado -> CardWhite
            desabilitado -> CorSubTitulo
            else -> CorTitulo
        },
        animationSpec = tween(durationMillis = 180),
        label = "modoTexto"
    )

    val corBorda by animateColorAsState(
        targetValue = when {
            selecionado -> VerdePercepta
            desabilitado -> BordaPercepta
            else -> BordaPercepta
        },
        animationSpec = tween(durationMillis = 180),
        label = "modoBorda"
    )

    Surface(
        modifier = modifier
            .height(48.dp)
            .clickable(enabled = !desabilitado, onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = corFundo,
        border = BorderStroke(width = 1.5.dp, color = corBorda)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = rotulo,
                fontSize = 14.sp,
                fontWeight = if (selecionado) FontWeight.Bold else FontWeight.Medium,
                color = corTexto,
                textAlign = TextAlign.Center
            )
        }
    }
}
