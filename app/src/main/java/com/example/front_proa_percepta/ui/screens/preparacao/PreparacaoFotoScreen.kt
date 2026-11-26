package com.example.front_proa_percepta.ui.screens.preparacao

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import com.example.front_proa_percepta.ui.screens.camera.CameraViewModel
import com.example.front_proa_percepta.ui.screens.camera.PermissaoDialog
import com.example.front_proa_percepta.ui.screens.camera.PreviewCamera

@Composable
fun PreparacaoFotoScreen(
    flow: AnaliseFlowViewModel,
    onEnviar: () -> Unit,
    onVoltar: () -> Unit,
    cameraViewModel: CameraViewModel = viewModel()
) {
    val contexto = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val estadoCamera by cameraViewModel.estadoCamera.collectAsState()

    var temPermissoes by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(contexto, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED &&
                    ContextCompat.checkSelfPermission(contexto, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }

    var mostrarDialogPermissao by remember { mutableStateOf(!temPermissoes) }

    val lancadorPermissoes = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { mapResultados ->
        val concedidoCamera = mapResultados[Manifest.permission.CAMERA] == true
        val concedidoAudio = mapResultados[Manifest.permission.RECORD_AUDIO] == true

        cameraViewModel.atualizarPermissaoCamera(concedidoCamera)
        cameraViewModel.atualizarPermissaoAudio(concedidoAudio)

        if (concedidoCamera && concedidoAudio) {
            temPermissoes = true
            mostrarDialogPermissao = false
        } else {
            temPermissoes = false
            mostrarDialogPermissao = true
        }
    }

    LaunchedEffect(temPermissoes) {
        if (temPermissoes) {
            cameraViewModel.atualizarPermissaoCamera(true)
            cameraViewModel.atualizarPermissaoAudio(true)
        } else {
            lancadorPermissoes.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.RECORD_AUDIO
                )
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Cabeçalho moderno
            CabecalhoScan(onVoltar = onVoltar)

            // Câmera ao vivo com Guia de Silhueta Leve
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if (temPermissoes) {
                    PreviewCamera(
                        modifier = Modifier.fillMaxSize(),
                        lifecycleOwner = lifecycleOwner,
                        onSurfaceProviderPronto = { owner, surfaceProvider ->
                            cameraViewModel.inicializarCamera(owner, surfaceProvider)
                        }
                    )

                    // Overlay de Silhueta / Guia de Enquadramento em Canvas
                    GuiaSilhuetaOverlay(modifier = Modifier.fillMaxSize())
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFF19241E)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Aguardando permissão da câmera...",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                }
            }


            RodapeScan(
                habilitado = temPermissoes && !estadoCamera.capturandoFoto,
                capturando = estadoCamera.capturandoFoto,
                erro = estadoCamera.mensagemErro,
                onCapturar = {
                    // A foto vai só para a memória do fluxo e segue direto para o envio.
                    cameraViewModel.capturarFoto { bytes ->
                        flow.guardarFoto(bytes)
                        onEnviar()
                    }
                }
            )
        }

        // Pop-up de permissão moderno
        AnimatedVisibility(
            visible = mostrarDialogPermissao && !temPermissoes,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            PermissaoDialog(
                foiNegadoSempre = false,
                aoSolicitarPermissoes = {
                    lancadorPermissoes.launch(
                        arrayOf(
                            Manifest.permission.CAMERA,
                            Manifest.permission.RECORD_AUDIO
                        )
                    )
                }
            )
        }
    }
}

@Composable
private fun CabecalhoScan(onVoltar: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable(onClick = onVoltar),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = CorTitulo,
                modifier = Modifier.size(20.dp)
            )
        }

        Text(
            text = "Scan do seu look",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )

        Text(
            text = "",
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = CorSubTitulo
        )
    }
}

@Composable
private fun GuiaSilhuetaOverlay(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val strokeWidth = 2.dp.toPx()
        val corGuia = Color.White.copy(alpha = 0.65f)

        // Moldura arredondada principal
        drawRoundRect(
            color = corGuia,
            topLeft = Offset(w * 0.08f, h * 0.06f),
            size = Size(w * 0.84f, h * 0.84f),
            cornerRadius = CornerRadius(24.dp.toPx()),
            style = Stroke(width = strokeWidth)
        )

        // Silhueta da Cabeça
        val centroCabeca = Offset(w * 0.5f, h * 0.32f)
        val raioX = w * 0.20f
        val raioY = h * 0.14f
        drawOval(
            color = corGuia,
            topLeft = Offset(centroCabeca.x - raioX, centroCabeca.y - raioY),
            size = Size(raioX * 2, raioY * 2),
            style = Stroke(width = strokeWidth)
        )

        // Silhueta dos Ombros
        val caminhoOmbros = Path().apply {
            moveTo(w * 0.18f, h * 0.70f)
            cubicTo(
                w * 0.28f, h * 0.50f,
                w * 0.72f, h * 0.50f,
                w * 0.82f, h * 0.70f
            )
        }
        drawPath(
            path = caminhoOmbros,
            color = corGuia,
            style = Stroke(width = strokeWidth)
        )
    }
}

@Composable
private fun RodapeScan(
    habilitado: Boolean,
    capturando: Boolean,
    erro: String?,
    onCapturar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onCapturar,
            enabled = habilitado,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VerdePercepta)
        ) {
            Text(
                text = if (capturando) "Capturando..." else "Analisar meu momento",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = erro ?: "Enquadre seu rosto e postura na marcação.",
            fontSize = 12.sp,
            color = if (erro != null) MaterialTheme.colorScheme.error else CorSubTitulo
        )
    }
}