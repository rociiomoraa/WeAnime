package com.example.weanime.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = WeAnimePink,
    onPrimary = Color.White,
    primaryContainer = SoftPink,
    onPrimaryContainer = TextPrimary,
    secondary = WeAnimePinkLight,
    onSecondary = TextPrimary,
    secondaryContainer = SoftPink,
    onSecondaryContainer = TextPrimary,
    tertiary = FavoritePink,
    onTertiary = Color.White,
    background = WhiteBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = WeAnimePinkLight,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF5C1A2A),
    onPrimaryContainer = Color.White,
    secondary = WeAnimePink,
    onSecondary = Color.Black,
    background = Color(0xFF1C1C1C),
    onBackground = Color.White,
    surface = Color(0xFF2C2C2C),
    onSurface = Color.White,
    error = Color(0xFFCF6679),
    onError = Color.Black
)

@Composable
fun WeAnimeTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (useDarkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = WeAnimeTypography,
        content = content
    )
}