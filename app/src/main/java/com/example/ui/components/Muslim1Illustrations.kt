package com.nuur.muslim.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nuur.muslim.R
import com.nuur.muslim.ui.theme.GoldLight
import com.nuur.muslim.ui.theme.GoldPrimary
import com.nuur.muslim.ui.theme.LocalMuslimColors
import kotlin.math.cos
import kotlin.math.sin

/**
 * Subtle repeating 8-pointed Islamic geometric star tessellation overlay.
 */
@Composable
fun IslamicGeometricPatternBackground(
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.06f)
) {
    Canvas(modifier = modifier) {
        val step = 72.dp.toPx()
        val radius = step * 0.32f
        val cols = (size.width / step).toInt() + 2
        val rows = (size.height / step).toInt() + 2
        for (r in 0..rows) {
            for (c in 0..cols) {
                val cx = c * step + if (r % 2 == 1) step * 0.5f else 0f
                val cy = r * step
                drawRubElHizb(
                    center = Offset(cx, cy),
                    halfSide = radius,
                    strokeColor = lineColor,
                    strokeWidth = 1.dp.toPx()
                )
            }
        }
    }
}

/**
 * 8-pointed Islamic star emblem (Rub el Hizb) used in section headers and badges.
 */
@Composable
fun IslamicStarEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tint: Color = MaterialTheme.colorScheme.primary,
    fillTint: Color = tint.copy(alpha = 0.14f)
) {
    Canvas(modifier = modifier.size(size)) {
        val halfSide = this.size.minDimension * 0.34f
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val topLeft = Offset(center.x - halfSide, center.y - halfSide)
        val rectSize = Size(halfSide * 2f, halfSide * 2f)

        drawRect(color = fillTint, topLeft = topLeft, size = rectSize)
        drawRect(
            color = tint,
            topLeft = topLeft,
            size = rectSize,
            style = Stroke(width = 1.8.dp.toPx(), join = StrokeJoin.Round)
        )
        rotate(45f, pivot = center) {
            drawRect(color = fillTint, topLeft = topLeft, size = rectSize)
            drawRect(
                color = tint,
                topLeft = topLeft,
                size = rectSize,
                style = Stroke(width = 1.8.dp.toPx(), join = StrokeJoin.Round)
            )
        }
        drawCircle(
            color = tint,
            radius = halfSide * 0.35f,
            center = center,
            style = Stroke(width = 1.5.dp.toPx())
        )
    }
}

/**
 * Full-bleed emerald arch backdrop featuring the crescent moon, subtle starfield,
 * mosque dome silhouette, and architectural arch framing matching the Muslim1 reference.
 */
