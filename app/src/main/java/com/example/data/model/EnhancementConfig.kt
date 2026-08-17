package com.example.data.model

data class EnhancementConfig(
    val aiVideoEnhance: Boolean = true,
    val aiImageEnhance: Boolean = false,
    val upscale4K: Boolean = true,
    val targetResolution: TargetResolution = TargetResolution.UHD_4K,
    val targetBitrateMbps: Int = 45,
    val overrideOriginal: Boolean = true,
    val bypassCompression: Boolean = true,
    val audioBoost320k: Boolean = true,
    val colorRec709Fix: Boolean = true,
    val denoiseLevel: Float = 0.75f,
    val sharpnessLevel: Float = 0.85f,
    val stabilization: Boolean = true,
    val selectedPreset: PresetProfile = PresetProfile.TIKTOK_4K_ULTRA
)

enum class TargetResolution(val label: String, val width: Int, val height: Int) {
    FHD_1080P("1080p (1080x1920) 60FPS", 1080, 1920),
    QHD_2K("2K (1440x2560) High Bitrate", 1440, 2560),
    UHD_4K("4K Ultra HD (2160x3840) H.265", 2160, 3840),
    ORIGINAL_MAX("Original Max + Lossless", 0, 0)
}

enum class PresetProfile(val title: String, val description: String, val iconName: String) {
    TIKTOK_4K_ULTRA(
        title = "TikTok 4K Ultra",
        description = "Bypass TikTok compression algorithm with H.265 2160p at 50Mbps.",
        iconName = "Sparkles"
    ),
    TIKTOK_60FPS_SMOOTH(
        title = "60 FPS Smooth Flow",
        description = "Interpolate frames and stabilize motion for dance & action reels.",
        iconName = "Speed"
    ),
    CINEMATIC_VLOG(
        title = "Cinematic Color Grade",
        description = "Rec.709 color gamut correction, HDR tone mapping, and audio 320k boost.",
        iconName = "Movie"
    ),
    PHOTO_CAROUSEL_HD(
        title = "Photo Carousel Pro",
        description = "Super-resolution 4x upscale for crisp text and zero blur in slideshows.",
        iconName = "Photo"
    ),
    CUSTOM(
        title = "Custom Manual",
        description = "Manual configuration for fine-grained bitrate & filter control.",
        iconName = "Tune"
    )
}
