package com.matchmaker.shared.platform

actual class BackgroundRemover actual constructor() {
    actual suspend fun removeBackground(
        localUri: String,
        apiKey: String?
    ): BackgroundRemovalResult {
        // TODO: Integrate Vision VNGenerateForegroundInstanceMaskRequest on iOS 17+.
        return BackgroundRemovalResult(
            uri = localUri,
            isTransparentCutout = false,
            width = 0,
            height = 0
        )
    }
}