@Composable
fun Muslim1HeroArchBackdrop(
    modifier: Modifier = Modifier
) {
    val ext = LocalMuslimColors.current
    Box(
        modifier = modifier.background(
            Brush.verticalGradient(
                colors = listOf(ext.heroTop, ext.heroMid, ext.heroBottom)
            )
        )
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_emerald_arch),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.24f)
        )
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft golden atmospheric glow behind crescent & mosque skyline
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        GoldLight.copy(alpha = 0.28f),
                        GoldPrimary.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.56f, h * 0.30f),
                    radius = w * 0.52f
                ),
                radius = w * 0.52f,
                center = Offset(w * 0.56f, h * 0.30f)
            )

            // Scalloped Mihrab / Mosque Arch Outline at top
            val archPath = Path().apply {
                val archLeft = w * 0.16f
                val archRight = w * 0.84f
                val archMid = w * 0.50f
                val springY = h * 0.48f
                moveTo(archLeft, springY)
                cubicTo(
                    archLeft, h * 0.16f,
                    w * 0.36f, h * 0.08f,
                    archMid, h * 0.02f
                )
                cubicTo(
                    w * 0.64f, h * 0.08f,
                    archRight, h * 0.16f,
                    archRight, springY
                )
            }
            drawPath(
                path = archPath,
                color = GoldPrimary.copy(alpha = 0.38f),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )

            // Crescent moon centered inside upper arch
            val moonCenter = Offset(w * 0.52f, h * 0.24f)
            val moonRadius = w * 0.055f
            drawCircle(
                color = GoldLight.copy(alpha = 0.92f),
                radius = moonRadius,
                center = moonCenter
            )
            drawCircle(
                color = ext.heroTop.copy(alpha = 0.96f),
                radius = moonRadius * 0.84f,
                center = Offset(moonCenter.x + moonRadius * 0.34f, moonCenter.y - moonRadius * 0.14f)
            )

            // Subtle twinkling stars
            val stars = listOf(
                Offset(w * 0.38f, h * 0.18f),
                Offset(w * 0.64f, h * 0.16f),
                Offset(w * 0.44f, h * 0.30f),
                Offset(w * 0.70f, h * 0.26f),
                Offset(w * 0.30f, h * 0.27f)
            )
            stars.forEachIndexed { idx, pt ->
                drawCircle(
                    color = GoldLight.copy(alpha = if (idx % 2 == 0) 0.55f else 0.35f),
                    radius = (if (idx % 2 == 0) 1.8 else 1.2).dp.toPx(),
                    center = pt
                )
            }

            // Mosque silhouette along horizon
            val horizonY = h * 0.56f
            val silhouetteColor = ext.heroBottom.copy(alpha = 0.42f)
            val skyline = Path().apply {
                moveTo(w * 0.28f, horizonY)
                lineTo(w * 0.32f, horizonY - h * 0.10f)
                lineTo(w * 0.34f, horizonY - h * 0.18f)
                lineTo(w * 0.36f, horizonY - h * 0.10f)
                lineTo(w * 0.42f, horizonY - h * 0.06f)
                // Central grand dome
                cubicTo(
                    w * 0.44f, horizonY - h * 0.17f,
                    w * 0.56f, horizonY - h * 0.17f,
                    w * 0.58f, horizonY - h * 0.06f
                )
                lineTo(w * 0.66f, horizonY - h * 0.07f)
                // Secondary dome & minaret
                cubicTo(
                    w * 0.69f, horizonY - h * 0.13f,
                    w * 0.75f, horizonY - h * 0.13f,
                    w * 0.78f, horizonY - h * 0.06f
                )
                lineTo(w * 0.85f, horizonY - h * 0.16f)
                lineTo(w * 0.87f, horizonY - h * 0.06f)
                lineTo(w * 0.96f, horizonY)
                close()
            }
            drawPath(path = skyline, color = silhouetteColor)

            // Bottom gradient anchor so foreground card text always has crisp contrast
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color.Transparent, ext.heroBottom.copy(alpha = 0.88f)),
                    startY = h * 0.42f,
                    endY = h
                )
            )
        }
    }
}

/**
 * Custom vector illustration of a gold-embossed green Qur'an resting on a wooden Rihal stand.
 */
@Composable
fun OrnateQuranRihalIllustration(
    modifier: Modifier = Modifier
) {
    val coverGreen = Color(0xFF0A4730)
    val coverDeep = Color(0xFF062C1D)
    val woodLight = Color(0xFFA66B38)
    val woodDark = Color(0xFF6B3F1D)
    val pageCream = Color(0xFFF3E6C8)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Wooden Rihal Legs
        val legLeft = Path().apply {
            moveTo(w * 0.16f, h * 0.88f)
            lineTo(w * 0.44f, h * 0.54f)
            lineTo(w * 0.54f, h * 0.58f)
            lineTo(w * 0.30f, h * 0.90f)
            close()
        }
        drawPath(legLeft, Brush.linearGradient(listOf(woodLight, woodDark)))

        val legRight = Path().apply {
            moveTo(w * 0.84f, h * 0.88f)
            lineTo(w * 0.44f, h * 0.54f)
            lineTo(w * 0.34f, h * 0.58f)
            lineTo(w * 0.70f, h * 0.90f)
            close()
        }
        drawPath(legRight, Brush.linearGradient(listOf(woodLight, woodDark)))

        // Rihal Cross Cradle
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(woodDark, woodLight, woodDark)),
            topLeft = Offset(w * 0.14f, h * 0.58f),
            size = Size(w * 0.72f, h * 0.08f),
            cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
        )

        // Cream page edges stacked beneath cover
        val pages = Path().apply {
            moveTo(w * 0.16f, h * 0.62f)
            lineTo(w * 0.24f, h * 0.16f)
            lineTo(w * 0.78f, h * 0.10f)
            lineTo(w * 0.70f, h * 0.56f)
            close()
        }
        drawPath(pages, pageCream)

        // Green Hardcover Mushaf tilted on stand
        val coverPath = Path().apply {
            moveTo(w * 0.18f, h * 0.58f)
            lineTo(w * 0.28f, h * 0.10f)
            lineTo(w * 0.84f, h * 0.14f)
            lineTo(w * 0.72f, h * 0.62f)
            close()
        }
        drawPath(
            path = coverPath,
            brush = Brush.linearGradient(listOf(coverGreen, coverDeep))
        )
        drawPath(
            path = coverPath,
            color = GoldPrimary,
            style = Stroke(width = 2.dp.toPx(), join = StrokeJoin.Round)
        )

        // Inner Gold Filigree Frame
        val innerFrame = Path().apply {
            moveTo(w * 0.24f, h * 0.53f)
            lineTo(w * 0.32f, h * 0.16f)
            lineTo(w * 0.77f, h * 0.19f)
            lineTo(w * 0.67f, h * 0.56f)
            close()
        }
        drawPath(
            path = innerFrame,
            color = GoldLight.copy(alpha = 0.88f),
            style = Stroke(width = 1.4.dp.toPx())
        )

        // Center Gold Medallion
        val center = Offset(w * 0.51f, h * 0.35f)
        drawRubElHizb(
            center = center,
            halfSide = w * 0.09f,
            strokeColor = GoldLight,
            strokeWidth = 1.5.dp.toPx()
        )
        drawCircle(
            color = GoldPrimary.copy(alpha = 0.35f),
            radius = w * 0.06f,
            center = center
        )
    }
}

