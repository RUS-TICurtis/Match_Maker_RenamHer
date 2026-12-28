package com.matchmaker.shared.platform

data class BackgroundRemovalResult(
    val uri: String,
    val isTransparentCutout: Boolean,
    val width: Int,
    val height: Int,
    val error: String? = null
)

expect class BackgroundRemover() {
    /**
     * Platform-native subject segmentation / cutout removal:
     * - Android: ML Kit Subject Segmentation (or offline resize fallback)
     * - iOS: Vision VNGenerateForegroundInstanceMaskRequest
     */
    suspend fun removeBackground(localUri: String, apiKey: String? = null): BackgroundRemovalResult
}
