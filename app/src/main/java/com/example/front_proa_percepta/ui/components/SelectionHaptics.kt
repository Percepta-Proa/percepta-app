package com.example.front_proa_percepta.ui.components

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
fun rememberLightSelectionHaptic(): () -> Unit {
    val context = LocalContext.current
    val vibrator = remember(context) { context.selectionVibrator() }
    return remember(vibrator) {
        {
            vibrator?.vibrateSelectionHaptic(durationMillis = 40, amplitude = 100)
        }
    }
}

@Composable
fun rememberSelectionHaptic(): () -> Unit {
    val context = LocalContext.current
    val vibrator = remember(context) { context.selectionVibrator() }
    return remember(vibrator) {
        {
            vibrator?.vibrateSelectionHaptic(durationMillis = 80, amplitude = 140)
        }
    }
}

private fun Vibrator.vibrateSelectionHaptic(durationMillis: Long, amplitude: Int) {
    if (!hasVibrator()) return

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        vibrate(VibrationEffect.createOneShot(durationMillis, amplitude))
    } else {
        @Suppress("DEPRECATION")
        vibrate(durationMillis)
    }
}

private fun Context.selectionVibrator(): Vibrator? =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        getSystemService(VibratorManager::class.java)?.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }
