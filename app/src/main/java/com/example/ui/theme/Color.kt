package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// TikTok Signature Brand Colors
val TikTokPink = Color(0xFFFF0050)
val TikTokCyan = Color(0xFF00F2FE)
val TikTokDark = Color(0xFF0E0E12)
val TikTokCardDark = Color(0xFF171720)
val TikTokSurfaceElevated = Color(0xFF22222F)
val TikTokBorder = Color(0xFF2E2E40)
val TikTokBorderGlow = Color(0x66FF0050)
val TikTokCyanGlow = Color(0x6600F2FE)

val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFA5A5BC)
val TextMuted = Color(0xFF707086)

val AccentGreen = Color(0xFF00E676)
val AccentAmber = Color(0xFFFFB300)
val AccentPurple = Color(0xFFA855F7)
val AccentBlue = Color(0xFF3B82F6)

// Gradients
val TikTokGradient = Brush.horizontalGradient(
    listOf(TikTokCyan, TikTokPink)
)

val TikTokGradientVertical = Brush.verticalGradient(
    listOf(TikTokCyan, TikTokPink)
)

val CardGlowGradient = Brush.linearGradient(
    listOf(Color(0x2200F2FE), Color(0x22FF0050))
)

val DarkSurfaceGradient = Brush.verticalGradient(
    listOf(Color(0xFF1A1A24), Color(0xFF101017))
)
