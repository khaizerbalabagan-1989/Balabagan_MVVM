package com.example.balabagan_mvvm.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EvermoreColorScheme = lightColorScheme(
    primary = WarmBrown,
    secondary = ForestGreen,
    background = BackgroundLight,
    surface = SurfaceLight,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun Balabagan_MvvmTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EvermoreColorScheme,
        typography = Typography,
        content = content
    )
}
