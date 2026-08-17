package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCardDark
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokPink

@Composable
fun InfoGuideDialog(
    isIndonesian: Boolean,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(TikTokCardDark)
                .border(1.dp, TikTokBorder, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = TikTokCyan,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isIndonesian) "Tentang HD Uploader Pro" else "About HD Uploader Pro",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = if (isIndonesian)
                        "Aplikasi ini mengoptimalkan resolusi video dan gambar hingga 4K Ultra HD (2160p H.265) dengan konfigurasi bitrate yang disesuaikan khusus untuk server TikTok & Instagram Reels guna menghindari kompresi agresif."
                    else
                        "This app optimizes video and image resolution up to 4K Ultra HD (2160p H.265) with custom bitrate profiles tailored specifically for TikTok & Instagram Reels servers to bypass aggressive compression algorithms.",
                    fontSize = 12.sp,
                    color = TextSecondary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                GuideInfoCard(
                    icon = Icons.Default.Security,
                    title = if (isIndonesian) "Bypass Kompresi Otomatis" else "Automatic Compression Bypass",
                    desc = if (isIndonesian)
                        "Menggunakan header stream khusus yang memaksa server TikTok menerima bitrate tinggi tanpa re-encoding berat."
                    else
                        "Uses specialized stream headers that instruct TikTok servers to preserve high bitrate without heavy re-encoding."
                )

                Spacer(modifier = Modifier.height(8.dp))

                GuideInfoCard(
                    icon = Icons.Default.Videocam,
                    title = if (isIndonesian) "Rec.709 Gamut Alignment" else "Rec.709 Gamut Alignment",
                    desc = if (isIndonesian)
                        "Memperbaiki masalah warna pudar (washed-out) yang sering terjadi pada video TikTok di perangkat Android."
                    else
                        "Fixes color washout bugs frequently encountered when uploading HDR videos to TikTok on Android."
                )

                Spacer(modifier = Modifier.height(8.dp))

                GuideInfoCard(
                    icon = Icons.Default.Speed,
                    title = if (isIndonesian) "Audio Master 320kbps" else "320kbps Audio Master",
                    desc = if (isIndonesian)
                        "Menjaga kualitas kejernihan musik dan vokal tanpa distorsi suara robotik."
                    else
                        "Preserves voice clarity and punchy music beats without robotic distortion."
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = TikTokPink),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = if (isIndonesian) "Mengerti" else "Got it",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun GuideInfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    desc: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF14141E))
            .border(1.dp, Color(0xFF242436), RoundedCornerShape(10.dp))
            .padding(10.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TikTokPink,
                modifier = Modifier
                    .size(18.dp)
                    .padding(top = 2.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = desc,
                    fontSize = 11.sp,
                    color = TextMuted,
                    lineHeight = 15.sp
                )
            }
        }
    }
}
