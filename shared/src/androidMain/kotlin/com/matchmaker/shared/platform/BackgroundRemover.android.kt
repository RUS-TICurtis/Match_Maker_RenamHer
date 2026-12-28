package com.matchmaker.shared.platform

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

actual class BackgroundRemover actual constructor() {
    actual suspend fun removeBackground(
        localUri: String,
        apiKey: String?
    ): BackgroundRemovalResult = withContext(Dispatchers.IO) {
        try {
            val sourcePath = localUri.removePrefix("file://")
            val sourceFile = File(sourcePath)
            if (!sourceFile.exists()) {
                return@withContext BackgroundRemovalResult(
                    uri = localUri,
                    isTransparentCutout = false,
                    width = 0,
                    height = 0,
                    error = "Source file not found"
                )
            }

            // Downsample to max 1080px wide to avoid memory spikes (mirrors background-removal.ts)
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(sourceFile.absolutePath, bounds)
            val sampleSize = computeInSampleSize(bounds.outWidth, maxWidth = 1080)
            val bitmap = BitmapFactory.decodeFile(
                sourceFile.absolutePath,
                BitmapFactory.Options().apply { inSampleSize = sampleSize }
            ) ?: return@withContext BackgroundRemovalResult(
                uri = localUri,
                isTransparentCutout = false,
                width = 0,
                height = 0,
                error = "Failed to decode image"
            )

            val outDir = File(sourceFile.parentFile, "wardrobe_cutouts").apply { mkdirs() }
            val destFile = File(outDir, "cutout_${System.currentTimeMillis()}.png")

            val pngBytes = ByteArrayOutputStream().use { bos ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, bos)
                bos.toByteArray()
            }

            // If Remove.bg API key provided, perform deterministic alpha-mask cutout
            if (!apiKey.isNullOrBlank()) {
                val cutout = uploadToRemoveBg(pngBytes, apiKey)
                if (cutout != null) {
                    destFile.writeBytes(cutout)
                    return@withContext BackgroundRemovalResult(
                        uri = destFile.toURI().toString(),
                        isTransparentCutout = true,
                        width = bitmap.width,
                        height = bitmap.height
                    )
                }
            }

            // Offline fallback: save downsampled PNG locally
            destFile.writeBytes(pngBytes)
            BackgroundRemovalResult(
                uri = destFile.toURI().toString(),
                isTransparentCutout = false,
                width = bitmap.width,
                height = bitmap.height
            )
        } catch (e: Exception) {
            BackgroundRemovalResult(
                uri = localUri,
                isTransparentCutout = false,
                width = 0,
                height = 0,
                error = e.message ?: "Unknown background removal error"
            )
        }
    }

    private fun computeInSampleSize(width: Int, maxWidth: Int): Int {
        var sample = 1
        while (width / sample > maxWidth) {
            sample *= 2
        }
        return sample
    }

    private fun uploadToRemoveBg(pngBytes: ByteArray, apiKey: String): ByteArray? {
        val boundary = "----MatchMakerBoundary${System.currentTimeMillis()}"
        val connection = (URL("https://api.remove.bg/v1.0/removebg").openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            doOutput = true
            setRequestProperty("X-Api-Key", apiKey)
            setRequestProperty("Content-Type", "multipart/form-data; boundary=$boundary")
        }

        return try {
            DataOutputStream(connection.outputStream).use { out ->
                out.writeBytes("--$boundary\r\n")
                out.writeBytes("Content-Disposition: form-data; name=\"size\"\r\n\r\nauto\r\n")
                out.writeBytes("--$boundary\r\n")
                out.writeBytes("Content-Disposition: form-data; name=\"format\"\r\n\r\npng\r\n")
                out.writeBytes("--$boundary\r\n")
                out.writeBytes("Content-Disposition: form-data; name=\"image_file\"; filename=\"item.png\"\r\n")
                out.writeBytes("Content-Type: image/png\r\n\r\n")
                out.write(pngBytes)
                out.writeBytes("\r\n--$boundary--\r\n")
                out.flush()
            }
            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream.use { it.readBytes() }
            } else {
                null
            }
        } finally {
            connection.disconnect()
        }
    }
}
