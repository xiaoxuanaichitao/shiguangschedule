package com.xingheyuzhuan.shiguangschedule.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Immutable
data class CrystalAtelierColors(
    val isDark: Boolean,
    val canvasTop: Color,
    val canvasBottom: Color,
    val auraGlow: Color,
    val surface: Color,
    val surfaceSubtle: Color,
    val ink: Color,
    val inkMuted: Color,
    val inkSubtle: Color,
    val hairline: Color,
    val hairlineStrong: Color,
    val ruby: Color,
    val rubyLight: Color,
    val rubyDark: Color,
    val rubyDeep: Color,
    val rubySoft: Color,
    val gold: Color,
    val goldSoft: Color,
    val crystalIce: Color,
    val crystalLilac: Color,
    val crystalShadow: Color,
    val crystalOutline: Color
)

@Immutable
data class AtelierCourseTone(
    val accent: Color,
    val container: Color,
    val border: Color,
    val titleInk: Color,
    val subInk: Color
)

object CrystalAtelierPalette {
    val Light = CrystalAtelierColors(
        isDark = false,
        canvasTop = Color(0xFFFCFBFA),
        canvasBottom = Color(0xFFF4F2F6),
        auraGlow = Color(0xFFF6EAEE),
        surface = Color(0xFFFFFFFF),
        surfaceSubtle = Color(0xFFF8F6FA),
        ink = Color(0xFF1F1E24),
        inkMuted = Color(0xFF686573),
        inkSubtle = Color(0xFF9894A4),
        hairline = Color(0xFFDFDBE5),
        hairlineStrong = Color(0xFFB9B3C4),
        ruby = Color(0xFF9E1B32),
        rubyLight = Color(0xFFC92A48),
        rubyDark = Color(0xFF6B0D1F),
        rubyDeep = Color(0xFF470713),
        rubySoft = Color(0xFFFAEBEE),
        gold = Color(0xFFB69458),
        goldSoft = Color(0xFFE7D6B6),
        crystalIce = Color(0xFFEAF0FA),
        crystalLilac = Color(0xFFEEE3F4),
        crystalShadow = Color(0xFF9FAAC3),
        crystalOutline = Color(0xFF3E4252)
    )

    val Dark = CrystalAtelierColors(
        isDark = true,
        canvasTop = Color(0xFF111117),
        canvasBottom = Color(0xFF0A0A0F),
        auraGlow = Color(0xFF24131C),
        surface = Color(0xFF16161E),
        surfaceSubtle = Color(0xFF1C1C26),
        ink = Color(0xFFF3F0F6),
        inkMuted = Color(0xFFA6A2B4),
        inkSubtle = Color(0xFF6F6B7E),
        hairline = Color(0xFF2D2B38),
        hairlineStrong = Color(0xFF4A475C),
        ruby = Color(0xFFDF526E),
        rubyLight = Color(0xFFF0738B),
        rubyDark = Color(0xFF9E1B35),
        rubyDeep = Color(0xFF5D0C1D),
        rubySoft = Color(0xFF2E151E),
        gold = Color(0xFFD8BC88),
        goldSoft = Color(0xFF5B4B30),
        crystalIce = Color(0xFF2D364D),
        crystalLilac = Color(0xFF3D2E49),
        crystalShadow = Color(0xFF7B8AA8),
        crystalOutline = Color(0xFFC5CCE0)
    )

    @Composable
    fun current(): CrystalAtelierColors = if (LocalIsDarkTheme.current) Dark else Light

    private val lightCourseAccents = listOf(
        Color(0xFF9E1B32), // Deep Ruby
        Color(0xFF3B598A), // Frost Sapphire
        Color(0xFF2E6F64), // Celadon Jade
        Color(0xFF6D4C8A), // Dusty Amethyst
        Color(0xFFA67C37), // Antique Brass
        Color(0xFF2D6A88), // Glacier Blue
        Color(0xFFA54A5B), // Tea Rose
        Color(0xFF4F5D8C), // Slate Indigo
        Color(0xFF5C7549), // Sage Olive
        Color(0xFF8B4F6B), // Plum Velvet
        Color(0xFF8F5A3C), // Sienna Bronze
        Color(0xFF4A6B78)  // Mist Teal
    )

    private val darkCourseAccents = listOf(
        Color(0xFFE56880),
        Color(0xFF7FA6E0),
        Color(0xFF6CC0B1),
        Color(0xFFB592D6),
        Color(0xFFDBB671),
        Color(0xFF73B9D9),
        Color(0xFFE08B9A),
        Color(0xFF91A1D6),
        Color(0xFF9CC080),
        Color(0xFFD18EAE),
        Color(0xFFD49A79),
        Color(0xFF86B4C4)
    )