/**
 * Custom illustration of stacked emerald & gold Tafsir volumes for the Tafsir promo banner.
 */
@Composable
fun TafsirBooksIllustration(
    modifier: Modifier = Modifier
) {
    val coverGreen = Color(0xFF0A4730)
    val coverDeep = Color(0xFF052B1C)
    val leatherBrown = Color(0xFF6B4226)
    val pageCream = Color(0xFFF5EAD0)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Bottom stacked books
        drawRoundRect(
            color = leatherBrown,
            topLeft = Offset(w * 0.08f, h * 0.76f),
            size = Size(w * 0.84f, h * 0.14f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
        )
        drawRoundRect(
            color = pageCream,
            topLeft = Offset(w * 0.13f, h * 0.78f),
            size = Size(w * 0.74f, h * 0.05f),
            cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        )

        drawRoundRect(
            color = coverDeep,
            topLeft = Offset(w * 0.14f, h * 0.62f),
            size = Size(w * 0.76f, h * 0.13f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
        )
        drawRoundRect(
            color = GoldPrimary,
            topLeft = Offset(w * 0.14f, h * 0.62f),
            size = Size(w * 0.76f, h * 0.13f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
            style = Stroke(width = 1.dp.toPx())
        )

        // Upright featured Tafsir volume
        val coverPath = Path().apply {
            moveTo(w * 0.24f, h * 0.66f)
            lineTo(w * 0.30f, h * 0.12f)
            lineTo(w * 0.82f, h * 0.06f)
            lineTo(w * 0.76f, h * 0.62f)
            close()
        }
        drawPath(
            path = coverPath,
            brush = Brush.linearGradient(listOf(coverGreen, coverDeep))
        )
        drawPath(
            path = coverPath,
            color = GoldPrimary,
            style = Stroke(width = 1.8.dp.toPx(), join = StrokeJoin.Round)
        )

        // Inner gold border & geometric seal
        val innerPath = Path().apply {
            moveTo(w * 0.30f, h * 0.59f)
            lineTo(w * 0.35f, h * 0.18f)
            lineTo(w * 0.76f, h * 0.13f)
            lineTo(w * 0.71f, h * 0.55f)
            close()
        }
        drawPath(
            path = innerPath,
            color = GoldLight.copy(alpha = 0.85f),
            style = Stroke(width = 1.2.dp.toPx())
        )
        drawRubElHizb(
            center = Offset(w * 0.53f, h * 0.36f),
            halfSide = w * 0.085f,
            strokeColor = GoldLight,
            strokeWidth = 1.3.dp.toPx()
        )
    }
}

private fun DrawScope.drawRubElHizb(
    center: Offset,
    halfSide: Float,
    strokeColor: Color,
    strokeWidth: Float
) {
    val topLeft = Offset(center.x - halfSide, center.y - halfSide)
    val rectSize = Size(halfSide * 2f, halfSide * 2f)
    drawRect(
        color = strokeColor,
        topLeft = topLeft,
        size = rectSize,
        style = Stroke(width = strokeWidth)
    )
    rotate(45f, pivot = center) {
        drawRect(
            color = strokeColor,
            topLeft = topLeft,
            size = rectSize,
            style = Stroke(width = strokeWidth)
        )
    }
}

internal fun polarPoint(center: Offset, radius: Float, angleDeg: Float): Offset {
    val rad = Math.toRadians(angleDeg.toDouble())
    return Offset(
        x = center.x + (radius * cos(rad)).toFloat(),
        y = center.y + (radius * sin(rad)).toFloat()
    )
}
