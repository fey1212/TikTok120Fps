package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MediaModel
import com.example.data.model.MediaType
import com.example.ui.theme.AccentAmber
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DropzoneCard(
    selectedMedia: MediaModel?,
    isIndonesian: Boolean,
    onPickMedia: () -> Unit,
    onRemoveMedia: () -> Unit,
    onOpenSamples: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Main Dropzone Box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(TikTokCardDark)
                .border(
                    width = if (selectedMedia != null) 1.5.dp else 1.5.dp,
                    brush = if (selectedMedia != null) TikTokGradient else Brush.linearGradient(
                        listOf(Color(0xFF3E3E55), Color(0xFF282838))
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                .clickable {
                    if (selectedMedia == null) {
                        onPickMedia()
                    }
                }
                .padding(20.dp)
                .testTag("upload_dropzone_box"),
            contentAlignment = Alignment.Center
        ) {
            if (selectedMedia == null) {
                // Empty state upload prompt
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Upload Icon Circle
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF20202C))
                            .border(1.dp, Color(0xFF35354A), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = "Upload Icon",
                            tint = TikTokCyan,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = if (isIndonesian)
                            "Klik untuk Memilih File Video atau Foto"
                        else
                            "Click to Select Video or Photo File",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (isIndonesian)
                            "Mendukung MP4, MOV, MKV, JPG, PNG (Max 5GB)"
                        else
                            "Supports MP4, MOV, MKV, JPG, PNG (Up to 5GB)",
                        fontSize = 12.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onPickMedia,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2B2B3D),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("browse_file_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.FolderOpen,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = TikTokPink
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isIndonesian) "Buka Galeri" else "Browse Gallery",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        OutlinedButton(
                            onClick = onOpenSamples,
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = TikTokCyan
                            ),
                            border = ButtonDefaults.outlinedButtonBorder.copy(
                                brush = Brush.linearGradient(listOf(TikTokCyan, Color(0xFF007788)))
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("load_sample_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = TikTokCyan
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isIndonesian) "Contoh Demo" else "Demo Media",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            } else {
                // Media Selected Preview
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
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
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (selectedMedia.mediaType == MediaType.VIDEO)
                                            Color(0xFF003038)
                                        else
                                            Color(0xFF38102C)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (selectedMedia.mediaType == MediaType.VIDEO)
                                        Icons.Default.Movie
                                    else
                                        Icons.Default.Image,
                                    contentDescription = "Media Type",
                                    tint = if (selectedMedia.mediaType == MediaType.VIDEO)
                                        TikTokCyan
                                    else
                                        TikTokPink,
                                    modifier = Modifier.size(26.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = selectedMedia.name,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${selectedMedia.formattedSize} • ${selectedMedia.mimeType}",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        // Remove button
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF3A1820))
                                .clickable { onRemoveMedia() }
                                .testTag("remove_selected_file_btn"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Hapus",
                                tint = Color(0xFFFF5252),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Inspection Badges Row
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Resolution Badge
                        BadgeItem(
                            label = if (isIndonesian) "Resolusi" else "Resolution",
                            value = selectedMedia.resolutionLabel,
                            color = TikTokCyan
                        )

                        // Duration Badge if Video
                        if (selectedMedia.mediaType == MediaType.VIDEO) {
                            BadgeItem(
                                label = if (isIndonesian) "Durasi" else "Duration",
                                value = selectedMedia.durationLabel,
                                color = AccentPurple
                            )
                            BadgeItem(
                                label = "FPS",
                                value = "${selectedMedia.frameRate} fps",
                                color = AccentGreen
                            )
                            BadgeItem(
                                label = "Bitrate",
                                value = "${selectedMedia.bitrateKbps / 1000} Mbps",
                                color = AccentAmber
                            )
                        }

                        // Codec / Format Badge
                        BadgeItem(
                            label = "Codec",
                            value = selectedMedia.codec,
                            color = TextSecondary
                        )

                        // Vertical Aspect ratio check
                        if (!selectedMedia.isVerticalAspect && selectedMedia.width > 0) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFF382010))
                                    .border(1.dp, Color(0xFFFF9800), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = AccentAmber,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isIndonesian) "Bukan 9:16 (Auto-Fit Aktif)" else "Not 9:16 (Auto-Fit Active)",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AccentAmber
                                    )
                                }
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFF0F3018))
                                    .border(1.dp, AccentGreen, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "✔ 9:16 TikTok Ratio",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AccentGreen
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Quick action to change media
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = if (isIndonesian) "Ganti File" else "Change File",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TikTokCyan,
                            modifier = Modifier
                                .clickable { onPickMedia() }
                                .padding(4.dp)
                                .testTag("change_file_text_btn")
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BadgeItem(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF222230))
            .border(1.dp, TikTokBorder, RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "$label: ",
                fontSize = 11.sp,
                color = TextMuted,
                fontWeight = FontWeight.Normal
            )
            Text(
                text = value,
                fontSize = 11.sp,
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