    fun courseTone(colorIndex: Int, isDark: Boolean, isExam: Boolean = false): AtelierCourseTone {
        if (isExam) {
            return if (isDark) {
                AtelierCourseTone(
                    accent = Color(0xFFEF6B82),
                    container = Color(0xFF35141E),
                    border = Color(0xFFEF6B82).copy(alpha = 0.55f),
                    titleInk = Color(0xFFFFE5EA),
                    subInk = Color(0xFFE2B4BE)
                )
            } else {
                AtelierCourseTone(
                    accent = Color(0xFFA61C34),
                    container = Color(0xFFFDF0F2),
                    border = Color(0xFFA61C34).copy(alpha = 0.40f),
                    titleInk = Color(0xFF5E0D1C),
                    subInk = Color(0xFF8A3A49)
                )
            }
        }
        val safeIdx = ((colorIndex % lightCourseAccents.size) + lightCourseAccents.size) % lightCourseAccents.size
        return if (isDark) {
            val accent = darkCourseAccents[safeIdx]
            AtelierCourseTone(
                accent = accent,
                container = Color(0xFF1A1A23).copy(alpha = 0.96f),
                border = accent.copy(alpha = 0.34f),
                titleInk = Color(0xFFF4F1F8),
                subInk = Color(0xFFB5B0C4)
            )
        } else {
            val accent = lightCourseAccents[safeIdx]
            val tintedBg = androidx.compose.ui.graphics.lerp(Color(0xFFFFFFFF), accent, 0.055f)
            AtelierCourseTone(
                accent = accent,
                container = tintedBg,
                border = accent.copy(alpha = 0.24f),
                titleInk = Color(0xFF201F26),
                subInk = Color(0xFF5E5B6B)
            )
        }
    }
}

/**
 * 晶曜雅韵全局氛围画布：冰瓷白 / 玄曜夜径向微光 + 极细星轨圆弧 + 精密电路细线 + 微量悬浮菱形星尘。
 */
@Composable
fun CrystalAtelierBackdrop(
    modifier: Modifier = Modifier,
    showCornerFiligree: Boolean = true,
    accentIntensity: Float = 1f
) {
    val palette = CrystalAtelierPalette.current()
    val infiniteTransition = rememberInfiniteTransition(label = "atelierBackdrop")
    val driftPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dustDrift"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        // 1. 冰瓷 / 玄曜柔光底色
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(palette.canvasTop, palette.canvasBottom)
            )
        )
        // 2. 轻微的深红与冰紫柔光晕
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.auraGlow.copy(alpha = 0.55f * accentIntensity),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.22f, size.height * 0.16f),
                radius = size.maxDimension * 0.58f
            ),
            radius = size.maxDimension * 0.58f,
            center = Offset(size.width * 0.22f, size.height * 0.16f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.crystalIce.copy(alpha = (if (palette.isDark) 0.22f else 0.55f) * accentIntensity),
                    Color.Transparent
                ),
                center = Offset(size.width * 0.85f, size.height * 0.72f),
                radius = size.maxDimension * 0.52f
            ),
            radius = size.maxDimension * 0.52f,
            center = Offset(size.width * 0.85f, size.height * 0.72f)
        )

        if (showCornerFiligree) {
            val arcStroke = Stroke(width = 0.8.dp.toPx(), cap = StrokeCap.Round)
            val lineColor = palette.hairline.copy(alpha = 0.72f * accentIntensity)
            // 右上角星轨断弧
            val topCenter = Offset(size.width * 0.92f, size.height * 0.08f)
            val r1 = size.minDimension * 0.34f
            val r2 = size.minDimension * 0.44f
            drawArc(
                color = lineColor,
                startAngle = 108f,
                sweepAngle = 76f,
                useCenter = false,
                topLeft = Offset(topCenter.x - r1, topCenter.y - r1),
                size = Size(r1 * 2f, r1 * 2f),
                style = arcStroke
            )
            drawArc(
                color = palette.gold.copy(alpha = 0.28f * accentIntensity),
                startAngle = 135f,
                sweepAngle = 48f,
                useCenter = false,
                topLeft = Offset(topCenter.x - r2, topCenter.y - r2),
                size = Size(r2 * 2f, r2 * 2f),
                style = arcStroke
            )

            // 左下角精密引线
            val lx = size.width * 0.08f
            val ly = size.height * 0.82f
            val filigreePath = Path().apply {
                moveTo(lx, ly)
                lineTo(lx, ly - 38.dp.toPx())
                lineTo(lx + 16.dp.toPx(), ly - 54.dp.toPx())
            }
            drawPath(filigreePath, color = lineColor, style = arcStroke)
            drawCircle(
                color = lineColor,
                radius = 2.6.dp.toPx(),
                center = Offset(lx + 18.dp.toPx(), ly - 56.dp.toPx()),
                style = Stroke(width = 0.9.dp.toPx())
            )
            drawCircle(
                color = palette.ruby.copy(alpha = 0.45f * accentIntensity),
                radius = 1.8.dp.toPx(),
                center = Offset(lx, ly + 4.dp.toPx())
            )
        }

        // 3. 悬浮菱形星尘（红宝石 / 香槟金 / 银灰）
        val particles = listOf(
            Triple(0.11f, 0.14f, 3.0f),
            Triple(0.86f, 0.19f, 2.5f),
            Triple(0.78f, 0.34f, 2.2f),
            Triple(0.16f, 0.46f, 2.4f),
            Triple(0.90f, 0.56f, 3.2f),
            Triple(0.24f, 0.72f, 2.0f),
            Triple(0.82f, 0.86f, 2.8f),
            Triple(0.09f, 0.62f, 2.6f)
        )
        particles.forEachIndexed { idx, (fx, fy, rDp) ->
            val phase = driftPhase + idx * 0.95f
            val dx = cos(phase) * 3.dp.toPx()
            val dy = sin(phase * 0.8f) * 4.dp.toPx()
            val alpha = (0.32f + 0.24f * ((sin(phase) + 1f) / 2f)) * accentIntensity
            val color = when (idx % 3) {
                0 -> palette.ruby.copy(alpha = alpha)
                1 -> palette.gold.copy(alpha = alpha * 1.15f)
                else -> palette.inkSubtle.copy(alpha = alpha)
            }
            drawDiamond(
                center = Offset(size.width * fx + dx, size.height * fy + dy),
                radius = rDp.dp.toPx(),
                color = color,
                filled = idx % 2 == 0
            )
        }
    }
}

