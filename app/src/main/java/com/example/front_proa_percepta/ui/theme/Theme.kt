package com.example.front_proa_percepta.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class PerceptaColors(
    val fundo: Color,
    val cardFundo: Color,
    val titulo: Color,
    val subTitulo: Color,
    val verdePercepta: Color,
    val verdePerceptaSecundario: Color,
    val borda: Color,
    val fundoRodape: Color,
    val fundoSelecao: Color,
    val fundoDesabilitado: Color,
    val azulProfundo: Color,
    val azulPrincipal: Color,
    val azulClaro: Color,
    val verdeAgua: Color,
    val verdePastel: Color,
    val menta: Color,
    val lilas: Color,
    val roxoDeAcao: Color,
    val lavanda: Color,
    val pessego: Color,
    val offWhite: Color,
    val grafite: Color,
    val isDark: Boolean
)

val PerceptaLightColors = PerceptaColors(
    fundo = OffWhite,
    cardFundo = Color.White,
    titulo = Grafite,
    subTitulo = Color(0xFF64748B),
    verdePercepta = RoxoDeAcao,
    verdePerceptaSecundario = VerdeAgua,
    borda = Color(0xFFE2DCF6),
    fundoRodape = Color(0xFFFAF9FC),
    fundoSelecao = Lavanda,
    fundoDesabilitado = Color(0xFFD8D1F5),
    azulProfundo = AzulProfundo,
    azulPrincipal = AzulPrincipal,
    azulClaro = AzulClaro,
    verdeAgua = VerdeAgua,
    verdePastel = VerdePastel,
    menta = Menta,
    lilas = Lilas,
    roxoDeAcao = RoxoDeAcao,
    lavanda = Lavanda,
    pessego = Pessego,
    offWhite = OffWhite,
    grafite = Grafite,
    isDark = false
)

val PerceptaDarkColors = PerceptaColors(
    fundo = AzulProfundo,
    cardFundo = Color(0xFF13324E),
    titulo = OffWhite,
    subTitulo = AzulClaro,
    verdePercepta = Lilas,
    verdePerceptaSecundario = VerdePastel,
    borda = Color(0xFF254B6E),
    fundoRodape = Color(0xFF071E33),
    fundoSelecao = Color(0xFF1D3E5E),
    fundoDesabilitado = Color(0xFF284868),
    azulProfundo = AzulProfundo,
    azulPrincipal = AzulPrincipal,
    azulClaro = AzulClaro,
    verdeAgua = VerdeAgua,
    verdePastel = VerdePastel,
    menta = Menta,
    lilas = Lilas,
    roxoDeAcao = RoxoDeAcao,
    lavanda = Lavanda,
    pessego = Pessego,
    offWhite = OffWhite,
    grafite = Grafite,
    isDark = true
)

val LocalPerceptaColors = staticCompositionLocalOf { PerceptaLightColors }

private val DarkColorScheme = darkColorScheme(
    primary = Lilas,
    secondary = VerdeAgua,
    tertiary = Pessego,
    background = AzulProfundo,
    surface = Color(0xFF13324E),
    onBackground = OffWhite,
    onSurface = OffWhite,
    onPrimary = Color.White,
    surfaceVariant = Color(0xFF1A3F63),
    onSurfaceVariant = AzulClaro,
    outline = Color(0xFF254B6E)
)

private val LightColorScheme = lightColorScheme(
    primary = RoxoDeAcao,
    secondary = VerdeAgua,
    tertiary = Pessego,
    background = OffWhite,
    surface = Color.White,
    onBackground = Grafite,
    onSurface = Grafite,
    onPrimary = Color.White,
    surfaceVariant = Lavanda,
    onSurfaceVariant = Color(0xFF64748B),
    outline = Color(0xFFE2DCF6)
)

@Composable
fun FrontProaPerceptaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val perceptaColors = if (darkTheme) PerceptaDarkColors else PerceptaLightColors
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(
        LocalPerceptaColors provides perceptaColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
