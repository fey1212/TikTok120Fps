package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TikTokPink,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF3B0B1D),
    onPrimaryContainer = Color(0xFFFFD9E2),
    secondary = TikTokCyan,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF004F54),
    onSecondaryContainer = Color(0xFF9CF4FA),
    tertiary = AccentPurple,
    onTertiary = Color.White,
    background = TikTokDark,
    onBackground = TextPrimary,
    surface = TikTokCardDark,
    onSurface = TextPrimary,
    surfaceVariant = TikTokSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = TikTokBorder,
    outlineVariant = TikTokBorderGlow
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
