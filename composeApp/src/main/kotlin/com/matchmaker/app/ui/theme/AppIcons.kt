package com.matchmaker.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Lightweight inline vector icons replacing `material-icons-extended`
 * to eliminate ~25 MB of unused icon bytecode from the APK.
 */
object AppIcons {
    val Shuffle: ImageVector by lazy {
        vector("Shuffle") {
            moveTo(10.59f, 9.17f); lineTo(5.41f, 4f); lineTo(4f, 5.41f); lineTo(9.17f, 10.58f); lineTo(10.59f, 9.17f); close()
            moveTo(14.5f, 4f); lineToRelative(2.04f, 2.04f); lineTo(4f, 18.59f); lineTo(5.41f, 20f); lineTo(17.96f, 7.46f); lineTo(20f, 9.5f); lineTo(20f, 4f); lineToRelative(-5.5f, 0f); close()
            moveTo(14.83f, 13.41f); lineToRelative(-1.41f, 1.41f); lineToRelative(3.13f, 3.13f); lineTo(14.5f, 20f); lineTo(20f, 20f); lineToRelative(0f, -5.5f); lineToRelative(-2.04f, 2.04f); lineToRelative(-3.13f, -3.13f); close()
        }
    }

    val Checkroom: ImageVector by lazy {
        vector("Checkroom") {
            moveTo(21.6f, 18.2f); lineTo(13f, 11.75f); verticalLineToRelative(-0.91f)
            curveToRelative(1.65f, -0.49f, 2.8f, -2.17f, 2.43f, -4.05f)
            curveToRelative(-0.26f, -1.31f, -1.3f, -2.4f, -2.61f, -2.7f)
            curveTo(10.54f, 3.57f, 8.5f, 5.3f, 8.5f, 7.5f); horizontalLineToRelative(2f)
            curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
            reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
            curveToRelative(0f, 0.84f, -0.69f, 1.52f, -1.53f, 1.5f)
            curveTo(11.43f, 8.99f, 11f, 9.45f, 11f, 9.99f); verticalLineToRelative(1.76f)
            lineTo(2.4f, 18.2f); curveTo(1.63f, 18.78f, 2.04f, 20f, 3f, 20f)
            horizontalLineToRelative(9f); horizontalLineToRelative(9f)
            curveTo(21.96f, 20f, 22.37f, 18.78f, 21.6f, 18.2f); close()
            moveTo(6f, 18f); lineToRelative(6f, -4.5f); lineToRelative(6f, 4.5f); horizontalLineTo(6f); close()
        }
    }

    val Style: ImageVector by lazy {
        vector("Style") {
            moveTo(2.53f, 19.65f); lineToRelative(1.34f, 0.56f); verticalLineToRelative(-9.03f); lineToRelative(-2.43f, 5.86f)
            curveToRelative(-0.41f, 1.02f, 0.08f, 2.19f, 1.09f, 2.61f); close()
            moveTo(22.03f, 15.95f); lineTo(17.07f, 3.98f)
            curveToRelative(-0.31f, -0.75f, -1.04f, -1.21f, -1.81f, -1.23f)
            curveToRelative(-0.26f, 0f, -0.53f, 0.04f, -0.79f, 0.15f); lineTo(7.1f, 5.95f)
            curveToRelative(-0.75f, 0.31f, -1.21f, 1.03f, -1.23f, 1.8f)
            curveToRelative(-0.01f, 0.27f, 0.04f, 0.54f, 0.15f, 0.8f); lineToRelative(4.96f, 11.97f)
            curveToRelative(0.31f, 0.76f, 1.05f, 1.22f, 1.83f, 1.23f)
            curveToRelative(0.26f, 0f, 0.52f, -0.05f, 0.77f, -0.15f); lineToRelative(7.36f, -3.05f)
            curveToRelative(1.02f, -0.42f, 1.51f, -1.59f, 1.09f, -2.6f); close()
        }
    }

