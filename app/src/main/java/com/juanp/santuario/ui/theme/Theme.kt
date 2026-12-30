package com.juanp.santuario.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = OliveGreen,
    secondary = WarmBeige,
    background = TextPrimary,
    surface = TextPrimary,
    onPrimary = WarmBeige,
    onSecondary = TextPrimary,
    onBackground = WarmBeige,
    onSurface = WarmBeige
)

private val LightColorScheme = lightColorScheme(
    primary = OliveGreen,
    secondary = WarmBeige,
    background = SoftBackground,
    surface = WarmBeige,
    onPrimary = WarmBeige,
    onSecondary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun SantuarioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme =
        if (darkTheme) DarkColorScheme
        else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}