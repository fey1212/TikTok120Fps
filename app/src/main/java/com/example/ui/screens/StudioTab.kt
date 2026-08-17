package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.EnhancementConfig
import com.example.data.model.MediaModel
import com.example.data.model.PresetProfile
import com.example.ui.components.DropzoneCard
import com.example.ui.components.EnhancementOptionsCard
import com.example.ui.theme.AccentGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokDark
import com.example.ui.theme.TikTokGradient
import com.example.ui.theme.TikTokPink

@Composable
fun StudioTab(
    selectedMedia: MediaModel?,
    config: EnhancementConfig,
    isIndonesian: Boolean,
    onPickMedia: () -> Unit,
    onRemoveMedia: () -> Unit,
    onOpenSamples: () -> Unit,
    onToggleVideo: (Boolean) -> Unit,
    onToggleImage: (Boolean) -> Unit,
    onToggle4K: (Boolean) -> Unit,
    onApplyPreset: (PresetProfile) -> Unit,
    onToggleOverrideOriginal: (Boolean) -> Unit,
    onUpdateBitrate: (Int) -> Unit,
    onToggleAudioBoost: (Boolean) -> Unit,
    onToggleColorFix: (Boolean) -> Unit,
    onToggleStabilization: (Boolean) -> Unit,
    onStartProcessing: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(TikTokDark)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hero Visual Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(115.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(1.dp, TikTokBorder, RoundedCornerShape(16.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.hero_banner_1786901110712),
                contentDescription = "TikTok HD Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xDD0E0E12),
                                Color(0x880E0E12),
                                Color(0x660E0E12)
                            )
                        )
                    )
                    .padding(14.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Column(modifier = Modifier.fillMaxWidth(0.85f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = null,
                            tint = TikTokPink,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isIndonesian) "HD LOSSLESS ENGINE" else "HD LOSSLESS ENGINE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TikTokPink
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isIndonesian) "Upload Tanpa Kompresi" else "Upload Without Compression",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary
                    )
                    Text(
                        text = if (isIndonesian)
                            "Tingkatkan resolusi & kualitas video TikTok Anda maksimal."
                        else
                            "Upscale video to maximum resolution & bypass TikTok compression.",
                        fontSize = 11.sp,
                        color = TextSecondary,
                        lineHeight = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Upload Dropzone
        DropzoneCard(
            selectedMedia = selectedMedia,
            isIndonesian = isIndonesian,
            onPickMedia = onPickMedia,
            onRemoveMedia = onRemoveMedia,
            onOpenSamples = onOpenSamples
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Enhancement Options Card
        EnhancementOptionsCard(
            config = config,
            mediaType = selectedMedia?.mediaType,
            isIndonesian = isIndonesian,
            onToggleVideo = onToggleVideo,
            onToggleImage = onToggleImage,
            onToggle4K = onToggle4K,
            onApplyPreset = onApplyPreset,
            onToggleOverrideOriginal = onToggleOverrideOriginal,
            onUpdateBitrate = onUpdateBitrate,
            onToggleAudioBoost = onToggleAudioBoost,
            onToggleColorFix = onToggleColorFix,
            onToggleStabilization = onToggleStabilization
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Process & Upload Action Button
        val isReady = selectedMedia != null
        Button(
            onClick = {
                if (isReady) onStartProcessing()
            },
            enabled = isReady,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("start_process_and_upload_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isReady) Color.Transparent else Color(0xFF222230),
                disabledContainerColor = Color(0xFF222230),
                disabledContentColor = TextMuted
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(
                        if (isReady) Modifier.background(
                            TikTokGradient,
                            RoundedCornerShape(14.dp)
                        ) else Modifier
                    ),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = if (isReady) Color.White else TextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isIndonesian) "Mulai Proses & Upload HD" else "Start HD Process & Upload",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isReady) Color.White else TextMuted
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = if (isReady) Color.White else TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Helper text below button
        Text(
            text = if (isReady) {
                if (isIndonesian)
                    "✔ File siap. Pilih opsi peningkatan dan klik tombol di atas."
                else
                    "✔ File ready. Choose enhancement options and tap the button above."
            } else {
                if (isIndonesian)
                    "Silakan pilih atau muat file terlebih dahulu untuk memulai."
                else
                    "Please select or load a media file first to begin."
            },
            fontSize = 11.sp,
            color = if (isReady) AccentGreen else TextMuted,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}
