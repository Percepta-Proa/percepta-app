package com.example.front_proa_percepta.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.components.CamaleaoLogo
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    fundoTransparente: Boolean = true,
    onLoading: () -> Unit = {}
) {
    val isPreview = androidx.compose.ui.platform.LocalInspectionMode.current
    val rotacaoAnim = remember { Animatable(if (isPreview) 0f else 1080f) }
    val escalaAnim = remember { Animatable(if (isPreview) 1f else 0.05f) }
    val olhoEscalaYAnim = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        if (!isPreview) {
            launch {
                rotacaoAnim.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 1400, easing = FastOutSlowInEasing)
                )
            }
            launch {
                escalaAnim.animateTo(
                    targetValue = 1.08f,
                    animationSpec = tween(durationMillis = 1100, easing = FastOutSlowInEasing)
                )
                escalaAnim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
                )
            }
            delay(1400)

            olhoEscalaYAnim.animateTo(
                targetValue = 0.05f,
                animationSpec = tween(durationMillis = 150)
            )
            olhoEscalaYAnim.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 150)
            )

            delay(350)
            onLoading()
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(if (fundoTransparente) androidx.compose.ui.graphics.Color.Transparent else CorFundo)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CamaleaoLogo(
                modifier = Modifier
                    .size(170.dp)
                    .scale(escalaAnim.value)
                    .rotate(rotacaoAnim.value),
                eyeScaleY = olhoEscalaYAnim.value,
                corVerde = com.example.front_proa_percepta.ui.components.VerdeVibrantePrimario
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "percepta",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = CorTitulo
            )
        }
    }
}

@Preview(showBackground = false)
@Composable
fun SplashScreenPreview() {
    SplashScreen()
}
