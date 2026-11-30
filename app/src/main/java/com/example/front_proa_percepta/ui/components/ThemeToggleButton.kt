package com.example.front_proa_percepta.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.LocalPerceptaColors

@Composable
fun ThemeToggleButton(
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalPerceptaColors.current.isDark

    val containerColor by animateColorAsState(
        targetValue = if (isDark) Color(0xFF163756) else Color(0xFFEFE9FF),
        animationSpec = tween(250),
        label = "themeBtnBg"
    )

    val contentColor by animateColorAsState(
        targetValue = if (isDark) Color(0xFFFFD166) else Color(0xFF6D4FD8),
        animationSpec = tween(250),
        label = "themeBtnContent"
    )

    val borderColor by animateColorAsState(
        targetValue = if (isDark) Color(0xFF2CA58D) else Color(0xFFD8D1F5),
        animationSpec = tween(250),
        label = "themeBtnBorder"
    )

    Surface(
        onClick = onToggleTheme,
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.2.dp, borderColor),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = if (isDark) Icons.Default.NightsStay else Icons.Default.WbSunny,
                contentDescription = if (isDark) "Alternar para tema claro" else "Alternar para tema escuro",
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = if (isDark) "Escuro" else "Claro",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
