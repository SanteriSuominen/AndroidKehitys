package com.example.deadline.ui.theme.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import com.example.deadline.ui.theme.BackgroundBlack
import com.example.deadline.ui.theme.ErrorRed
import com.example.deadline.ui.theme.OutlineOrange
import com.example.deadline.ui.theme.PrimaryOrange
import com.example.deadline.ui.theme.SecondaryOrange
import com.example.deadline.ui.theme.SurfaceBlack
import com.example.deadline.ui.theme.TextGray
import com.example.deadline.ui.theme.TextWhite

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