package com.example.front_proa_percepta.data.model

import androidx.compose.runtime.Composable

data class NavBarItem (
    val route: String,
    val icon: @Composable () -> Unit = {},
    val label: @Composable () -> Unit = {}
)