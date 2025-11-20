package com.sumitproject.project5.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// -------- COLOR SCHEMES --------

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE91E63),
    background = Color(0xFF0E121B),
    surface = Color(0xFF2C3141),
    onSurface = Color.White
)

private val LightColors = lightColorScheme(
    primary = Color(0xFFE91E63),
    background = Color.White,
    surface = Color(0xFFF0F0F0),
    onSurface = Color.Black
)

// -------- MAIN THEME --------

@Composable
fun GuniTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
