package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.DisplaySettings
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FileDownloadDone
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokGradient
import com.example.ui.theme.TikTokPink
import com.example.util.ProcessingState

@Composable
fun ProcessingModalDialog(
    state: ProcessingState,
    isIndonesian: Boolean,
    onClose: () -> Unit,
    onShareTikTok: () -> Unit,
    onSaveGallery: () -> Unit
) {
    Dialog(
        onDismissRequest = {
            if (state.isCompleted) onClose()
        },
        properties = DialogProperties(
            dismissOnBackPress = state.isCompleted,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF13131C))
                .border(
                    width = 1.5.dp,
                    brush = if (state.isCompleted)
                        Brush.linearGradient(listOf(AccentGreen, TikTokCyan))
                    else
                        TikTokGradient,
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(22.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Animation & Status Icon
                if (!state.isCompleted) {
                    val infiniteTransition = rememberInfiniteTransition(label = "spin_progress")
                    val rotationAngle by infiniteTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = 360f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(2400, easing = LinearEasing),
                            repeatMode = RepeatMode.Restart
                        ),
                        label = "spin_rotation"
                    )
                    val pulseScale by infiniteTransition.animateFloat(
                        initialValue = 0.88f,
                        targetValue = 1.12f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "pulse_scale"
                    )

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .padding(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Outer spinner canvas
                        Canvas(modifier = Modifier
                            .size(76.dp)
                            .rotate(rotationAngle)) {
                            drawArc(
                                brush = Brush.sweepGradient(
                                    listOf(
                                        TikTokCyan,
                                        TikTokPink,
                                        Color.Transparent,
                                        TikTokCyan
                                    )
                                ),
                                startAngle = 0f,
                                sweepAngle = 290f,
                                useCenter = false,
                                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }

                        // Inner icon
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1E1E2C)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getIconForStage(state.currentIcon),
                                contentDescription = null,
                                tint = TikTokPink,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                } else {
                    // Success Big Checkmark
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F3220))
                            .border(2.dp, AccentGreen, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Success",
                            tint = AccentGreen,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Title & Subtitle
                Text(
                    text = state.currentStepTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (state.isCompleted) AccentGreen else TextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = state.currentStepDesc,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Real-time Status Badge & Progress Bar Container
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF181824))
                        .border(1.dp, Color(0xFF28283C), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    // Status Label Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (state.isCompleted) AccentGreen else TikTokCyan)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (state.isCompleted)
                                    (if (isIndonesian) "STATUS: 4K AI SELESAI" else "STATUS: 4K AI COMPLETED")
                                else
                                    (if (isIndonesian) "STATUS: PROSES 4K AI AKTIF" else "STATUS: 4K AI ENHANCING"),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (state.isCompleted) AccentGreen else TikTokCyan,
                                modifier = Modifier.testTag("ai_process_status_label")
                            )
                        }

                        Text(
                            text = "${(state.progress * 100).toInt()}%",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (state.isCompleted) AccentGreen else TikTokPink,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.testTag("ai_process_percentage_label")
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Progress Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Color(0xFF262638))
                            .testTag("ai_process_progress_bar")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(fraction = state.progress.coerceIn(0f, 1f))
                                .clip(RoundedCornerShape(5.dp))
                                .background(
                                    if (state.isCompleted)
                                        Brush.horizontalGradient(listOf(AccentGreen, TikTokCyan))
                                    else
                                        TikTokGradient
                                )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Detailed Live Status Label & ETA
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (state.isCompleted)
                                (if (isIndonesian) "✔ Siap diunggah dalam resolusi 4K Ultra HD" else "✔ Ready to upload in 4K Ultra HD")
                            else
                                state.currentStepTitle,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary,
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .testTag("ai_process_detail_status")
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (state.isCompleted)
                                (if (isIndonesian) "100% Selesai" else "100% Done")
                            else
                                "ETA: ${state.etaSeconds} ${if (isIndonesian) "dtk" else "sec"}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextMuted,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                // If completed, show summary results grid
                if (state.isCompleted && state.result != null) {
                    val result = state.result
                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A28)),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, TikTokBorder, RoundedCornerShape(14.dp))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            Text(
                                text = if (isIndonesian) "Perbandingan Kualitas:" else "Quality Comparison:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = TikTokCyan
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            ResultRowItem(
                                label = if (isIndonesian) "Resolusi" else "Resolution",
                                before = result.originalResolution,
                                after = result.enhancedResolution,
                                highlightAfter = true
                            )
                            ResultRowItem(
                                label = "Bitrate",
                                before = result.originalBitrate,
                                after = result.enhancedBitrate,
                                highlightAfter = true
                            )
                            ResultRowItem(
                                label = "Codec",
                                before = "H.264 / Standard",
                                after = "HEVC H.265 (Pro)",
                                highlightAfter = true
                            )
                            ResultRowItem(
                                label = "Color Space",
                                before = "sRGB Default",
                                after = "BT.709 Lossless",
                                highlightAfter = true
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // System Logs Box
                val listState = rememberLazyListState()
                LaunchedEffect(state.logs.size) {
                    if (state.logs.isNotEmpty()) {
                        listState.animateScrollToItem(state.logs.size - 1)
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(86.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF09090D))
                        .border(1.dp, Color(0xFF22222E), RoundedCornerShape(10.dp))
                        .padding(8.dp)
                ) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(state.logs) { log ->
                            Row(modifier = Modifier.padding(vertical = 1.dp)) {
                                Text(
                                    text = "[${log.timestamp}] ",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = Color(0xFF666677)
                                )
                                Text(
                                    text = log.message,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = when {
                                        log.isSuccess -> AccentGreen
                                        log.isHighlight -> TikTokCyan
                                        else -> Color(0xFF90E090)
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Actions Bottom
                if (state.isCompleted) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Share to TikTok
                        Button(
                            onClick = onShareTikTok,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("share_to_tiktok_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(46.dp)
                                    .background(TikTokGradient, RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isIndonesian) "Publikasikan ke TikTok / Reels" else "Publish to TikTok / Reels",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onSaveGallery,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                                    .testTag("save_gallery_modal_btn"),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = TextPrimary
                                ),
                                border = ButtonDefaults.outlinedButtonBorder.copy(
                                    brush = Brush.linearGradient(listOf(TikTokBorder, TikTokBorder))
                                ),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Download,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = TikTokCyan
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isIndonesian) "Simpan" else "Save",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            Button(
                                onClick = onClose,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(40.dp)
                                    .testTag("close_processing_modal_btn"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF282838),
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = if (isIndonesian) "Tutup" else "Close",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ResultRowItem(
    label: String,
    before: String,
    after: String,
    highlightAfter: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = TextSecondary,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = before,
            fontSize = 10.sp,
            color = TextMuted,
            modifier = Modifier.weight(1.2f),
            textAlign = TextAlign.Center
        )
        Text(
            text = "➔ $after",
            fontSize = 11.sp,
            fontWeight = if (highlightAfter) FontWeight.Bold else FontWeight.Normal,
            color = if (highlightAfter) AccentGreen else TextPrimary,
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.End
        )
    }
}

fun getIconForStage(iconName: String): ImageVector {
    return when (iconName) {
        "FileCheck" -> Icons.Default.FileDownloadDone
        "Sparkles" -> Icons.Default.AutoAwesome
        "Image" -> Icons.Default.Image
        "Tune" -> Icons.Default.Tune
        "Display" -> Icons.Default.DisplaySettings
        "CloudUpload" -> Icons.Default.CloudUpload
        else -> Icons.Default.AutoAwesome
    }
}
