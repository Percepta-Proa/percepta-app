package com.example.front_proa_percepta

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.front_proa_percepta.data.local.UserPreferences
import com.example.front_proa_percepta.ui.navigation.PerceptaNavHost
import com.example.front_proa_percepta.ui.theme.FrontProaPerceptaTheme
import kotlinx.coroutines.launch

@Composable
fun PerceptaApp() {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val isDarkTheme by UserPreferences.isTemaEscuro(context)
        .collectAsStateWithLifecycle(initialValue = false)

    val onToggleTheme: () -> Unit = {
        coroutineScope.launch {
            UserPreferences.setTemaEscuro(context, !isDarkTheme)
        }
    }

    FrontProaPerceptaTheme(darkTheme = isDarkTheme) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                PerceptaNavHost(onToggleTheme = onToggleTheme)
            }
        }
    }
}
