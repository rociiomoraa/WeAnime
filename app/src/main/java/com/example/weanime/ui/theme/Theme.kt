package com.example.weanime.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Esquema de colores claro personalizado para WeAnime.
 * Basado en los colores del logo y adaptado a Material 3.
 */
private val LightColorScheme = lightColorScheme(

    // Colores principales
    primary = WeAnimePink,
    onPrimary = Color.White,
    primaryContainer = SoftPink,
    onPrimaryContainer = TextPrimary,

    // Colores secundarios
    secondary = WeAnimePinkLight,
    onSecondary = TextPrimary,
    secondaryContainer = SoftPink,
    onSecondaryContainer = TextPrimary,

    // Colores terciarios (acentos)
    tertiary = FavoritePink,
    onTertiary = Color.White,

    // Fondo y superficies
    background = WhiteBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,

    // Estados de error
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

/**
 * Tema principal de la aplicación WeAnime.
 */
@Composable
fun WeAnimeTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = WeAnimeTypography,
        content = content
    )
}
