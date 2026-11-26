package com.exemplo.cameraxdemo.apresentacao

import android.util.Log
import androidx.camera.core.Preview
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

@Composable
fun PreviewCamera(
    modifier: Modifier = Modifier,
    lifecycleOwner: LifecycleOwner,
    onSurfaceProviderPronto: (LifecycleOwner, androidx.camera.core.Preview.SurfaceProvider) -> Unit
) {
    var cameraVisivel by remember { mutableStateOf(false) }
    val ultimoSurfaceVinculado = remember(lifecycleOwner) {
        mutableStateOf<Preview.SurfaceProvider?>(null)
    }
    val vincularSeNecessario: (LifecycleOwner, Preview.SurfaceProvider) -> Unit =
        remember(lifecycleOwner, onSurfaceProviderPronto) {
            { owner, surfaceProvider ->
                if (ultimoSurfaceVinculado.value !== surfaceProvider) {
                    ultimoSurfaceVinculado.value = surfaceProvider
                    onSurfaceProviderPronto(owner, surfaceProvider)
                }
            }
        }

    val alphaPreview by animateFloatAsState(
        targetValue = if (cameraVisivel) 1f else 0f,
        animationSpec = tween(durationMillis = 300),
        label = "fadeCamera"
    )

    var previewViewRef by remember { mutableStateOf<PreviewView?>(null) }

    // Garante reconexão da câmera no ON_START / ON_RESUME
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { owner, event ->
            if (event == Lifecycle.Event.ON_START || event == Lifecycle.Event.ON_RESUME) {
                previewViewRef?.surfaceProvider?.let { surfaceProvider ->
                    vincularSeNecessario(owner, surfaceProvider)
                    cameraVisivel = true
                }
            } else if (event == Lifecycle.Event.ON_STOP) {
                ultimoSurfaceVinculado.value = null
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    AndroidView(
        modifier = modifier.alpha(alphaPreview),
        factory = { contexto ->
            PreviewView(contexto).apply {
                scaleType = PreviewView.ScaleType.FILL_CENTER
                post {
                    Log.d("CameraX", "PreviewView criada e surfaceProvider pronto.")
                    previewViewRef = this
                    vincularSeNecessario(lifecycleOwner, surfaceProvider)
                    cameraVisivel = true
                }
            }
        },
        update = { previewView ->
            previewViewRef = previewView
        }
    )
}
