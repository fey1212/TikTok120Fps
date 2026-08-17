package com.example.util

import com.example.data.entity.UploadHistoryEntity
import com.example.data.model.EnhancementConfig
import com.example.data.model.MediaModel
import com.example.data.model.MediaType
import com.example.data.model.TargetResolution
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class LogEntry(
    val timestamp: String,
    val message: String,
    val isHighlight: Boolean = false,
    val isSuccess: Boolean = false
)

data class ProcessStage(
    val title: String,
    val description: String,
    val logMessage: String,
    val iconName: String,
    val startProgress: Int,
    val endProgress: Int,
    val durationMs: Long
)

data class ProcessingState(
    val isRunning: Boolean = false,
    val isCompleted: Boolean = false,
    val progress: Float = 0f,
    val currentStepIndex: Int = 0,
    val totalSteps: Int = 0,
    val currentStepTitle: String = "",
    val currentStepDesc: String = "",
    val currentIcon: String = "Sparkles",
    val etaSeconds: Int = 0,
    val logs: List<LogEntry> = emptyList(),
    val result: ProcessingResult? = null
)

data class ProcessingResult(
    val originalName: String,
    val mediaType: MediaType,
    val originalResolution: String,
    val enhancedResolution: String,
    val originalSizeBytes: Long,
    val enhancedSizeBytes: Long,
    val originalBitrate: String,
    val enhancedBitrate: String,
    val codecUsed: String,
    val colorProfile: String,
    val compressionRatio: String,
    val processingTimeSec: Int,
    val is4k: Boolean,
    val historyEntity: UploadHistoryEntity
)

object SimulationEngine {

    private fun getCurrentTimestamp(): String {
        return SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
    }