private fun DrawScope.drawDiamond(
    center: Offset,
    radius: Float,
    color: Color,
    filled: Boolean = true,
    strokeWidth: Float = 1.dp.toPx()
) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + radius * 0.78f, center.y)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - radius * 0.78f, center.y)
        close()
    }
    if (filled) {
        drawPath(path, color = color)
    } else {
        drawPath(path, color = color, style = Stroke(width = strokeWidth))
    }
}

/**
 * 标志性矢量工艺徽章：中央深红多面晶核 + 环抱冰紫/银白晶簇 + 香槟金细丝 + 星轨断弧与精密电路引线。
 * 纯 Compose Canvas 矢量绘制，任意尺寸下锐利清晰。
 */
@Composable
fun FacetedCrystalEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    animated: Boolean = true
) {
    val palette = CrystalAtelierPalette.current()
    val orbitAngle: Float
    val pulse: Float
    if (animated) {
        val infiniteTransition = rememberInfiniteTransition(label = "crystalEmblem")
        val animOrbit by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 48000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "orbitAngle"
        )
        val animPulse by infiniteTransition.animateFloat(
            initialValue = 0.85f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 3600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "crystalPulse"
        )
        orbitAngle = animOrbit
        pulse = animPulse
    } else {
        orbitAngle = 0f
        pulse = 0.94f
    }

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w * 0.5f
        val cy = h * 0.5f
        val u = this.size.minDimension / 100f // 归一化 100x100 坐标系
        val thinStroke = (0.72f * u).coerceAtLeast(0.8f)

        // 0. 中心柔和光晕
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.ruby.copy(alpha = (if (palette.isDark) 0.24f else 0.10f) * pulse),
                    palette.crystalLilac.copy(alpha = (if (palette.isDark) 0.14f else 0.25f) * pulse),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = 46f * u
            ),
            radius = 46f * u,
            center = Offset(cx, cy)
        )

        // 1. 星轨断弧（极缓慢旋转）
        rotate(degrees = orbitAngle * 0.25f, pivot = Offset(cx, cy)) {
            val rOuter = 40f * u
            val rInner = 33f * u
            drawArc(
                color = palette.hairlineStrong.copy(alpha = 0.72f),
                startAngle = -68f,
                sweepAngle = 112f,
                useCenter = false,
                topLeft = Offset(cx - rOuter, cy - rOuter),
                size = Size(rOuter * 2f, rOuter * 2f),
                style = Stroke(width = thinStroke, cap = StrokeCap.Round)
            )
            drawArc(
                color = palette.hairlineStrong.copy(alpha = 0.58f),
                startAngle = 118f,
                sweepAngle = 128f,
                useCenter = false,
                topLeft = Offset(cx - rOuter, cy - rOuter),
                size = Size(rOuter * 2f, rOuter * 2f),
                style = Stroke(width = thinStroke, cap = StrokeCap.Round)
            )
            drawArc(
                color = palette.gold.copy(alpha = 0.52f),
                startAngle = 22f,
                sweepAngle = 68f,
                useCenter = false,
                topLeft = Offset(cx - rInner, cy - rInner),
                size = Size(rInner * 2f, rInner * 2f),
                style = Stroke(width = thinStroke * 0.85f, cap = StrokeCap.Round)
            )
            drawArc(
                color = palette.ruby.copy(alpha = 0.42f),
                startAngle = 210f,
                sweepAngle = 52f,
                useCenter = false,
                topLeft = Offset(cx - rInner, cy - rInner),
                size = Size(rInner * 2f, rInner * 2f),
                style = Stroke(width = thinStroke * 0.85f, cap = StrokeCap.Round)
            )
        }

        // 2. 精密折线引线与微圆端点（呼应参考图上下左右电路风细节）
        val circuitColor = palette.hairlineStrong.copy(alpha = 0.75f)
        val topCircuit = Path().apply {
            moveTo(cx - 5f * u, cy - 39f * u)
            lineTo(cx - 5f * u, cy - 48f * u)
        }
        drawPath(topCircuit, circuitColor, style = Stroke(width = thinStroke))
        drawCircle(circuitColor, radius = 1.6f * u, center = Offset(cx - 5f * u, cy - 49.5f * u), style = Stroke(thinStroke))

        val leftCircuit = Path().apply {
            moveTo(cx - 33f * u, cy + 5f * u)
            lineTo(cx - 43f * u, cy + 5f * u)
            lineTo(cx - 48f * u, cy + 10f * u)
        }
        drawPath(leftCircuit, circuitColor, style = Stroke(width = thinStroke))
        drawCircle(palette.ink.copy(alpha = 0.65f), radius = 1.3f * u, center = Offset(cx - 49f * u, cy + 11f * u))

        val bottomCircuit = Path().apply {
            moveTo(cx + 12f * u, cy + 37f * u)
            lineTo(cx + 12f * u, cy + 45f * u)
            lineTo(cx + 17f * u, cy + 49f * u)
        }
        drawPath(bottomCircuit, circuitColor, style = Stroke(width = thinStroke))
        drawCircle(circuitColor, radius = 1.5f * u, center = Offset(cx + 18.2f * u, cy + 50f * u), style = Stroke(thinStroke))

        // 辅助多边形绘制函数
        fun poly(vararg pts: Pair<Float, Float>): Path = Path().apply {
            pts.forEachIndexed { i, (px, py) ->
                val x = cx + px * u
                val y = cy + py * u
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }

        val edgeStroke = Stroke(
            width = (0.85f * u).coerceAtLeast(0.85f),
            join = StrokeJoin.Miter
        )

        // 3. 左侧冰紫银白主晶柱
        val leftShardBase = poly(-6f to -34f, -21f to -14f, -15f to 22f, -3f to 36f, 2f to 10f)
        drawPath(
            leftShardBase,
            brush = Brush.linearGradient(
                colors = listOf(Color.White.copy(alpha = if (palette.isDark) 0.72f else 0.96f), palette.crystalIce, palette.crystalLilac),
                start = Offset(cx - 20f * u, cy - 30f * u),
                end = Offset(cx, cy + 30f * u)
            )
        )
        val leftShardShadow = poly(-6f to -34f, -9f to -8f, -3f to 36f, 2f to 10f)
        drawPath(leftShardShadow, color = palette.crystalShadow.copy(alpha = 0.34f))
        drawPath(leftShardBase, color = palette.crystalOutline.copy(alpha = 0.78f), style = edgeStroke)

        // 4. 左外侧副晶尖
        val farLeftShard = poly(-26f to -20f, -16f to -7f, -18f to 14f, -24f to 4f)
        drawPath(
            farLeftShard,
            brush = Brush.linearGradient(
                colors = listOf(palette.crystalIce, palette.crystalLilac, palette.crystalShadow.copy(alpha = 0.55f)),
                start = Offset(cx - 26f * u, cy - 20f * u),
                end = Offset(cx - 16f * u, cy + 14f * u)
            )
        )
        drawPath(farLeftShard, color = palette.crystalOutline.copy(alpha = 0.72f), style = edgeStroke)

        // 5. 右侧高耸晶柱
        val rightShardBase = poly(23f to -25f, 8f to -5f, 2f to 38f, 16f to 18f, 24f to -4f)
        drawPath(
            rightShardBase,
            brush = Brush.linearGradient(
                colors = listOf(Color.White.copy(alpha = if (palette.isDark) 0.70f else 0.95f), palette.crystalIce, palette.crystalShadow.copy(alpha = 0.6f)),
                start = Offset(cx + 23f * u, cy - 25f * u),
                end = Offset(cx + 6f * u, cy + 35f * u)
            )
        )
        val rightShardFacet = poly(23f to -25f, 15f to 2f, 2f to 38f, 16f to 18f)
        drawPath(rightShardFacet, color = palette.crystalLilac.copy(alpha = 0.45f))
        drawPath(rightShardBase, color = palette.crystalOutline.copy(alpha = 0.78f), style = edgeStroke)

        // 6. 右下副晶簇
        val lowerRightShard = poly(26f to 5f, 16f to 16f, 10f to 32f, 22f to 22f)
        drawPath(lowerRightShard, color = palette.crystalLilac.copy(alpha = 0.85f))
        drawPath(lowerRightShard, color = palette.crystalOutline.copy(alpha = 0.68f), style = edgeStroke)

        // 7. 中央深红多面宝石核（4 个独立刻面）
        val rubyTop = Offset(cx + 1f * u, cy - 19f * u)
        val rubyRight = Offset(cx + 12f * u, cy - 2f * u)
        val rubyBottom = Offset(cx + 0.5f * u, cy + 19f * u)
        val rubyLeft = Offset(cx - 10f * u, cy - 1f * u)
        val rubyCore = Offset(cx + 1f * u, cy - 2.5f * u)

        fun facet(a: Offset, b: Offset, c: Offset, color: Color) {
            val p = Path().apply {
                moveTo(a.x, a.y)
                lineTo(b.x, b.y)
                lineTo(c.x, c.y)
                close()
            }
            drawPath(p, color = color)
        }

        facet(rubyTop, rubyCore, rubyLeft, palette.rubyLight)
        facet(rubyTop, rubyRight, rubyCore, palette.ruby)
        facet(rubyLeft, rubyCore, rubyBottom, palette.rubyDark)
        facet(rubyCore, rubyRight, rubyBottom, palette.rubyDeep)

        // 红宝石内部晶棱高光与轮廓
        val rubyOutline = Path().apply {
            moveTo(rubyTop.x, rubyTop.y)
            lineTo(rubyRight.x, rubyRight.y)
            lineTo(rubyBottom.x, rubyBottom.y)
            lineTo(rubyLeft.x, rubyLeft.y)
            close()
        }
        drawPath(rubyOutline, color = palette.gold.copy(alpha = 0.82f), style = Stroke(width = (0.9f * u).coerceAtLeast(0.9f)))
        drawLine(Color.White.copy(alpha = 0.55f), rubyTop, rubyCore, strokeWidth = thinStroke)
        drawLine(Color.White.copy(alpha = 0.30f), rubyLeft, rubyCore, strokeWidth = thinStroke * 0.8f)

        // 8. 缠绕红宝石的香槟金纤细丝带
        val goldFiligree = Path().apply {
            moveTo(cx - 9f * u, cy + 11f * u)
            cubicTo(
                cx - 14f * u, cy - 4f * u,
                cx + 16f * u, cy - 14f * u,
                cx + 11f * u, cy + 7f * u
            )
        }
        drawPath(
            goldFiligree,
            color = palette.gold.copy(alpha = 0.90f),
            style = Stroke(width = (1.05f * u).coerceAtLeast(1.0f), cap = StrokeCap.Round)
        )

        // 9. 周围悬浮碎晶与星尘
        drawDiamond(Offset(cx - 28f * u, cy + 16f * u), 2.4f * u, palette.crystalIce, filled = true)
        drawDiamond(Offset(cx - 28f * u, cy + 16f * u), 2.4f * u, palette.crystalOutline.copy(alpha = 0.5f), filled = false, strokeWidth = thinStroke * 0.7f)
        drawDiamond(Offset(cx + 30f * u, cy - 14f * u), 2.0f * u, palette.ruby.copy(alpha = 0.72f), filled = true)
        drawDiamond(Offset(cx + 28f * u, cy + 25f * u), 1.8f * u, palette.gold.copy(alpha = 0.85f), filled = true)
        drawDiamond(Offset(cx - 22f * u, cy - 29f * u), 1.7f * u, palette.ruby.copy(alpha = 0.58f), filled = true)
    }
}