    val Calendar: ImageVector by lazy {
        vector("Calendar") {
            moveTo(19f, 4f); horizontalLineToRelative(-1f); verticalLineTo(2f); horizontalLineToRelative(-2f); verticalLineToRelative(2f)
            horizontalLineTo(8f); verticalLineTo(2f); horizontalLineTo(6f); verticalLineToRelative(2f); horizontalLineTo(5f)
            curveToRelative(-1.11f, 0f, -1.99f, 0.9f, -1.99f, 2f); lineTo(3f, 20f)
            curveToRelative(0f, 1.1f, 0.89f, 2f, 2f, 2f); horizontalLineToRelative(14f)
            curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f); verticalLineTo(6f)
            curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f); close()
            moveTo(19f, 20f); horizontalLineTo(5f); verticalLineTo(10f); horizontalLineToRelative(14f); verticalLineToRelative(10f); close()
        }
    }

    val Palette: ImageVector by lazy {
        vector("Palette") {
            moveTo(12f, 2f); curveTo(6.49f, 2f, 2f, 6.49f, 2f, 12f); reflectiveCurveToRelative(4.49f, 10f, 10f, 10f)
            curveToRelative(1.38f, 0f, 2.5f, -1.12f, 2.5f, -2.5f); curveToRelative(0f, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f)
            curveToRelative(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f); curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
            horizontalLineTo(16f); curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f); curveTo(22f, 6.04f, 17.51f, 2f, 12f, 2f); close()
        }
    }

    val Sparkle: ImageVector by lazy {
        vector("Sparkle") {
            moveTo(12f, 2f); lineToRelative(2.4f, 7.2f); lineTo(22f, 12f); lineToRelative(-7.6f, 2.8f)
            lineTo(12f, 22f); lineToRelative(-2.4f, -7.2f); lineTo(2f, 12f); lineToRelative(7.6f, -2.8f); close()
        }
    }

    val FilterList: ImageVector by lazy {
        vector("FilterList") {
            moveTo(10f, 18f); horizontalLineToRelative(4f); verticalLineToRelative(-2f); horizontalLineToRelative(-4f); verticalLineToRelative(2f); close()
            moveTo(3f, 6f); verticalLineToRelative(2f); horizontalLineToRelative(18f); verticalLineTo(6f); horizontalLineTo(3f); close()
            moveTo(6f, 13f); horizontalLineToRelative(12f); verticalLineToRelative(-2f); horizontalLineTo(6f); verticalLineToRelative(2f); close()
        }
    }

    val ChevronLeft: ImageVector by lazy {
        vector("ChevronLeft") {
            moveTo(15.41f, 7.41f); lineTo(14f, 6f); lineToRelative(-6f, 6f); lineToRelative(6f, 6f); lineToRelative(1.41f, -1.41f); lineTo(10.83f, 12f); close()
        }
    }

    val ChevronRight: ImageVector by lazy {
        vector("ChevronRight") {
            moveTo(10f, 6f); lineTo(8.59f, 7.41f); lineTo(13.17f, 12f); lineToRelative(-4.58f, 4.59f); lineTo(10f, 18f); lineToRelative(6f, -6f); close()
        }
    }

    val LockOpen: ImageVector by lazy {
        vector("LockOpen") {
            moveTo(12f, 17f); curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f); reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
            reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f); reflectiveCurveToRelative(0.9f, 2f, 2f, 2f); close()
            moveTo(18f, 8f); horizontalLineToRelative(-1f); verticalLineTo(6f)
            curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f); reflectiveCurveTo(7f, 3.24f, 7f, 6f); horizontalLineToRelative(1.9f)
            curveToRelative(0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f); reflectiveCurveToRelative(3.1f, 1.39f, 3.1f, 3.1f); verticalLineToRelative(2f)
            horizontalLineTo(6f); curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f); verticalLineToRelative(10f)
            curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f); horizontalLineToRelative(12f)
            curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f); verticalLineTo(10f); curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f); close()
        }
    }

    val AddPhoto: ImageVector by lazy {
        vector("AddPhoto") {
            moveTo(21f, 19f); verticalLineTo(5f); curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f); horizontalLineTo(5f)
            curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f); verticalLineToRelative(14f); curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
            horizontalLineToRelative(14f); curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f); close()
            moveTo(8.5f, 13.5f); lineToRelative(2.5f, 3.01f); lineTo(14.5f, 12f); lineToRelative(4.5f, 6f); horizontalLineTo(5f); lineToRelative(3.5f, -4.5f); close()
        }
    }

    val CircleOutline: ImageVector by lazy {
        vector("CircleOutline") {
            moveTo(12f, 2f); curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f); reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
            reflectiveCurveToRelative(10f, -4.48f, 10f, -10f); reflectiveCurveTo(17.52f, 2f, 12f, 2f); close()
            moveTo(12f, 20f); curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f); reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
            reflectiveCurveToRelative(8f, 3.58f, 8f, 8f); reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f); close()
        }
    }

    private fun vector(
        name: String,
        builder: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit
    ): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).path(fill = SolidColor(Color.Black), pathBuilder = builder).build()
}
