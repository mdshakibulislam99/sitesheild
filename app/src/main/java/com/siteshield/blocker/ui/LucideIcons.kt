package com.siteshield.blocker.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Crisp 24x24 Lucide-style stroke icons (2dp stroke, round caps/joins).
 */
internal object LucideIcons {
    val Plus: ImageVector by lazy {
        lucideIcon("LucidePlus") {
            moveTo(5f, 12f); horizontalLineTo(19f)
            moveTo(12f, 5f); verticalLineTo(19f)
        }
    }

    val Search: ImageVector by lazy {
        lucideIcon("LucideSearch") {
            circle(11f, 11f, 8f)
            moveTo(21f, 21f); lineToRelative(-4.3f, -4.3f)
        }
    }

    val X: ImageVector by lazy {
        lucideIcon("LucideX") {
            moveTo(18f, 6f); lineTo(6f, 18f)
            moveTo(6f, 6f); lineTo(18f, 18f)
        }
    }

    val LayoutGrid: ImageVector by lazy {
        lucideIcon("LucideLayoutGrid") {
            roundedRect(3f, 3f, 7f, 7f, 1f)
            roundedRect(14f, 3f, 7f, 7f, 1f)
            roundedRect(14f, 14f, 7f, 7f, 1f)
            roundedRect(3f, 14f, 7f, 7f, 1f)
        }
    }

    val ChevronDown: ImageVector by lazy {
        lucideIcon("LucideChevronDown") {
            moveTo(6f, 9f); lineToRelative(6f, 6f); lineToRelative(6f, -6f)
        }
    }

    val ChevronUp: ImageVector by lazy {
        lucideIcon("LucideChevronUp") {
            moveTo(18f, 15f); lineToRelative(-6f, -6f); lineToRelative(-6f, 6f)
        }
    }

    val Lock: ImageVector by lazy {
        lucideIcon("LucideLock") {
            roundedRect(3f, 11f, 18f, 11f, 2f)
            moveTo(7f, 11f); verticalLineTo(7f)
            arcTo(5f, 5f, 0f, isMoreThanHalf = false, isPositiveArc = true, 17f, 7f)
            verticalLineTo(11f)
        }
    }

    val LockOpen: ImageVector by lazy {
        lucideIcon("LucideLockOpen") {
            roundedRect(3f, 11f, 18f, 11f, 2f)
            moveTo(7f, 11f); verticalLineTo(7f)
            arcTo(5f, 5f, 0f, isMoreThanHalf = false, isPositiveArc = true, 16.9f, 6f)
        }
    }

    val Globe: ImageVector by lazy {
        lucideIcon("LucideGlobe") {
            circle(12f, 12f, 10f)
            moveTo(12f, 2f)
            arcTo(14.5f, 14.5f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12f, 22f)
            arcTo(14.5f, 14.5f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12f, 2f)
            moveTo(2f, 12f); horizontalLineTo(22f)
        }
    }

    val Smartphone: ImageVector by lazy {
        lucideIcon("LucideSmartphone") {
            roundedRect(5f, 2f, 14f, 20f, 2f)
            moveTo(12f, 18f); horizontalLineToRelative(0.01f)
        }
    }

    val Hash: ImageVector by lazy {
        lucideIcon("LucideHash") {
            moveTo(4f, 9f); horizontalLineTo(20f)
            moveTo(4f, 15f); horizontalLineTo(20f)
            moveTo(10f, 3f); lineTo(8f, 21f)
            moveTo(16f, 3f); lineTo(14f, 21f)
        }
    }

    val ArrowLeft: ImageVector by lazy {
        lucideIcon("LucideArrowLeft") {
            moveTo(12f, 19f); lineToRelative(-7f, -7f); lineToRelative(7f, -7f)
            moveTo(19f, 12f); horizontalLineTo(5f)
        }
    }

    val Trash2: ImageVector by lazy {
        lucideIcon("LucideTrash2") {
            moveTo(3f, 6f); horizontalLineTo(21f)
            moveTo(19f, 6f); verticalLineTo(20f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 17f, 22f)
            horizontalLineTo(7f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 5f, 20f)
            verticalLineTo(6f)
            moveTo(8f, 6f); verticalLineTo(4f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 10f, 2f)
            horizontalLineTo(14f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 16f, 4f)
            verticalLineTo(6f)
            moveTo(10f, 11f); verticalLineTo(17f)
            moveTo(14f, 11f); verticalLineTo(17f)
        }
    }

    val SearchX: ImageVector by lazy {
        lucideIcon("LucideSearchX") {
            moveTo(13.5f, 8.5f); lineToRelative(-5f, 5f)
            moveTo(8.5f, 8.5f); lineToRelative(5f, 5f)
            circle(11f, 11f, 8f)
            moveTo(21f, 21f); lineToRelative(-4.3f, -4.3f)
        }
    }