/**
 * 标志性深红晶棱按钮（灵感源自参考图中的 faceted CONTINUE 菱形按钮）。
 */
@Composable
fun CrystalPrismButton(
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 54.dp
) {
    val palette = CrystalAtelierPalette.current()
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
        label = "prismPress"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .height(height)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val midY = h / 2f
            val midX = w / 2f
            val tipInset = (h * 0.56f).coerceAtMost(w * 0.20f)

            val leftTip = Offset(0f, midY)
            val rightTip = Offset(w, midY)
            val topLeft = Offset(tipInset, 2.dp.toPx())
            val topRight = Offset(w - tipInset, 2.dp.toPx())
            val bottomLeft = Offset(tipInset, h - 2.dp.toPx())
            val bottomRight = Offset(w - tipInset, h - 2.dp.toPx())
            val apexTop = Offset(midX, 0f)
            val apexBottom = Offset(midX, h)
            val centerPt = Offset(midX, midY)

            // 外轮廓菱形六边棱柱
            val prismPath = Path().apply {
                moveTo(leftTip.x, leftTip.y)
                lineTo(topLeft.x, topLeft.y)
                lineTo(apexTop.x, apexTop.y)
                lineTo(topRight.x, topRight.y)
                lineTo(rightTip.x, rightTip.y)
                lineTo(bottomRight.x, bottomRight.y)
                lineTo(apexBottom.x, apexBottom.y)
                lineTo(bottomLeft.x, bottomLeft.y)
                close()
            }

            // 底层深红渐变
            drawPath(
                prismPath,
                brush = Brush.horizontalGradient(
                    colors = listOf(palette.rubyDark, palette.ruby, palette.rubyLight, palette.ruby, palette.rubyDark)
                )
            )

            // 上半高光切面
            val upperFacet = Path().apply {
                moveTo(leftTip.x, leftTip.y)
                lineTo(topLeft.x, topLeft.y)
                lineTo(apexTop.x, apexTop.y)
                lineTo(topRight.x, topRight.y)
                lineTo(rightTip.x, rightTip.y)
                lineTo(centerPt.x, centerPt.y)
                close()
            }
            drawPath(
                upperFacet,
                brush = Brush.verticalGradient(
                    colors = listOf(Color.White.copy(alpha = 0.22f), Color.Transparent)
                )
            )

            // 下半深邃阴影切面
            val lowerRightFacet = Path().apply {
                moveTo(centerPt.x, centerPt.y)
                lineTo(rightTip.x, rightTip.y)
                lineTo(bottomRight.x, bottomRight.y)
                lineTo(apexBottom.x, apexBottom.y)
                close()
            }
            drawPath(lowerRightFacet, color = Color.Black.copy(alpha = 0.24f))

            // 内部几何棱线与金丝描边
            val ridgeColor = Color.White.copy(alpha = 0.26f)
            drawLine(ridgeColor, leftTip, rightTip, strokeWidth = 0.75.dp.toPx())
            drawLine(ridgeColor.copy(alpha = 0.18f), apexTop, apexBottom, strokeWidth = 0.7.dp.toPx())
            drawPath(
                prismPath,
                color = palette.gold.copy(alpha = 0.65f),
                style = Stroke(width = 0.95.dp.toPx(), join = StrokeJoin.Miter)
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                color = Color.White,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                letterSpacing = 3.2.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    color = Color.White.copy(alpha = 0.88f),
                    fontSize = 10.5.sp,
                    letterSpacing = 1.4.sp,
                    fontWeight = FontWeight.Normal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * 极简编排式菜单行（呼应参考图 `• ───  NEW GAME  新游戏` 的美学节奏）。
 */
@Composable
fun AtelierMenuItem(
    englishLabel: String,
    chineseLabel: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    isAccent: Boolean = false,
    onClick: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    val palette = CrystalAtelierPalette.current()
    Row(
        modifier = modifier
            .fillMaxWidth()
            .let { if (onClick != null) it.clickable(onClick = onClick) else it }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 锚点微圆 + 细引线
        Box(
            modifier = Modifier
                .size(4.5.dp)
                .graphicsLayer { rotationZ = 45f }
                .background(if (isAccent) palette.ruby else palette.inkMuted)
        )
        Spacer(Modifier.width(5.dp))
        Box(
            modifier = Modifier
                .width(18.dp)
                .height(0.8.dp)
                .background(if (isAccent) palette.ruby.copy(alpha = 0.55f) else palette.hairlineStrong)
        )
        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = englishLabel,
                    fontFamily = FontFamily.Serif,
                    fontSize = 14.5.sp,
                    letterSpacing = 1.6.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isAccent) palette.ruby else palette.ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = chineseLabel,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp,
                    color = if (isAccent) palette.ruby.copy(alpha = 0.85f) else palette.inkMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    fontSize = 11.5.sp,
                    color = palette.inkSubtle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}

/**
 * 档案风分节细线标题（`◆ ───  SECTION // 中文`）。
 */
@Composable
fun AtelierSectionRule(
    englishTag: String,
    chineseTitle: String,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null
) {
    val palette = CrystalAtelierPalette.current()
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .graphicsLayer { rotationZ = 45f }
                .background(palette.ruby)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = englishTag,
            fontFamily = FontFamily.Serif,
            fontSize = 11.sp,
            letterSpacing = 2.0.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.ruby
        )
        Text(
            text = "  //  ",
            fontSize = 10.sp,
            color = palette.inkSubtle
        )
        Text(
            text = chineseTitle,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.8.sp,
            color = palette.ink
        )
        Spacer(Modifier.width(10.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .height(0.75.dp)
                .background(palette.hairline)
        )
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}

/**
 * 底部档案注脚线（呼应参考图 `ARCHIVE // 槽位 01 ...`）。
 */
@Composable
fun AtelierMetadataFooter(
    prefix: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    val palette = CrystalAtelierPalette.current()
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.75.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(palette.hairlineStrong, palette.hairline, Color.Transparent)
                    )
                )
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = prefix,
                fontFamily = FontFamily.Serif,
                fontSize = 10.sp,
                letterSpacing = 1.6.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.inkMuted
            )
            Text(
                text = " // ",
                fontSize = 10.sp,
                color = palette.ruby.copy(alpha = 0.8f)
            )
            Text(
                text = detail,
                fontSize = 10.5.sp,
                letterSpacing = 0.4.sp,
                color = palette.inkSubtle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * 双界面风格实时选择卡片（可在「设置」与「主题设置」中一键切换 经典拾光 ↔ 晶曜雅韵）。
 */
@Composable
fun UiStyleChooserCard(
    currentStyle: AppUiStyle,
    onStyleSelected: (AppUiStyle) -> Unit,
    onOpenPortalPreview: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
) {
    val isElegantActive = currentStyle == AppUiStyle.ELEGANT
    val palette = CrystalAtelierPalette.current()

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (isElegantActive) 12.dp else 22.dp),
        color = containerColor,
        border = BorderStroke(
            if (isElegantActive) 0.8.dp else 0.9.dp,
            if (isElegantActive) palette.hairline else borderColor
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isElegantActive) "UI ATELIER // 界面视觉风格" else "界面视觉风格",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = if (isElegantActive) FontFamily.Serif else FontFamily.Default,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = if (isElegantActive) 0.8.sp else 0.sp
                    )
                    Text(
                        text = "随时自由切换全新「晶曜雅韵」高雅界面或保留经典样式",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (onOpenPortalPreview != null) {
                    Surface(
                        onClick = onOpenPortalPreview,
                        shape = if (isElegantActive) RoundedCornerShape(6.dp) else RoundedCornerShape(50),
                        color = palette.rubySoft,
                        border = BorderStroke(0.75.dp, palette.ruby.copy(alpha = 0.45f))
                    ) {
                        Text(
                            text = "◆ 赏析",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.ruby,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StyleOptionTile(
                    title = "经典拾光",
                    englishTag = "CLASSIC",
                    description = "圆润卡片 · 自由配色",
                    selected = currentStyle == AppUiStyle.CLASSIC,
                    isElegantPreview = false,
                    onClick = { onStyleSelected(AppUiStyle.CLASSIC) },
                    modifier = Modifier.weight(1f)
                )
                StyleOptionTile(
                    title = "晶曜雅韵",
                    englishTag = "ATELIER",
                    description = "冰瓷留白 · 晶棱细线",
                    selected = currentStyle == AppUiStyle.ELEGANT,
                    isElegantPreview = true,
                    onClick = { onStyleSelected(AppUiStyle.ELEGANT) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun StyleOptionTile(
    title: String,
    englishTag: String,
    description: String,
    selected: Boolean,
    isElegantPreview: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = CrystalAtelierPalette.current()
    val accentColor = if (isElegantPreview) palette.ruby else Color(0xFF0E7C86)
    val tileShape = RoundedCornerShape(if (isElegantPreview) 10.dp else 16.dp)

    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = tileShape,
        color = if (selected) {
            if (isElegantPreview) palette.rubySoft.copy(alpha = if (palette.isDark) 0.55f else 0.72f)
            else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.65f)
        },
        border = BorderStroke(
            width = if (selected) 1.4.dp else 0.75.dp,
            color = if (selected) accentColor else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 迷你实时视觉预览窗
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .clip(RoundedCornerShape(if (isElegantPreview) 6.dp else 10.dp))
                    .background(
                        if (isElegantPreview) {
                            Brush.linearGradient(listOf(palette.canvasTop, palette.canvasBottom))
                        } else {
                            Brush.linearGradient(
                                if (palette.isDark) listOf(Color(0xFF17262A), Color(0xFF1D2430))
                                else listOf(Color(0xFFE7F8F4), Color(0xFFF3F7FB))
                            )
                        }
                    )
                    .border(
                        0.6.dp,
                        if (isElegantPreview) palette.hairline else Color(0xFF0E7C86).copy(alpha = 0.22f),
                        RoundedCornerShape(if (isElegantPreview) 6.dp else 10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isElegantPreview) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FacetedCrystalEmblem(size = 46.dp, animated = false)
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.75f)
                                    .height(2.dp)
                                    .background(palette.inkMuted.copy(alpha = 0.6f))
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.55f)
                                    .height(2.dp)
                                    .background(palette.hairlineStrong)
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(
                                        Brush.horizontalGradient(listOf(palette.rubyDark, palette.ruby, palette.rubyDark))
                                    )
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(20.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFF0E7C86).copy(alpha = 0.78f))
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(20.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFF4A90E2).copy(alpha = 0.75f))
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.72f)
                                .height(16.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFF28A387).copy(alpha = 0.65f))
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) accentColor else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                    Text(
                        text = englishTag,
                        fontFamily = FontFamily.Serif,
                        fontSize = 9.5.sp,
                        letterSpacing = 1.4.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Box(
                    modifier = Modifier
                        .size(if (selected) 8.dp else 6.dp)
                        .graphicsLayer { rotationZ = 45f }
                        .background(
                            if (selected) accentColor else Color.Transparent
                        )
                        .border(
                            1.dp,
                            if (selected) accentColor else MaterialTheme.colorScheme.outline
                        )
                )
            }
            Text(
                text = description,
                fontSize = 10.5.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * 致敬参考图构图的全屏画廊式「晶曜雅韵」体验入口弹窗：
 * 左侧/上方呈现多面深红晶核与星轨细线，右侧/下方呈现极简编排式菜单与晶棱主按钮。
 */
@Composable
fun AtelierWelcomePortalDialog(
    currentStyle: AppUiStyle,
    onSelectStyle: (AppUiStyle) -> Unit,
    onDismiss: () -> Unit
) {
    val palette = CrystalAtelierPalette.current()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 24.dp)
                .widthIn(max = 680.dp),
            shape = RoundedCornerShape(14.dp),
            color = palette.canvasTop,
            border = BorderStroke(0.9.dp, palette.hairlineStrong.copy(alpha = 0.7f)),
            shadowElevation = 12.dp
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWide = maxWidth >= 520.dp

                CrystalAtelierBackdrop(
                    modifier = Modifier.matchParentSize(),
                    showCornerFiligree = true,
                    accentIntensity = 1.15f
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(24.dp)
                        ) {
                            Box(
                                modifier = Modifier.weight(0.95f),
                                contentAlignment = Alignment.Center
                            ) {
                                FacetedCrystalEmblem(size = 188.dp, animated = true)
                            }
                            Column(
                                modifier = Modifier.weight(1.05f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                PortalMenuContent(
                                    currentStyle = currentStyle,
                                    onSelectStyle = onSelectStyle,
                                    onDismiss = onDismiss
                                )
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            FacetedCrystalEmblem(size = 152.dp, animated = true)
                            PortalMenuContent(
                                currentStyle = currentStyle,
                                onSelectStyle = onSelectStyle,
                                onDismiss = onDismiss
                            )
                        }
                    }

                    AtelierMetadataFooter(
                        prefix = "ARCHIVE",
                        detail = "CUMT SHIGUANG · 晶曜雅韵 UI | 随时可在「我的」与经典界面自由切换"
                    )
                }
            }
        }
    }
}

