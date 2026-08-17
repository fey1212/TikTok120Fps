package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DisplaySettings
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EnhancementConfig
import com.example.data.model.MediaType
import com.example.data.model.PresetProfile
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentBlue
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCardDark
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokGradient
import com.example.ui.theme.TikTokPink

@Composable
fun EnhancementOptionsCard(
    config: EnhancementConfig,
    mediaType: MediaType?,
    isIndonesian: Boolean,
    onToggleVideo: (Boolean) -> Unit,
    onToggleImage: (Boolean) -> Unit,
    onToggle4K: (Boolean) -> Unit,
    onApplyPreset: (PresetProfile) -> Unit,
    onToggleOverrideOriginal: (Boolean) -> Unit,
    onUpdateBitrate: (Int) -> Unit,
    onToggleAudioBoost: (Boolean) -> Unit,
    onToggleColorFix: (Boolean) -> Unit,
    onToggleStabilization: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var isAdvancedExpanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(TikTokCardDark)
            .border(1.dp, TikTokBorder, RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Card Title Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = TikTokCyan,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isIndonesian) "Alat Peningkatan & Bitrate AI" else "AI Enhancement & Bitrate Tools",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFF1E2838))
                        .border(1.dp, Color(0xFF3B82F6), RoundedCornerShape(6.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "HEVC v2.8",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF60A5FA)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Presets Horizontal Row
            Text(
                text = if (isIndonesian) "Preset Cepat:" else "Quick Presets:",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PresetChip(
                    title = "4K Ultra HD (50M)",
                    isSelected = config.selectedPreset == PresetProfile.TIKTOK_4K_ULTRA,
                    onClick = { onApplyPreset(PresetProfile.TIKTOK_4K_ULTRA) }
                )
                PresetChip(
                    title = "60 FPS Smooth (35M)",
                    isSelected = config.selectedPreset == PresetProfile.TIKTOK_60FPS_SMOOTH,
                    onClick = { onApplyPreset(PresetProfile.TIKTOK_60FPS_SMOOTH) }
                )
                PresetChip(
                    title = "Cinematic Vlog (60M)",
                    isSelected = config.selectedPreset == PresetProfile.CINEMATIC_VLOG,
                    onClick = { onApplyPreset(PresetProfile.CINEMATIC_VLOG) }
                )
                PresetChip(
                    title = "Photo Carousel HD",
                    isSelected = config.selectedPreset == PresetProfile.PHOTO_CAROUSEL_HD,
                    onClick = { onApplyPreset(PresetProfile.PHOTO_CAROUSEL_HD) }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ==========================================
            // DEDICATED TARGET BITRATE & OVERRIDE CONTROL
            // ==========================================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF13131D))
                    .border(
                        1.dp,
                        if (config.overrideOriginal) TikTokCyan.copy(alpha = 0.5f) else Color(0xFF2B2B3C),
                        RoundedCornerShape(14.dp)
                    )
                    .padding(14.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Header with Icon & Current Value Badge
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (config.overrideOriginal) Color(0xFF0F2B33) else Color(0xFF1E1E28)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Speed,
                                    contentDescription = "Target Bitrate",
                                    tint = if (config.overrideOriginal) TikTokCyan else TextMuted,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (isIndonesian) "Target Bitrate Video" else "Target Video Bitrate",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (config.overrideOriginal)
                                        (if (isIndonesian) "Kustom CBR H.265 stream" else "Custom CBR H.265 stream")
                                    else
                                        (if (isIndonesian) "Mengikuti bitrate default sumber" else "Using source default bitrate"),
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        // Bitrate Value Badge
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (config.overrideOriginal) TikTokCyan.copy(alpha = 0.15f) else Color(0xFF22222E)
                                )
                                .border(
                                    1.dp,
                                    if (config.overrideOriginal) TikTokCyan.copy(alpha = 0.4f) else Color(0xFF333344),
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (config.overrideOriginal) "${config.targetBitrateMbps} Mbps" else "Auto / Safe",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (config.overrideOriginal) TikTokCyan else TextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Override Original Switch Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF1A1A26))
                            .border(1.dp, Color(0xFF28283C), RoundedCornerShape(10.dp))
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = if (config.overrideOriginal) TikTokPink else TextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (isIndonesian) "Override Original (Bypass Kompresi)" else "Override Original (Bypass Compression)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isIndonesian)
                                        "Paksa bitrate tinggi untuk mencegah artefak kompresi TikTok"
                                    else
                                        "Force high bitrate to bypass TikTok server compression defaults",
                                    fontSize = 10.sp,
                                    color = TextMuted,
                                    lineHeight = 13.sp
                                )
                            }
                        }

                        Switch(
                            checked = config.overrideOriginal,
                            onCheckedChange = onToggleOverrideOriginal,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = TikTokPink,
                                uncheckedThumbColor = Color(0xFFAAAAAA),
                                uncheckedTrackColor = Color(0xFF333344)
                            ),
                            modifier = Modifier.testTag("toggle_override_original")
                        )
                    }

                    // Bitrate Slider Section (Active when overrideOriginal is true)
                    Spacer(modifier = Modifier.height(10.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (!config.overrideOriginal) Modifier.padding(horizontal = 2.dp) else Modifier
                            )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isIndonesian) "Sesuaikan Target Bitrate (Mbps):" else "Customize Target Bitrate (Mbps):",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (config.overrideOriginal) TextPrimary else TextMuted
                            )
                            Text(
                                text = "${config.targetBitrateMbps} Mbps (CBR)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (config.overrideOriginal) TikTokPink else TextMuted
                            )
                        }

                        Slider(
                            value = config.targetBitrateMbps.toFloat(),
                            onValueChange = { onUpdateBitrate(it.toInt()) },
                            enabled = config.overrideOriginal,
                            valueRange = 10f..100f,
                            steps = 17,
                            colors = SliderDefaults.colors(
                                thumbColor = TikTokPink,
                                activeTrackColor = TikTokPink,
                                inactiveTrackColor = Color(0xFF2C2C3E),
                                disabledThumbColor = Color(0xFF555566),
                                disabledActiveTrackColor = Color(0xFF3B3B4C),
                                disabledInactiveTrackColor = Color(0xFF22222E)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("target_bitrate_slider")
                        )

                        // Bitrate Scale Labels
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "10M (SD)",
                                fontSize = 9.sp,
                                color = if (config.overrideOriginal) TextMuted else Color(0xFF444455)
                            )
                            Text(
                                text = "35M (60FPS)",
                                fontSize = 9.sp,
                                color = if (config.overrideOriginal) TextSecondary else Color(0xFF444455)
                            )
                            Text(
                                text = "50M (4K Ultra)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (config.overrideOriginal) TikTokCyan else Color(0xFF444455)
                            )
                            Text(
                                text = "80M+ (Master)",
                                fontSize = 9.sp,
                                color = if (config.overrideOriginal) AccentAmber else Color(0xFF444455)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Quick Bitrate Selection Chips
                        Text(
                            text = if (isIndonesian) "Pilih Cepat Bitrate:" else "Quick Bitrate Selection:",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                18 to "18 Mbps",
                                35 to "35 Mbps",
                                50 to "50 Mbps (4K)",
                                70 to "70 Mbps",
                                85 to "85 Mbps (Max)"
                            ).forEach { (mbps, label) ->
                                val isSelected = config.overrideOriginal && config.targetBitrateMbps == mbps
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            if (isSelected) TikTokPink.copy(alpha = 0.25f) else Color(0xFF1E1E2C)
                                        )
                                        .border(
                                            1.dp,
                                            if (isSelected) TikTokPink else Color(0xFF333348),
                                            RoundedCornerShape(6.dp)
                                        )
                                        .clickable(enabled = config.overrideOriginal) {
                                            onUpdateBitrate(mbps)
                                        }
                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 10.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) TikTokPink else if (config.overrideOriginal) TextSecondary else TextMuted
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Status pill
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (config.overrideOriginal) Color(0xFF0F2620) else Color(0xFF1E1E28)
                                )
                                .border(
                                    1.dp,
                                    if (config.overrideOriginal) AccentGreen.copy(alpha = 0.4f) else Color(0xFF2E2E3E),
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (config.overrideOriginal) Icons.Default.Check else Icons.Default.Tune,
                                    contentDescription = null,
                                    tint = if (config.overrideOriginal) AccentGreen else TextMuted,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (config.overrideOriginal)
                                        (if (isIndonesian) "⚡ Bypass Kompresi TikTok: AKTIF (Paksa ${config.targetBitrateMbps} Mbps)" else "⚡ TikTok Compression Bypass: ACTIVE (Forces ${config.targetBitrateMbps} Mbps)")
                                    else
                                        (if (isIndonesian) "ℹ Kompresi bawaan TikTok aktif (Bitrate default)" else "ℹ Standard TikTok automatic compression will be applied"),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (config.overrideOriginal) AccentGreen else TextMuted
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Toggle 1: AI Video Enhancement
            EnhancementToggleRow(
                icon = Icons.Default.Videocam,
                iconColor = AccentBlue,
                iconBg = Color(0xFF162540),
                title = if (isIndonesian) "AI Video Enhancement" else "AI Video Enhancement",
                description = if (isIndonesian)
                    "Kurangi noise, pertajam detail, dan stabilkan guncangan frame."
                else
                    "Reduce noise, sharpen edge details, and stabilize frame motion.",
                checked = config.aiVideoEnhance,
                onCheckedChange = onToggleVideo,
                testTag = "toggle_video_enhancement"
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Toggle 2: AI Image Enhancement
            EnhancementToggleRow(
                icon = Icons.Default.Image,
                iconColor = AccentPurple,
                iconBg = Color(0xFF301540),
                title = if (isIndonesian) "AI Image Enhancement" else "AI Image Enhancement",
                description = if (isIndonesian)
                    "Super-resolution 4x dan restorasi saturasi warna potret."
                else
                    "4x super-resolution and portrait color saturation recovery.",
                checked = config.aiImageEnhance,
                onCheckedChange = onToggleImage,
                testTag = "toggle_image_enhancement"
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Toggle 3: 4K Ultra HD Upscaling (PRO FEATURE)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF14141E))
                    .border(1.dp, Brush.horizontalGradient(listOf(TikTokPink, TikTokCyan)), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(TikTokGradient),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.HighQuality,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (isIndonesian) "Upload 4K Ultra HD" else "Upload 4K Ultra HD",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(TikTokPink)
                                        .padding(horizontal = 4.dp, vertical = 1.dp)
                                ) {
                                    Text(
                                        text = "PRO",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isIndonesian)
                                    "Bypass kompresi standar, paksa output 2160p (HEVC/H.265)."
                                else
                                    "Bypass standard compression, force 2160p (HEVC/H.265).",
                                fontSize = 11.sp,
                                color = TextSecondary,
                                lineHeight = 15.sp
                            )
                        }
                    }

                    Switch(
                        checked = config.upscale4K,
                        onCheckedChange = onToggle4K,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = TikTokPink,
                            uncheckedThumbColor = Color(0xFFAAAAAA),
                            uncheckedTrackColor = Color(0xFF333344)
                        ),
                        modifier = Modifier.testTag("toggle_4k_upscale")
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Advanced Engine Expander Button (Rec.709 & Audio Master)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { isAdvancedExpanded = !isAdvancedExpanded }
                    .padding(vertical = 6.dp, horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.DisplaySettings,
                        contentDescription = null,
                        tint = TikTokCyan,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isIndonesian) "Pengaturan Warna & Audio Lanjutan" else "Advanced Color & Audio Mastering",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TikTokCyan
                    )
                }
                Icon(
                    imageVector = if (isAdvancedExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = TikTokCyan,
                    modifier = Modifier.size(18.dp)
                )
            }

            // Advanced Controls Details
            AnimatedVisibility(
                visible = isAdvancedExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF14141E))
                        .padding(12.dp)
                ) {
                    // Color Gamut Rec.709 Fix
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = AccentAmber,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (isIndonesian) "Rec.709 Gamut Fix" else "Rec.709 Gamut Fix",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isIndonesian) "Mencegah warna video menjadi pudar saat diupload" else "Fixes washed-out colors after TikTok compression",
                                    fontSize = 10.sp,
                                    color = TextMuted
                                )
                            }
                        }
                        Switch(
                            checked = config.colorRec709Fix,
                            onCheckedChange = onToggleColorFix,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = AccentAmber
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Audio Boost 320kbps
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.GraphicEq,
                                contentDescription = null,
                                tint = AccentGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = if (isIndonesian) "Master Audio 320kbps AAC" else "320kbps AAC Audio Master",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isIndonesian) "Tingkatkan kejernihan vokal & bass suara" else "Boost voice clarity & bass dynamic range",
                                    fontSize = 10.sp,
                                    color = TextMuted
                                )
                            }
                        }
                        Switch(
                            checked = config.audioBoost320k,
                            onCheckedChange = onToggleAudioBoost,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = AccentGreen
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EnhancementToggleRow(
    icon: ImageVector,
    iconColor: Color,
    iconBg: Color,
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF15151E))
            .border(1.dp, Color(0xFF282836), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = title,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = description,
                        fontSize = 11.sp,
                        color = TextSecondary,
                        lineHeight = 15.sp
                    )
                }
            }

            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = iconColor,
                    uncheckedThumbColor = Color(0xFFAAAAAA),
                    uncheckedTrackColor = Color(0xFF333344)
                ),
                modifier = Modifier.testTag(testTag)
            )
        }
    }
}

@Composable
fun PresetChip(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (isSelected) TikTokGradient else Brush.linearGradient(
                    listOf(Color(0xFF222230), Color(0xFF1E1E28))
                )
            )
            .border(
                1.dp,
                if (isSelected) Color.Transparent else TikTokBorder,
                RoundedCornerShape(20.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color.White else TextSecondary
        )
    }
}
