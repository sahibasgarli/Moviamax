package com.education.moviamax.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MoviamaxDarkColorScheme = darkColorScheme(
    primary = AccentYellow,
    onPrimary = BackgroundDark,
    background = BackgroundDark,
    onBackground = TextWhite,
    surface = SurfaceDark,
    onSurface = TextWhite,
    onSurfaceVariant = TextGray
)

@Composable
fun MoviamaxTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MoviamaxDarkColorScheme,
        content = content
    )
}