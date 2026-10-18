package com.example.front_proa_percepta

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.front_proa_percepta.ui.navigation.PerceptaNavHost
import com.example.front_proa_percepta.ui.theme.FrontProaPerceptaTheme

@Composable
fun PerceptaApp() {
    FrontProaPerceptaTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                PerceptaNavHost()
            }
        }
    }
}