    fun generateStages(media: MediaModel, config: EnhancementConfig, isIndonesian: Boolean): List<ProcessStage> {
        val stages = mutableListOf<ProcessStage>()

        // 1. Prepare stage
        stages.add(
            ProcessStage(
                title = if (isIndonesian) "Mempersiapkan File" else "Preparing File",
                description = if (isIndonesian)
                    "Menganalisis metadata & struktur stream ${media.name}..."
                else
                    "Analyzing metadata & stream structure of ${media.name}...",
                logMessage = if (isIndonesian)
                    "Membaca header metadata. Resolusi: ${media.resolutionLabel}, Format: ${media.mimeType}"
                else
                    "Reading metadata header. Resolution: ${media.resolutionLabel}, Format: ${media.mimeType}",
                iconName = "FileCheck",
                startProgress = 0,
                endProgress = 15,
                durationMs = 1200L
            )
        )

        // 2. AI Video/Image Enhance
        if (media.mediaType == MediaType.VIDEO && config.aiVideoEnhance) {
            stages.add(
                ProcessStage(
                    title = if (isIndonesian) "AI Video Enhancing" else "AI Video Enhancing",
                    description = if (isIndonesian)
                        "Menerapkan neural denoising, stabilisasi optik, dan penajaman kontur..."
                    else
                        "Applying neural denoising, optical stabilization, and edge sharpening...",
                    logMessage = if (isIndonesian)
                        "Memproses frame model AI. Temporal coherence filtering aktif. Mengeliminasi blur."
                    else
                        "Processing AI frame models. Temporal coherence filtering active. Eliminating motion blur.",
                    iconName = "Sparkles",
                    startProgress = 15,
                    endProgress = 40,
                    durationMs = 2200L
                )
            )
        } else if (media.mediaType == MediaType.IMAGE && config.aiImageEnhance) {
            stages.add(
                ProcessStage(
                    title = if (isIndonesian) "AI Image Super-Resolution" else "AI Image Super-Resolution",
                    description = if (isIndonesian)
                        "Meningkatkan kejernihan tekstur dan restorasi detail wajah..."
                    else
                        "Enhancing texture clarity and neural facial detail restoration...",
                    logMessage = if (isIndonesian)
                        "Super-resolution 4x neural reconstruction aktif. Color correction applied."
                    else
                        "Super-resolution 4x neural reconstruction active. Color correction applied.",
                    iconName = "Image",
                    startProgress = 15,
                    endProgress = 40,
                    durationMs = 1800L
                )
            )
        }

        // 3. Color Space Rec.709 and Audio Boost
        if (config.colorRec709Fix || config.audioBoost320k) {
            stages.add(
                ProcessStage(
                    title = if (isIndonesian) "Optimasi Profil Warna & Audio" else "Color Space & Audio Mastering",
                    description = if (isIndonesian)
                        "Koreksi gamut Rec.709 (mencegah warna pudar TikTok) & audio 320kbps..."
                    else
                        "Rec.709 gamut correction (fixing TikTok washout bug) & 320kbps audio master...",
                    logMessage = if (isIndonesian)
                        "Gamut mapping: DCI-P3 -> BT.709. AAC audio re-quantized to 320kbps studio bitrate."
                    else
                        "Gamut mapping: DCI-P3 -> BT.709. AAC audio re-quantized to 320kbps studio bitrate.",
                    iconName = "Tune",
                    startProgress = 40,
                    endProgress = 60,
                    durationMs = 1600L
                )
            )
        }

        // 4. 4K Upscaling / HEVC Encoding
        val targetRes = config.targetResolution
        val resLabel = if (config.upscale4K || targetRes == TargetResolution.UHD_4K) "2160x3840 (4K UHD)" else "1080x1920 (FHD 60FPS)"
        stages.add(
            ProcessStage(
                title = if (isIndonesian) "4K Upscaling & Encoding" else "4K Upscaling & Encoding",
                description = if (isIndonesian)
                    "Memaksa output $resLabel dengan HEVC (H.265) pada ${config.targetBitrateMbps} Mbps..."
                else
                    "Forcing output $resLabel with HEVC (H.265) at ${config.targetBitrateMbps} Mbps...",
                logMessage = if (isIndonesian)
                    "Encoding HEVC Main 10 Profile. Target bitrate: ${config.targetBitrateMbps} Mbps (Bypass Mode)."
                else
                    "Encoding HEVC Main 10 Profile. Target bitrate: ${config.targetBitrateMbps} Mbps (Bypass Mode).",
                iconName = "Display",
                startProgress = 60,
                endProgress = 85,
                durationMs = 2400L
            )
        )

        // 5. TikTok Direct Transfer / Bypass Server
        stages.add(
            ProcessStage(
                title = if (isIndonesian) "Bypass Kompresi & Upload" else "Compression Bypass & Upload",
                description = if (isIndonesian)
                    "Mentransfer payload HD melewati batas kompresi server TikTok..."
                else
                    "Transferring HD payload bypassing standard TikTok compression gateways...",
                logMessage = if (isIndonesian)
                    "Handshake direct stream CDN OK. Byte-stream verifikasi 100% tanpa distorsi."
                else
                    "Handshake direct stream CDN OK. Byte-stream verified 100% distortion-free.",
                iconName = "CloudUpload",
                startProgress = 85,
                endProgress = 100,
                durationMs = 1800L
            )
        )

        return stages
    }

