package com.example.front_proa_percepta.ui.screens.camera

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardBackground
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.VerdePercepta

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCamera(
    flow: AnaliseFlowViewModel,
    viewModel: CameraViewModel = viewModel(),
    onVoltar: (() -> Unit)? = null,
    onAvancar: ((ResultadoAnalise) -> Unit)? = null
) {
    val estadoCamera by viewModel.estadoCamera.collectAsState()
    val estadoAnalise by viewModel.estadoAnalise.collectAsState()
    val formulario by flow.formulario.collectAsState()
    val lifecycleOwner = LocalLifecycleOwner.current
    val contexto = LocalContext.current

    LaunchedEffect(formulario) {
        viewModel.configurarFormulario(formulario.objetivoId, formulario.contextoId, flow)
    }

    val lancadorPermissoes = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissoes ->
        viewModel.atualizarPermissaoCamera(permissoes[Manifest.permission.CAMERA] == true)
        viewModel.atualizarPermissaoAudio(permissoes[Manifest.permission.RECORD_AUDIO] == true)
    }

    LaunchedEffect(Unit) {
        val temCamera = ContextCompat.checkSelfPermission(contexto, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        val temAudio = ContextCompat.checkSelfPermission(contexto, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        viewModel.atualizarPermissaoCamera(temCamera)
        viewModel.atualizarPermissaoAudio(temAudio)
        if (!temCamera || !temAudio) {
            lancadorPermissoes.launch(
                arrayOf(
                    Manifest.permission.CAMERA,
                    Manifest.permission.RECORD_AUDIO
                )
            )
        }
    }

    if (!estadoCamera.temPermissaoCamera) {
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
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Análise de Câmera Percepta",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = CorTitulo
                    )
                },
                navigationIcon = {
                    if (onVoltar != null) {
                        IconButton(onClick = onVoltar) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Voltar",
                                tint = CorSubTitulo
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.alternarCamera() }) {
                        Icon(
                            imageVector = Icons.Default.Cameraswitch,
                            contentDescription = "Alternar Câmera",
                            tint = CorSubTitulo
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(Color.Black)
                ) {
                    PreviewCamera(
                        modifier = Modifier.fillMaxSize(),
                        lifecycleOwner = lifecycleOwner,
                        onSurfaceProviderPronto = { owner, surfaceProvider ->
                            viewModel.inicializarCamera(owner, surfaceProvider)
                        }
                    )

                    // Chip discreto de Luminância no topo superior esquerdo
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.Black.copy(alpha = 0.55f),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.WbSunny,
                                contentDescription = null,
                                tint = Color(0xFFFFD54F),
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Luminância: %.0f%%".format(estadoCamera.luminanciaAtual.coerceIn(0.0, 100.0)),
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Chip para alternar Câmera (Frontal / Traseira) no topo superior direito
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.Black.copy(alpha = 0.55f),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .clickable { viewModel.alternarCamera() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Cameraswitch,
                                contentDescription = "Alternar Câmera",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (estadoCamera.usandoCameraFrontal) "Frontal" else "Traseira",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Painel de Modos Simétricos 2x2
                PainelAcoes(
                    aoExecutarAnalise = { modo -> viewModel.executarAnalise(modo) },
                    aoCapturarVoz = { viewModel.capturarAudioEVoz() },
                    gravandoVoz = estadoCamera.gravandoAudio,
                    desabilitado = estadoAnalise is EstadoAnalise.Processando
                )
            }

            // Estado de Processando com Card Arredondado
            if (estadoAnalise is EstadoAnalise.Processando) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBackground)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(color = VerdePercepta)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Processando análise...",
                                fontSize = 17.sp,
                                color = CorTitulo,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Avaliando postura, voz e luminosidade",
                                fontSize = 12.sp,
                                color = CorSubTitulo
                            )
                        }
                    }
                }
            }

            // Pop-up / BottomSheet de Resultado com Animação Suave
            val analiseSucesso = estadoAnalise as? EstadoAnalise.Sucesso
            if (analiseSucesso != null) {
                Dialog(onDismissRequest = { viewModel.limparEstadoAnalise() }) {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = Color.White,
                        tonalElevation = 6.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Resultado da Análise",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = CorTitulo
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = analiseSucesso.resultado.interpretacaoContextual ?: "Análise concluída com sucesso!",
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                color = CorTitulo,
                                textAlign = TextAlign.Center,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )

                            val pontoForte = analiseSucesso.resultado.pontosFortes?.firstOrNull()
                            if (!pontoForte.isNullOrEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = pontoForte,
                                    fontSize = 12.sp,
                                    lineHeight = 17.sp,
                                    color = CorSubTitulo,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { viewModel.limparEstadoAnalise() },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(1.5.dp, BordaPercepta)
                                ) {
                                    Text(
                                        text = "Nova análise",
                                        color = CorTitulo,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                }

                                Button(
                                    onClick = {
                                        val resultado = analiseSucesso.resultado
                                        viewModel.limparEstadoAnalise()
                                        onAvancar?.invoke(resultado)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = VerdePercepta)
                                ) {
                                    Text(
                                        text = "Continuar",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Estado de Erro na Análise
            val analiseErro = estadoAnalise as? EstadoAnalise.Erro
            if (analiseErro != null) {
                Dialog(onDismissRequest = { viewModel.limparEstadoAnalise() }) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Falha na Análise",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = analiseErro.mensagem,
                                fontSize = 14.sp,
                                color = CorTitulo,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = { viewModel.limparEstadoAnalise() },
                                colors = ButtonDefaults.buttonColors(containerColor = VerdePercepta),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text("Tentar Novamente", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
