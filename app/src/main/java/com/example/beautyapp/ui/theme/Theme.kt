package com.example.beautyapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 🎨 Paleta personalizada
val LavenderBackground = Color(0xFFF0EFDB) // Pantone 9080 C
val SoftLavender = Color(0xFFDCCFBA)       // Pantone 9223 C
val ElegantBrown = Color(0xFF9A8364)       // Pantone 7504 C
val DeepBrown = Color(0xFF5B4933)          // Pantone 462 C
val NeutralGray = Color(0xFFC2C0B4)        // Pantone 413 C
val PureBlack = Color(0xFF000000)          // Pantone Black C

// 🌙 Tema oscuro (opcional, puedes personalizarlo más adelante)
private val DarkColorScheme = darkColorScheme(
    primary = DeepBrown,
    onPrimary = SoftLavender,
    secondary = ElegantBrown,
    onSecondary = LavenderBackground,
    background = DeepBrown,
    surface = ElegantBrown,
    onSurface = SoftLavender
)

// ☀️ Tema claro con tu estética lavanda
private val LightColorScheme = lightColorScheme(
    primary = ElegantBrown,
    onPrimary = LavenderBackground,
    secondary = SoftLavender,
    onSecondary = DeepBrown,
    background = LavenderBackground,
    surface = SoftLavender,
    onSurface = DeepBrown,
    error = PureBlack,
    onError = LavenderBackground
)

@Composable
fun BeautyAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desactivado para mantener tu paleta fija
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Puedes personalizar tipografía si quieres algo más elegante
        shapes = shapes,         // También puedes ajustar bordes redondeados aquí
        content = content
    )
}


