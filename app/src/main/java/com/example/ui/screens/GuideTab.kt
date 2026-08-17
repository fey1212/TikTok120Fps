package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.DisplaySettings
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentAmber
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCardDark
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokDark
import com.example.ui.theme.TikTokGradient
import com.example.ui.theme.TikTokPink

@Composable
fun GuideTab(
    isIndonesian: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val checkedMap = remember {
        mutableStateMapOf(
            1 to true,
            2 to true,
            3 to false,
            4 to false
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TikTokDark)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Title Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = null,
                tint = AccentAmber,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (isIndonesian) "Panduan & Rahasia TikTok HD" else "TikTok HD Secret Guide",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = if (isIndonesian)
                "Ikuti 4 langkah penting berikut agar video yang Anda upload ke TikTok tidak pecah atau dikompresi."
            else
                "Follow these 4 essential steps so your uploaded TikTok videos remain ultra sharp without degradation.",
            fontSize = 12.sp,
            color = TextSecondary,
            lineHeight = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Guide Item 1
        GuideStepCard(
            stepNumber = 1,
            title = if (isIndonesian) "Aktifkan 'Allow High-Quality Uploads'" else "Enable 'Allow High-Quality Uploads'",
            desc = if (isIndonesian)
                "Saat di halaman posting TikTok (sebelum menekan tombol Post), scroll ke bawah, pilih 'More options' (Opsi lainnya) dan nyalakan tombol 'Allow high-quality uploads'."
            else
                "On the TikTok post screen, tap 'More options' and turn ON the switch for 'Allow high-quality uploads'.",
            icon = Icons.Default.Settings,
            iconTint = TikTokPink,
            isChecked = checkedMap[1] == true,
            onToggleCheck = { checkedMap[1] = !(checkedMap[1] ?: false) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Guide Item 2
        GuideStepCard(
            stepNumber = 2,
            title = if (isIndonesian) "Matikan Fitur 'Data Saver' TikTok" else "Disable TikTok 'Data Saver'",
            desc = if (isIndonesian)
                "Buka Profil TikTok -> Pengaturan & Privasi -> Penghemat Data (Data Saver) -> Pastikan dalam posisi NONAKTIF (OFF)."
            else
                "Go to Profile -> Settings & Privacy -> Data Saver -> Ensure it is switched OFF.",
            icon = Icons.Default.NetworkCheck,
            iconTint = TikTokCyan,
            isChecked = checkedMap[2] == true,
            onToggleCheck = { checkedMap[2] = !(checkedMap[2] ?: false) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Guide Item 3
        GuideStepCard(
            stepNumber = 3,
            title = if (isIndonesian) "Gunakan Rasio Vertikal 9:16" else "Use 9:16 Vertical Aspect Ratio",
            desc = if (isIndonesian)
                "Resolusi ideal: 1080x1920 atau 2160x3840 (4K). Jangan gunakan 16:9 horizontal karena TikTok akan mengompresi dan memotong paksa frame."
            else
                "Target 1080x1920 or 2160x3840 (4K). Avoid horizontal 16:9 which triggers aggressive letterbox downscaling.",
            icon = Icons.Default.DisplaySettings,
            iconTint = AccentPurple,
            isChecked = checkedMap[3] == true,
            onToggleCheck = { checkedMap[3] = !(checkedMap[3] ?: false) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Guide Item 4
        GuideStepCard(
            stepNumber = 4,
            title = if (isIndonesian) "Render dengan Codec HEVC (H.265)" else "Render with HEVC (H.265) Codec",
            desc = if (isIndonesian)
                "Gunakan aplikasi TikTok HD Uploader Pro ini untuk me-render video ke H.265 CBR dengan profil warna BT.709 sebelum diunggah."
            else
                "Use this TikTok HD Uploader Pro app to process video into H.265 CBR with BT.709 color gamut before uploading.",
            icon = Icons.Default.Tune,
            iconTint = AccentGreen,
            isChecked = checkedMap[4] == true,
            onToggleCheck = { checkedMap[4] = !(checkedMap[4] ?: false) }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Optimal Specs Table
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF14141E)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, TikTokBorder, RoundedCornerShape(14.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = TikTokPink,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isIndonesian) "Spesifikasi Optimal TikTok 2026" else "Optimal TikTok 2026 Specs",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                SpecRow(label = "Format", value = "MP4 / MOV (HEVC / H.265)")
                SpecRow(label = "Resolution", value = "2160x3840 (4K UHD) / 1080x1920")
                SpecRow(label = "Frame Rate", value = "30 FPS / 60 FPS")
                SpecRow(label = "Bitrate", value = "35 Mbps - 60 Mbps (Bypass)")
                SpecRow(label = "Audio", value = "AAC Stereo 320 kbps, 48 kHz")
                SpecRow(label = "Color Gamut", value = "Rec.709 (BT.709)")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun GuideStepCard(
    stepNumber: Int,
    title: String,
    desc: String,
    icon: ImageVector,
    iconTint: Color,
    isChecked: Boolean,
    onToggleCheck: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161622)),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                if (isChecked) AccentGreen.copy(alpha = 0.5f) else TikTokBorder,
                RoundedCornerShape(14.dp)
            )
            .clickable { onToggleCheck() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF222232)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Langkah $stepNumber: $title",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = desc,
                    fontSize = 11.sp,
                    color = TextSecondary,
                    lineHeight = 15.sp
                )
            }

            Checkbox(
                checked = isChecked,
                onCheckedChange = { onToggleCheck() },
                colors = CheckboxDefaults.colors(
                    checkedColor = AccentGreen,
                    checkmarkColor = Color.Black,
                    uncheckedColor = Color(0xFF555566)
                )
            )
        }
    }
}

@Composable
fun SpecRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = TextMuted
        )
        Text(
            text = value,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokCyan
        )
    }
}