@Composable
private fun PortalMenuContent(
    currentStyle: AppUiStyle,
    onSelectStyle: (AppUiStyle) -> Unit,
    onDismiss: () -> Unit
) {
    val isElegant = currentStyle == AppUiStyle.ELEGANT
    AtelierMenuItem(
        englishLabel = "ATELIER UI",
        chineseLabel = "晶曜雅韵 · 高雅新界面",
        isAccent = true,
        onClick = {
            onSelectStyle(AppUiStyle.ELEGANT)
            onDismiss()
        }
    )
    AtelierMenuItem(
        englishLabel = "CLASSIC UI",
        chineseLabel = "经典拾光 · 保留原界面",
        isAccent = false,
        onClick = {
            onSelectStyle(AppUiStyle.CLASSIC)
            onDismiss()
        }
    )
    AtelierMenuItem(
        englishLabel = "CLOSE",
        chineseLabel = "返回当前页面",
        isAccent = false,
        onClick = onDismiss
    )
    Spacer(Modifier.height(10.dp))
    CrystalPrismButton(
        title = if (isElegant) "CONTINUE" else "ENTER ATELIER",
        subtitle = if (isElegant) "继续使用晶曜雅韵" else "立即开启晶曜雅韵",
        onClick = {
            onSelectStyle(AppUiStyle.ELEGANT)
            onDismiss()
        },
        modifier = Modifier.fillMaxWidth()
    )
}