    val Moon: ImageVector by lazy {
        lucideIcon("LucideMoon") {
            moveTo(12f, 3f)
            arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = false, 21f, 12f)
            arcTo(9f, 9f, 0f, isMoreThanHalf = true, isPositiveArc = true, 12f, 3f)
            close()
        }
    }

    val MessageSquare: ImageVector by lazy {
        lucideIcon("LucideMessageSquare") {
            moveTo(21f, 15f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 19f, 17f)
            horizontalLineTo(7f)
            lineTo(3f, 21f)
            verticalLineTo(5f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 5f, 3f)
            horizontalLineTo(19f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 21f, 5f)
            close()
        }
    }

    val Eye: ImageVector by lazy {
        lucideIcon("LucideEye") {
            moveTo(2.062f, 12.348f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.062f, 11.652f)
            arcTo(10.75f, 10.75f, 0f, isMoreThanHalf = false, isPositiveArc = true, 21.938f, 11.652f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 21.938f, 12.348f)
            arcTo(10.75f, 10.75f, 0f, isMoreThanHalf = false, isPositiveArc = true, 2.062f, 12.348f)
            circle(12f, 12f, 3f)
        }
    }

    val Fingerprint: ImageVector by lazy {
        lucideIcon("LucideFingerprint") {
            moveTo(12f, 10f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 10f, 12f)
            curveTo(10f, 13.02f, 9.9f, 14.51f, 9.74f, 16f)
            moveTo(14f, 13.12f)
            curveTo(14f, 15.5f, 14f, 19.5f, 13f, 22f)
            moveTo(17.29f, 21.02f)
            curveTo(17.41f, 20.42f, 17.72f, 18.72f, 17.79f, 18f)
            moveTo(2f, 12f)
            arcTo(10f, 10f, 0f, isMoreThanHalf = false, isPositiveArc = true, 20f, 6f)
            moveTo(2f, 16f); horizontalLineToRelative(0.01f)
            moveTo(21.8f, 16f)
            curveTo(22f, 14f, 21.931f, 10.646f, 21.8f, 10f)
            moveTo(5f, 19.5f)
            curveTo(5.5f, 18f, 6f, 15f, 6f, 12f)
            arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 6.34f, 10f)
            moveTo(8.65f, 22f)
            curveTo(8.86f, 21.34f, 9.1f, 20.68f, 9.22f, 20f)
            moveTo(9f, 6.8f)
            arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 18f, 12f)
            verticalLineTo(14f)
        }
    }

    val RotateCcw: ImageVector by lazy {
        lucideIcon("LucideRotateCcw") {
            moveTo(3f, 12f)
            arcTo(9f, 9f, 0f, isMoreThanHalf = true, isPositiveArc = false, 12f, 3f)
            arcTo(9.75f, 9.75f, 0f, isMoreThanHalf = false, isPositiveArc = false, 5.26f, 5.74f)
            lineTo(3f, 8f)
            moveTo(3f, 3f); verticalLineTo(8f); horizontalLineTo(8f)
        }
    }

    val Shield: ImageVector by lazy {
        lucideIcon("LucideShield") {
            moveTo(20f, 13f)
            curveTo(20f, 18f, 16.5f, 20.5f, 12.34f, 21.95f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 11.67f, 21.94f)
            curveTo(7.5f, 20.5f, 4f, 18f, 4f, 13f)
            verticalLineTo(6f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 5f, 5f)
            curveTo(7f, 5f, 9.5f, 3.8f, 11.24f, 2.28f)
            arcTo(1.17f, 1.17f, 0f, isMoreThanHalf = false, isPositiveArc = true, 12.76f, 2.28f)
            curveTo(14.51f, 3.81f, 17f, 5f, 19f, 5f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 20f, 6f)
            close()
        }
    }

    val ChevronRight: ImageVector by lazy {
        lucideIcon("LucideChevronRight") {
            moveTo(9f, 18f); lineToRelative(6f, -6f); lineToRelative(-6f, -6f)
        }
    }

    val Clock: ImageVector by lazy {
        lucideIcon("LucideClock") {
            circle(12f, 12f, 10f)
            moveTo(12f, 6f); verticalLineTo(12f); lineToRelative(4f, 2f)
        }
    }

    val Settings: ImageVector by lazy {
        lucideIcon("LucideSettings") {
            circle(12f, 12f, 3f)
            moveTo(12.22f, 2f); horizontalLineToRelative(-0.44f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 9.78f, 4f)
            verticalLineToRelative(0.18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 8.78f, 5.91f)
            lineToRelative(-0.43f, 0.25f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 6.35f, 6.16f)
            lineToRelative(-0.15f, -0.08f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 3.47f, 6.81f)
            lineToRelative(-0.22f, 0.38f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 3.98f, 9.92f)
            lineToRelative(0.15f, 0.1f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 5.13f, 11.74f)
            verticalLineToRelative(0.51f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 4.13f, 13.99f)
            lineToRelative(-0.15f, 0.09f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 3.25f, 16.81f)
            lineToRelative(0.22f, 0.38f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 6.2f, 17.92f)
            lineToRelative(0.15f, -0.08f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 8.35f, 17.84f)
            lineToRelative(0.43f, 0.25f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 9.78f, 19.82f)
            verticalLineTo(20f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 11.78f, 22f)
            horizontalLineToRelative(0.44f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 14.22f, 20f)
            verticalLineToRelative(-0.18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 15.22f, 18.09f)
            lineToRelative(0.43f, -0.25f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 17.65f, 17.84f)
            lineToRelative(0.15f, 0.08f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 20.53f, 17.19f)
            lineToRelative(0.22f, -0.39f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 20.02f, 14.07f)
            lineToRelative(-0.15f, -0.08f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 18.87f, 12.25f)
            verticalLineToRelative(-0.5f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 19.87f, 10.01f)
            lineToRelative(0.15f, -0.09f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 20.75f, 7.19f)
            lineToRelative(-0.22f, -0.38f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 17.8f, 6.08f)
            lineToRelative(-0.15f, 0.08f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 15.65f, 6.16f)
            lineToRelative(-0.43f, -0.25f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 14.22f, 4.18f)
            verticalLineTo(4f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12.22f, 2f)
            close()
        }
    }

    val Bell: ImageVector by lazy {
        lucideIcon("LucideBell") {
            moveTo(6f, 8f)
            arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 18f, 8f)
            curveTo(18f, 15f, 21f, 17f, 21f, 17f)
            horizontalLineTo(3f)
            reflectiveCurveToRelative(3f, -2f, 3f, -9f)
            moveTo(10.3f, 21f)
            arcTo(1.94f, 1.94f, 0f, isMoreThanHalf = false, isPositiveArc = false, 13.7f, 21f)
        }
    }

    val Battery: ImageVector by lazy {
        lucideIcon("LucideBattery") {
            roundedRect(2f, 7f, 16f, 10f, 2f)
            moveTo(22f, 11f); verticalLineTo(13f)
        }
    }

    val Layers: ImageVector by lazy {
        lucideIcon("LucideLayers") {
            moveTo(12.83f, 2.18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 11.17f, 2.18f)
            lineTo(2.6f, 6.08f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = false, 2.6f, 7.9f)
            lineTo(11.17f, 11.82f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12.83f, 11.82f)
            lineTo(21.4f, 7.92f)
            arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = false, 21.4f, 6.1f)
            close()
            moveTo(2f, 12f); lineToRelative(9.17f, 4.18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12.83f, 16.18f)
            lineTo(22f, 12f)
            moveTo(2f, 17f); lineToRelative(9.17f, 4.18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 12.83f, 21.18f)
            lineTo(22f, 17f)
        }
    }

    val Check: ImageVector by lazy {
        lucideIcon("LucideCheck") {
            moveTo(20f, 6f); lineTo(9f, 17f); lineToRelative(-5f, -5f)
        }
    }

    val ArrowRight: ImageVector by lazy {
        lucideIcon("LucideArrowRight") {
            moveTo(5f, 12f); horizontalLineTo(19f)
            moveTo(12f, 5f); lineToRelative(7f, 7f); lineToRelative(-7f, 7f)
        }
    }

    val Info: ImageVector by lazy {
        lucideIcon("LucideInfo") {
            circle(12f, 12f, 10f)
            moveTo(12f, 16f); verticalLineTo(12f)
            moveTo(12f, 8f); horizontalLineToRelative(0.01f)
        }
    }

    val AlertTriangle: ImageVector by lazy {
        lucideIcon("LucideAlertTriangle") {
            moveTo(10.29f, 3.86f)
            lineTo(1.82f, 18f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 3.53f, 21f)
            horizontalLineTo(20.47f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 22.18f, 18f)
            lineTo(13.71f, 3.86f)
            arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = false, 10.29f, 3.86f)
            close()
            moveTo(12f, 9f); verticalLineTo(13f)
            moveTo(12f, 17f); horizontalLineToRelative(0.01f)
        }
    }
}