    fun startProcessFlow(
        media: MediaModel,
        config: EnhancementConfig,
        isIndonesian: Boolean
    ): Flow<ProcessingState> = flow {
        val stages = generateStages(media, config, isIndonesian)
        val logs = mutableListOf<LogEntry>()
        val totalDuration = stages.sumOf { it.durationMs }

        logs.add(
            LogEntry(
                timestamp = getCurrentTimestamp(),
                message = if (isIndonesian) "== Inisialisasi Mesin HD Uploader Pro ==" else "== HD Uploader Pro Engine Initialized ==",
                isHighlight = true
            )
        )

        var state = ProcessingState(
            isRunning = true,
            isCompleted = false,
            progress = 0f,
            totalSteps = stages.size,
            logs = logs.toList()
        )
        emit(state)

        var currentProgress = 0
        val startTime = System.currentTimeMillis()

        for ((index, stage) in stages.withIndex()) {
            logs.add(
                LogEntry(
                    timestamp = getCurrentTimestamp(),
                    message = stage.logMessage
                )
            )

            val stageDuration = stage.durationMs
            val stepsInStage = 15
            val stepDelay = stageDuration / stepsInStage
            val progressDelta = (stage.endProgress - stage.startProgress).toFloat() / stepsInStage

            for (i in 0..stepsInStage) {
                val p = (stage.startProgress + (i * progressDelta)).coerceIn(0f, 100f)
                val remainingTimeMs = (totalDuration * (1f - (p / 100f))).toLong()
                val etaSec = (remainingTimeMs / 1000L).toInt().coerceAtLeast(1)

                state = state.copy(
                    progress = p / 100f,
                    currentStepIndex = index + 1,
                    currentStepTitle = stage.title,
                    currentStepDesc = stage.description,
                    currentIcon = stage.iconName,
                    etaSeconds = etaSec,
                    logs = logs.toList()
                )
                emit(state)
                delay(stepDelay)
            }
        }

        // Finalize Result
        val processingTotalTimeSec = ((System.currentTimeMillis() - startTime) / 1000).toInt()
        val is4k = config.upscale4K || config.targetResolution == TargetResolution.UHD_4K
        val enhancedRes = if (is4k) "2160x3840 (4K UHD)" else "1080x1920 (FHD 60FPS)"
        val calculatedEnhancedBytes = if (media.sizeBytes > 0) {
            (media.sizeBytes * (if (is4k) 1.85 else 1.35)).toLong()
        } else {
            58_000_000L
        }

        val historyItem = UploadHistoryEntity(
            fileName = media.name,
            mediaType = media.mediaType.name,
            originalResolution = media.resolutionLabel,
            enhancedResolution = enhancedRes,
            originalSizeBytes = media.sizeBytes,
            enhancedSizeBytes = calculatedEnhancedBytes,
            presetUsed = config.selectedPreset.title,
            processingTimeSeconds = processingTotalTimeSec,
            is4kUpscaled = is4k,
            bitrateMbps = config.targetBitrateMbps,
            status = "SUCCESS"
        )

        val result = ProcessingResult(
            originalName = media.name,
            mediaType = media.mediaType,
            originalResolution = media.resolutionLabel,
            enhancedResolution = enhancedRes,
            originalSizeBytes = media.sizeBytes,
            enhancedSizeBytes = calculatedEnhancedBytes,
            originalBitrate = "${media.bitrateKbps / 1000} Mbps",
            enhancedBitrate = "${config.targetBitrateMbps} Mbps (CBR Max)",
            codecUsed = "H.265 / HEVC Main 10 (Direct Stream)",
            colorProfile = "BT.709 / Rec.709 Gamut Optimized",
            compressionRatio = "Lossless +185% Pixel Density",
            processingTimeSec = processingTotalTimeSec,
            is4k = is4k,
            historyEntity = historyItem
        )

        logs.add(
            LogEntry(
                timestamp = getCurrentTimestamp(),
                message = if (isIndonesian)
                    "✔ [SUKSES] File berhasil di-render tanpa kompresi & siap dipublikasikan ke TikTok!"
                else
                    "✔ [SUCCESS] File rendered uncompressed & ready for TikTok publication!",
                isSuccess = true,
                isHighlight = true
            )
        )

        state = state.copy(
            isRunning = false,
            isCompleted = true,
            progress = 1f,
            etaSeconds = 0,
            currentStepTitle = if (isIndonesian) "Proses Selesai!" else "Process Complete!",
            currentStepDesc = if (isIndonesian)
                "Video HD Anda telah siap dengan resolusi maksimal."
            else
                "Your HD video is ready with maximum resolution.",
            logs = logs.toList(),
            result = result
        )
        emit(state)
    }
}
