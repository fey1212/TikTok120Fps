package com.example.util

import android.content.Context
import android.graphics.BitmapFactory
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.provider.OpenableColumns
import com.example.data.model.MediaModel
import com.example.data.model.MediaType

object MediaInspector {

    fun inspectUri(context: Context, uri: Uri): MediaModel {
        val contentResolver = context.contentResolver
        val mimeType = contentResolver.getType(uri) ?: "application/octet-stream"
        var name = "media_${System.currentTimeMillis()}"
        var sizeBytes = 0L

        // Query file name & size from ContentResolver
        try {
            contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (cursor.moveToFirst()) {
                    if (nameIndex != -1) name = cursor.getString(nameIndex) ?: name
                    if (sizeIndex != -1) sizeBytes = cursor.getLong(sizeIndex)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        val isImage = mimeType.startsWith("image/") || name.endsWith(".jpg", true) || name.endsWith(".png", true) || name.endsWith(".jpeg", true)
        val isVideo = mimeType.startsWith("video/") || name.endsWith(".mp4", true) || name.endsWith(".mov", true) || name.endsWith(".mkv", true)

        if (isImage) {
            var width = 1080
            var height = 1920
            try {
                contentResolver.openInputStream(uri)?.use { stream ->
                    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                    BitmapFactory.decodeStream(stream, null, options)
                    if (options.outWidth > 0) width = options.outWidth
                    if (options.outHeight > 0) height = options.outHeight
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return MediaModel(
                uri = uri,
                name = name,
                sizeBytes = if (sizeBytes > 0) sizeBytes else 3_450_000L,
                mimeType = mimeType,
                mediaType = MediaType.IMAGE,
                width = width,
                height = height,
                codec = "JPEG / sRGB"
            )
        } else {
            var width = 1080
            var height = 1920
            var durationMs = 15000L
            var bitrateKbps = 12000L
            var codec = "H.264 / AVC"

            val retriever = MediaMetadataRetriever()
            try {
                retriever.setDataSource(context, uri)
                val w = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)?.toIntOrNull()
                val h = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)?.toIntOrNull()
                val d = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull()
                val b = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_BITRATE)?.toLongOrNull()
                val m = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_MIMETYPE)

                if (w != null && w > 0) width = w
                if (h != null && h > 0) height = h
                if (d != null && d > 0) durationMs = d
                if (b != null && b > 0) bitrateKbps = b / 1000
                if (!m.isNullOrBlank()) codec = m
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                try {
                    retriever.release()
                } catch (e: Exception) {
                    // Ignore
                }
            }

            return MediaModel(
                uri = uri,
                name = name,
                sizeBytes = if (sizeBytes > 0) sizeBytes else 28_500_000L,
                mimeType = if (isVideo) mimeType else "video/mp4",
                mediaType = MediaType.VIDEO,
                width = width,
                height = height,
                durationMs = durationMs,
                frameRate = 30,
                bitrateKbps = bitrateKbps,
                codec = codec
            )
        }
    }

    val sampleItems = listOf(
        MediaModel(
            name = "Tokyo_Cyberpunk_Reel_1080p.mp4",
            sizeBytes = 42_500_000L,
            mimeType = "video/mp4",
            mediaType = MediaType.VIDEO,
            width = 1080,
            height = 1920,
            durationMs = 24_000L,
            frameRate = 30,
            bitrateKbps = 14_100L,
            codec = "H.264 / AVC (Standard)",
            isSample = true
        ),
        MediaModel(
            name = "Dance_Challenge_HighSpeed.mov",
            sizeBytes = 68_200_000L,
            mimeType = "video/quicktime",
            mediaType = MediaType.VIDEO,
            width = 1080,
            height = 1920,
            durationMs = 38_000L,
            frameRate = 60,
            bitrateKbps = 18_400L,
            codec = "ProRes / H.264",
            isSample = true
        ),
        MediaModel(
            name = "Aesthetic_Portrait_Slideshow.jpg",
            sizeBytes = 4_800_000L,
            mimeType = "image/jpeg",
            mediaType = MediaType.IMAGE,
            width = 1080,
            height = 1920,
            durationMs = 0L,
            codec = "JPEG (24-bit sRGB)",
            isSample = true
        )
    )
}