private inline fun lucideIcon(name: String, block: PathBuilder.() -> Unit): ImageVector {
    return ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(
            fill = null,
            fillAlpha = 1f,
            stroke = SolidColor(Color.Black),
            strokeAlpha = 1f,
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.NonZero,
            pathBuilder = block
        )
    }.build()
}

private fun PathBuilder.circle(cx: Float, cy: Float, r: Float) {
    moveTo(cx - r, cy)
    arcTo(r, r, 0f, isMoreThanHalf = true, isPositiveArc = false, cx + r, cy)
    arcTo(r, r, 0f, isMoreThanHalf = true, isPositiveArc = false, cx - r, cy)
    close()
}

private fun PathBuilder.roundedRect(x: Float, y: Float, w: Float, h: Float, r: Float) {
    moveTo(x + r, y)
    horizontalLineTo(x + w - r)
    arcTo(r, r, 0f, isMoreThanHalf = false, isPositiveArc = true, x + w, y + r)
    verticalLineTo(y + h - r)
    arcTo(r, r, 0f, isMoreThanHalf = false, isPositiveArc = true, x + w - r, y + h)
    horizontalLineTo(x + r)
    arcTo(r, r, 0f, isMoreThanHalf = false, isPositiveArc = true, x, y + h - r)
    verticalLineTo(y + r)
    arcTo(r, r, 0f, isMoreThanHalf = false, isPositiveArc = true, x + r, y)
    close()
}
