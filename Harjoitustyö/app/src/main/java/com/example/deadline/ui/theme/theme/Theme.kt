package com.example.deadline.ui.theme.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    onPrimary = BackgroundBlack,

    secondary = SecondaryOrange,
    onSecondary = BackgroundBlack,

    background = BackgroundBlack,
    onBackground = TextWhite,

    surface = SurfaceBlack,
    onSurface = TextWhite,
    onSurfaceVariant = TextGray,

    outline = OutlineOrange,

    error = ErrorRed
)

@Composable
fun DeadlineTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}