package com.demoactivity.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = AccentViolet,
    onPrimary = Color.White,
    secondary = AccentCyan,
    onSecondary = Color(0xFF082026),
    tertiary = AccentPink,
    background = NightBackground,
    surface = NightSurface,
    surfaceVariant = NightSurfaceHigh,
    onBackground = Ink,
    onSurface = Ink,
    onSurfaceVariant = Color(0xFFC9C4D8),
)

private val LightColors = lightColorScheme(
    primary = AccentViolet,
    onPrimary = Color.White,
    secondary = Color(0xFF0E7490),
    tertiary = AccentPink,
    background = Color(0xFFF7F4FF),
    surface = Color.White,
    surfaceVariant = Color(0xFFE8E2F8),
    onBackground = Color(0xFF1B1328),
    onSurface = Color(0xFF1B1328),
)

@Composable
fun DemoActivityTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content,
    )
}
