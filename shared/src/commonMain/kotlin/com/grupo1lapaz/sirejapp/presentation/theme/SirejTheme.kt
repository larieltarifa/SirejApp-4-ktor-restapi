package com.grupo1lapaz.sirejapp.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BrandGreen = Color(0xFF4EA059)
private val BrandSand = Color(0xFFCBB88B)
private val BrandRed = Color(0xFFD91E18)
private val BrandDarkGreen = Color(0xFF008B45)

private val SirejColorScheme = lightColorScheme(
    primary = BrandGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE3F0E4),
    onPrimaryContainer = Color(0xFF173A1D),
    secondary = BrandSand,
    onSecondary = Color(0xFF302A1D),
    secondaryContainer = Color(0xFFFFF6D6),
    onSecondaryContainer = Color(0xFF302A1D),
    tertiary = BrandDarkGreen,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE1F1E7),
    onTertiaryContainer = Color(0xFF00210F),
    error = BrandRed,
    onError = Color.White,
    background = Color(0xFFFFFBFF),
    onBackground = Color(0xFF1A1C19),
    surface = Color.White,
    onSurface = Color(0xFF1A1C19),
    surfaceVariant = Color(0xFFF1F1E9),
    onSurfaceVariant = Color(0xFF41483F),
    outline = Color(0xFF72796F),
    outlineVariant = Color(0xFFC1C8BE),
)

@Composable
fun SirejTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SirejColorScheme,
        content = content,
    )
}
