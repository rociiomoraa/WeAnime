package com.example.weanime.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.weanime.R

/**
 * Fuente redondeada para títulos.
 * Refuerza el estilo anime y la identidad visual de WeAnime.
 */
val MPlusRounded = FontFamily(
    Font(R.font.mplus_rounded_regular, FontWeight.Normal),
    Font(R.font.mplus_rounded_bold, FontWeight.Bold)
)

/**
 * Fuente estándar para textos largos.
 * Prioriza la legibilidad en dispositivos móviles.
 */
val NotoSans = FontFamily.Default

/**
 * Tipografía principal de la aplicación WeAnime
 */
val WeAnimeTypography = Typography(

    // Título principal de pantallas
    headlineLarge = TextStyle(
        fontFamily = MPlusRounded,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp
    ),

    // Títulos secundarios (cards, secciones)
    titleLarge = TextStyle(
        fontFamily = MPlusRounded,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),

    // Texto principal de contenido
    bodyLarge = TextStyle(
        fontFamily = NotoSans,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),

    // Texto secundario (descripciones, metadata)
    bodyMedium = TextStyle(
        fontFamily = NotoSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    // Texto para botones y etiquetas
    labelLarge = TextStyle(
        fontFamily = NotoSans,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
)
