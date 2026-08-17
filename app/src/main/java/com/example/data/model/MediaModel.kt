package com.example.data.model

import android.net.Uri

enum class MediaType {
    VIDEO,
    IMAGE
}

data class MediaModel(
    val uri: Uri? = null,
    val name: String,
    val sizeBytes: Long,
    val mimeType: String,
    val mediaType: MediaType,
    val width: Int = 0,
    val height: Int = 0,
    val durationMs: Long = 0,
    val frameRate: Int = 30,
    val bitrateKbps: Long = 0,
    val codec: String = "H.264 / AVC",
    val isSample: Boolean = false,
    val sampleResId: Int? = null
) {
    val formattedSize: String
        get() {
            if (sizeBytes <= 0) return "0 B"
            val units = arrayOf("B", "KB", "MB", "GB")
            var size = sizeBytes.toDouble()
            var unitIndex = 0
            while (size >= 1024.0 && unitIndex < units.size - 1) {
                size /= 1024.0
                unitIndex++
            }
            return String.format(java.util.Locale.US, "%.1f %s", size, units[unitIndex])
        }

    val resolutionLabel: String
        get() = if (width > 0 && height > 0) "${width}x${height}" else "1080x1920 (FHD)"

    val durationLabel: String
        get() {
            if (mediaType == MediaType.IMAGE) return "Photo"
            val totalSeconds = durationMs / 1000
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            return String.format(java.util.Locale.US, "%02d:%02d", minutes, seconds)
        }

    val isVerticalAspect: Boolean
        get() = height >= width
}
