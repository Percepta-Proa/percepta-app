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
            if (vibrator?.hasVibrator() == true) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(25, 55))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator.vibrate(65)
                }
            }
        }
    }
}

private fun Context.selectionVibrator(): Vibrator? =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        getSystemService(VibratorManager::class.java)?.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }
