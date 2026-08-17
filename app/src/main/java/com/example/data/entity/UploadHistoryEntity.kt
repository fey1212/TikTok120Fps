package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "upload_history")
data class UploadHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fileName: String,
    val mediaType: String, // "VIDEO" or "IMAGE"
    val originalResolution: String,
    val enhancedResolution: String,
    val originalSizeBytes: Long,
    val enhancedSizeBytes: Long,
    val presetUsed: String,
    val processingTimeSeconds: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val is4kUpscaled: Boolean,
    val bitrateMbps: Int,
    val status: String = "SUCCESS", // "SUCCESS", "EXPORTED", "UPLOADED"
    val shareTarget: String? = null
)
