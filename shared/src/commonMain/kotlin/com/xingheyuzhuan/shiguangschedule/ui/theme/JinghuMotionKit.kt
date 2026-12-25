package com.xingheyuzhuan.shiguangschedule.ui.theme

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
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
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sin

/**
 * 镜湖青瓷 · 中国矿业大学专属设计色板（日间晴白瓷面 + 暗夜玄墨曜石，主色镜湖青碧 + 暖琥珀金点缀）。
 */
@Immutable
data class JinghuColors(
    val isDark: Boolean,
    val canvasTop: Color,
    val canvasBottom: Color,
    val auroraCyan: Color,
    val auroraAmber: Color,
    val dotColor: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfaceMuted: Color,
    val ink: Color,
    val inkSecondary: Color,
    val inkMuted: Color,
    val hairline: Color,
    val hairlineStrong: Color,
    val cyan: Color,
    val cyanBright: Color,
    val cyanDeep: Color,
    val cyanSoft: Color,
    val amber: Color,
    val amberBright: Color,
    val amberSoft: Color,
    val jade: Color,
    val jadeSoft: Color,
    val vermilion: Color,
    val vermilionSoft: Color,
    val dockBg: Color,
    val dockBorder: Color
)

@Immutable
data class JinghuCourseTone(
    val accent: Color,
    val container: Color,
    val border: Color,
    val titleInk: Color,
    val subInk: Color
)

object JinghuPalette {
    val Light = JinghuColors(
        isDark = false,
        canvasTop = Color(0xFFF6FAFA),
        canvasBottom = Color(0xFFECF3F3),
        auroraCyan = Color(0xFF28B5B0),
        auroraAmber = Color(0xFFE8B04A),
        dotColor = Color(0xFF0A6C74),
        surface = Color(0xFFFFFFFF),
        surfaceElevated = Color(0xFFFDFEFE),
        surfaceMuted = Color(0xFFF1F7F7),
        ink = Color(0xFF0F1E22),
        inkSecondary = Color(0xFF475E64),
        inkMuted = Color(0xFF7A9096),
        hairline = Color(0xFFD7E5E5),
        hairlineStrong = Color(0xFFB5CCCC),
        cyan = Color(0xFF0A6C74),
        cyanBright = Color(0xFF1498A3),
        cyanDeep = Color(0xFF06484E),
        cyanSoft = Color(0xFFE3F5F4),
        amber = Color(0xFFC4831D),
        amberBright = Color(0xFFE2A236),
        amberSoft = Color(0xFFFFF3DC),
        jade = Color(0xFF187A5B),
        jadeSoft = Color(0xFFE1F6EE),
        vermilion = Color(0xFFC43B2B),
        vermilionSoft = Color(0xFFFFEAE6),
        dockBg = Color(0xF5FFFFFF),
        dockBorder = Color(0xFFC6DADA)
    )

    val Dark = JinghuColors(
        isDark = true,
        canvasTop = Color(0xFF090F12),
        canvasBottom = Color(0xFF0E171B),
        auroraCyan = Color(0xFF2BB7AE),
        auroraAmber = Color(0xFFE6A93C),
        dotColor = Color(0xFF56C2BC),
        surface = Color(0xFF101A1E),
        surfaceElevated = Color(0xFF162329),
        surfaceMuted = Color(0xFF1B2B31),
        ink = Color(0xFFECF4F5),
        inkSecondary = Color(0xFF97B0B5),
        inkMuted = Color(0xFF637C82),
        hairline = Color(0xFF21333A),
        hairlineStrong = Color(0xFF334C55),
        cyan = Color(0xFF39C5BB),
        cyanBright = Color(0xFF63E3DA),
        cyanDeep = Color(0xFF0D4449),
        cyanSoft = Color(0xFF113338),
        amber = Color(0xFFF0B44C),
        amberBright = Color(0xFFFFCE78),
        amberSoft = Color(0xFF362811),
        jade = Color(0xFF4CD6A1),
        jadeSoft = Color(0xFF113529),
        vermilion = Color(0xFFFF8676),
        vermilionSoft = Color(0xFF3F1C18),
        dockBg = Color(0xEE121E23),
        dockBorder = Color(0xFF2B414A)
    )

    @Composable
    fun current(): JinghuColors = if (LocalIsDarkTheme.current) Dark else Light

    // 12 组矿大青瓷与矿石灵感课程色（高辨识、零刺眼荧光紫）
    private val lightCourseAccents = listOf(
        Color(0xFF0A6C74), // 镜湖青碧
        Color(0xFF1B6CA8), // 晴空矿蓝
        Color(0xFF1B7A5A), // 松翠玉绿
        Color(0xFFC47B1B), // 暖阳琥珀
        Color(0xFF2E6B8A), // 霁青湖蓝
        Color(0xFFBF4E38), // 陶釉珊瑚
        Color(0xFF45734E), // 竹韵青苔
        Color(0xFF345982), // 深岚藏青
        Color(0xFF9E642C), // 古铜赭石
        Color(0xFF157D82), // 碧潭浅青
        Color(0xFF8C4656), // 暗梅绯红
        Color(0xFF4B6873)  // 远山青灰
    )

    private val darkCourseAccents = listOf(
        Color(0xFF43D1C7),
        Color(0xFF63B3ED),
        Color(0xFF56D6A4),
        Color(0xFFF2BC5B),
        Color(0xFF72C3E6),
        Color(0xFFFF8E7A),
        Color(0xFF8BD18F),
        Color(0xFF88AEE0),
        Color(0xFFE0A46C),
        Color(0xFF53DAD6),
        Color(0xFFE58C9E),
        Color(0xFF94B5C2)
    )

    fun courseTone(colorIndex: Int, isDark: Boolean, isExam: Boolean = false): JinghuCourseTone {
        if (isExam) {
            return if (isDark) {
                JinghuCourseTone(
                    accent = Color(0xFFFF7F6B),
                    container = Color(0xFF341815),
                    border = Color(0xFFFF7F6B).copy(alpha = 0.52f),
                    titleInk = Color(0xFFFFE7E3),
                    subInk = Color(0xFFE6B7AF)
                )
            } else {
                JinghuCourseTone(
                    accent = Color(0xFFC43B2B),
                    container = Color(0xFFFFF1EE),
                    border = Color(0xFFC43B2B).copy(alpha = 0.36f),
                    titleInk = Color(0xFF5A140B),
                    subInk = Color(0xFF8F3E34)
                )
            }
        }
        val safeIdx = ((colorIndex % lightCourseAccents.size) + lightCourseAccents.size) % lightCourseAccents.size
        return if (isDark) {
            val accent = darkCourseAccents[safeIdx]
            val tintedDark = lerp(Color(0xFF121E23), accent, 0.11f)
            JinghuCourseTone(
                accent = accent,
                container = tintedDark,
                border = accent.copy(alpha = 0.32f),
                titleInk = Color(0xFFEDF5F6),
                subInk = Color(0xFFA9C0C5)
            )
        } else {
            val accent = lightCourseAccents[safeIdx]
            val tintedLight = lerp(Color(0xFFFFFFFF), accent, 0.065f)
            JinghuCourseTone(
                accent = accent,
                container = tintedLight,
                border = accent.copy(alpha = 0.24f),
                titleInk = Color(0xFF102226),
                subInk = Color(0xFF4C646A)
            )
        }
    }
}

private fun smootherstep01(t: Float): Float {
    val x = t.coerceIn(0f, 1f)
    return x * x * x * (x * (x * 6f - 15f) + 10f)
}

private fun smoothstep(edge0: Float, edge1: Float, x: Float): Float {
    val t = ((x - edge0) / (edge1 - edge0)).coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}

/**
 * React Bits `DotGrid` + `Aurora` 原生 Compose 移植：
 * 边缘平滑衰减（smootherstep01）精密点阵 + 极轻微呼吸感的镜湖青/暖琥珀极光光晕。
 * 严格避免紫色模板脸，极低 GPU 负载。
 */
@Composable
fun JinghuDotAuroraBackdrop(
    modifier: Modifier = Modifier,
    dotSpacing: Dp = 24.dp,
    auroraIntensity: Float = 1f,
    showDotGrid: Boolean = true,
    animateAurora: Boolean = true
) {
    val palette = JinghuPalette.current()
    val phase: Float = if (animateAurora) {
        val infiniteTransition = rememberInfiniteTransition(label = "jinghuAurora")
        val anim by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2.0 * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 18000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "auroraPhase"
        )
        anim
    } else {
        0.4f
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        // 1. 日间晴白 / 暗夜玄墨底色渐变
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(palette.canvasTop, palette.canvasBottom)
            )
        )

        // 2. React Bits Aurora 风格双光晕（镜湖青 + 暖琥珀金，呼吸漂移）
        val driftX1 = cos(phase) * size.width * 0.06f
        val driftY1 = sin(phase * 0.8f) * size.height * 0.04f
        val cyanCenter = Offset(size.width * 0.18f + driftX1, size.height * 0.10f + driftY1)
        val cyanRadius = size.maxDimension * 0.56f
        val cyanAlpha = (if (palette.isDark) 0.17f else 0.13f) * auroraIntensity
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.auroraCyan.copy(alpha = cyanAlpha),
                    palette.auroraCyan.copy(alpha = cyanAlpha * 0.35f),
                    Color.Transparent
                ),
                center = cyanCenter,
                radius = cyanRadius
            ),
            radius = cyanRadius,
            center = cyanCenter
        )

        val driftX2 = sin(phase * 0.7f) * size.width * 0.05f
        val driftY2 = cos(phase * 0.9f) * size.height * 0.04f
        val amberCenter = Offset(size.width * 0.86f + driftX2, size.height * 0.24f + driftY2)
        val amberRadius = size.maxDimension * 0.44f
        val amberAlpha = (if (palette.isDark) 0.11f else 0.095f) * auroraIntensity
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.auroraAmber.copy(alpha = amberAlpha),
                    palette.auroraAmber.copy(alpha = amberAlpha * 0.28f),
                    Color.Transparent
                ),
                center = amberCenter,
                radius = amberRadius
            ),
            radius = amberRadius,
            center = amberCenter
        )

        // 3. React Bits DotGrid 精密点阵（带 fragment shader 同款 smootherstep01 边缘羽化）
        if (showDotGrid) {
            val gapPx = dotSpacing.toPx().coerceAtLeast(14f)
            val baseDotRadius = 1.15.dp.toPx()
            val maxDotAlpha = (if (palette.isDark) 0.16f else 0.13f) * auroraIntensity
            val fadeZone = 0.26f * size.minDimension.coerceAtLeast(1f)
            val cols = (size.width / gapPx).toInt() + 1
            val rows = (size.height / gapPx).toInt() + 1
            val offsetX = (size.width - (cols - 1) * gapPx) * 0.5f
            val offsetY = (size.height - (rows - 1) * gapPx) * 0.5f

            for (r in 0 until rows) {
                val y = offsetY + r * gapPx
                val edgeY = minOf(y, size.height - y)
                val fadeY = smootherstep01(edgeY / fadeZone)
                if (fadeY <= 0.02f) continue
                for (c in 0 until cols) {
                    val x = offsetX + c * gapPx
                    val edgeX = minOf(x, size.width - x)
                    val fade = fadeY * smootherstep01(edgeX / fadeZone)
                    if (fade <= 0.02f) continue
                    drawCircle(
                        color = palette.dotColor.copy(alpha = maxDotAlpha * fade),
                        radius = baseDotRadius,
                        center = Offset(x, y)
                    )
                }
            }
        }
    }
}

private data class SparkBurst(
    val x: Float,
    val y: Float,
    val startNanos: Long
)

/**
 * React Bits `ClickSpark` 原生 Compose 移植：
 * 点击任意位置时从精确触点迸发 8 条 ease-out 放射星芒（镜湖青 + 琥珀金交替），
 * 仅在迸发 420ms 期间运行帧回调，空闲零开销且不拦截任何点击/滚动事件。
 */
@Composable
fun ClickSparkBox(
    modifier: Modifier = Modifier,
    sparkRadius: Dp = 26.dp,
    sparkSize: Dp = 9.dp,
    sparkCount: Int = 8,
    durationMs: Long = 420L,
    enabled: Boolean = true,
    sparkColors: List<Color>? = null,
    contentAlignment: Alignment = Alignment.TopStart,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = JinghuPalette.current()
    val colors = sparkColors ?: remember(palette) {
        listOf(palette.cyanBright, palette.amberBright)
    }
    val bursts = remember { mutableStateListOf<SparkBurst>() }
    var frameNanos by remember { mutableLongStateOf(0L) }

    LaunchedEffect(bursts.size) {
        if (bursts.isEmpty()) return@LaunchedEffect
        val durationNanos = durationMs * 1_000_000L
        while (bursts.isNotEmpty()) {
            withFrameNanos { now ->
                frameNanos = now
                for (i in bursts.indices) {
                    if (bursts[i].startNanos == 0L) {
                        bursts[i] = bursts[i].copy(startNanos = now)
                    }
                }
                bursts.removeAll { it.startNanos != 0L && now - it.startNanos >= durationNanos }
            }
        }
        frameNanos = 0L
    }

    Box(
        modifier = modifier
            .then(
                if (enabled) {
                    Modifier.pointerInput(Unit) {
                        awaitPointerEventScope {
                            while (true) {
                                val event = awaitPointerEvent(PointerEventPass.Initial)
                                if (event.type == PointerEventType.Press) {
                                    val pos = event.changes.firstOrNull()?.position
                                    if (pos != null) {
                                        if (bursts.size >= 8) bursts.removeAt(0)
                                        bursts.add(SparkBurst(pos.x, pos.y, 0L))
                                    }
                                }
                            }
                        }
                    }
                } else Modifier
            )
            .drawWithContent {
                drawContent()
                if (bursts.isEmpty() || frameNanos == 0L) return@drawWithContent
                val durationNanos = durationMs * 1_000_000f
                val maxRadiusPx = sparkRadius.toPx()
                val baseLenPx = sparkSize.toPx()
                val strokeW = 1.8.dp.toPx()

                for (i in bursts.indices) {
                    val b = bursts[i]
                    if (b.startNanos == 0L) continue
                    val p = ((frameNanos - b.startNanos) / durationNanos).coerceIn(0f, 1f)
                    if (p >= 1f) continue
                    // React Bits ClickSpark exact ease-out: 1 - (1 - t)^3
                    val ease = 1f - (1f - p).pow(3f)
                    val dist = maxRadiusPx * ease
                    val len = baseLenPx * (1f - p).pow(1.6f)
                    val fade = 1f - smoothstep(0.55f, 1f, p)
                    if (fade <= 0.01f) continue

                    for (k in 0 until sparkCount) {
                        val angle = (2.0 * PI * k / sparkCount).toFloat()
                        val cosA = cos(angle)
                        val sinA = sin(angle)
                        val x1 = b.x + cosA * dist
                        val y1 = b.y + sinA * dist
                        val x2 = b.x + cosA * (dist + len.coerceAtLeast(0.5f))
                        val y2 = b.y + sinA * (dist + len.coerceAtLeast(0.5f))
                        val sparkColor = colors[k % colors.size]
                        // 柔和外光晕 + 锐利核心线
                        drawLine(
                            color = sparkColor.copy(alpha = fade * 0.28f),
                            start = Offset(x1, y1),
                            end = Offset(x2, y2),
                            strokeWidth = strokeW * 3f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = sparkColor.copy(alpha = fade),
                            start = Offset(x1, y1),
                            end = Offset(x2, y2),
                            strokeWidth = strokeW,
                            cap = StrokeCap.Round
                        )
                    }
                }
            },
        contentAlignment = contentAlignment,
        content = content
    )
}

/**
 * Aceternity UI `GlareCard` + `3D Card` + React Bits `SpotlightCard` + `TiltedCard` 原生 Compose 融合组件：
 * - 实时追踪触摸/悬停坐标（PointerEventPass.Initial，零手势冲突）
 * - 3D 透视倾角弹簧（rotationX / rotationY + cameraDistance）
 * - React Bits 同款高斯衰减聚光（exp(-4.6 * g^2)）与边界微光描边
 */
@Composable
fun SpotlightTiltCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    cornerRadius: Dp = 20.dp,
    containerColor: Color? = null,
    borderColor: Color? = null,
    spotlightColor: Color? = null,
    tiltAmplitude: Float = 5.5f,
    enableClickSpark: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    val palette = JinghuPalette.current()
    val resolvedBg = containerColor ?: palette.surface
    val resolvedBorder = borderColor ?: palette.hairline
    val resolvedSpotlight = spotlightColor ?: palette.cyanBright
    val shape = RoundedCornerShape(cornerRadius)

    var cardSize by remember { mutableStateOf(IntSize.Zero) }
    var pointerPos by remember { mutableStateOf(Offset.Unspecified) }
    var pointerActive by remember { mutableStateOf(false) }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val nx = if (pointerActive && cardSize.width > 0 && pointerPos != Offset.Unspecified) {
        ((pointerPos.x / cardSize.width.toFloat()) * 2f - 1f).coerceIn(-1f, 1f)
    } else 0f
    val ny = if (pointerActive && cardSize.height > 0 && pointerPos != Offset.Unspecified) {
        ((pointerPos.y / cardSize.height.toFloat()) * 2f - 1f).coerceIn(-1f, 1f)
    } else 0f

    val rotY by animateFloatAsState(
        targetValue = nx * tiltAmplitude,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 300f),
        label = "tiltRotY"
    )
    val rotX by animateFloatAsState(
        targetValue = -ny * tiltAmplitude,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 300f),
        label = "tiltRotX"
    )
    val scale by animateFloatAsState(
        targetValue = if (onClick != null && isPressed) 0.982f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
        label = "tiltScale"
    )
    val spotPresence by animateFloatAsState(
        targetValue = if (pointerActive || isPressed) 1f else 0f,
        animationSpec = tween(durationMillis = 240, easing = FastOutSlowInEasing),
        label = "spotPresence"
    )

    val pointerTracker = Modifier
        .onSizeChanged { cardSize = it }
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val pos = event.changes.firstOrNull()?.position
                    when (event.type) {
                        PointerEventType.Enter, PointerEventType.Press -> {
                            if (pos != null) {
                                pointerPos = pos
                                pointerActive = true
                            }
                        }
                        PointerEventType.Move -> {
                            if (event.changes.all { it.isConsumed }) {
                                pointerActive = false
                            } else if (pos != null) {
                                pointerPos = pos
                                pointerActive = true
                            }
                        }
                        PointerEventType.Release, PointerEventType.Exit -> {
                            pointerActive = false
                        }
                        else -> Unit
                    }
                }
            }
        }

    val coreCard: @Composable () -> Unit = {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationX = rotX
                    rotationY = rotY
                    scaleX = scale
                    scaleY = scale
                    cameraDistance = 12f * density
                }
                .then(pointerTracker)
                .clip(shape)
                .let { mod ->
                    if (onClick != null) {
                        mod.clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onClick
                        )
                    } else mod
                }
                .drawWithContent {
                    drawContent()
                    // 顶部细腻陶瓷反光棱线
                    drawLine(
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = if (palette.isDark) 0.14f else 0.75f),
                                Color.Transparent
                            )
                        ),
                        start = Offset(size.width * 0.08f, 0.8.dp.toPx()),
                        end = Offset(size.width * 0.92f, 0.8.dp.toPx()),
                        strokeWidth = 1.dp.toPx()
                    )
                    // 交互式聚光与高光光泽（SpotlightCard + GlareCard）
                    if (spotPresence > 0.01f && pointerPos != Offset.Unspecified) {
                        val spotRadius = size.maxDimension * 0.65f
                        val fillAlpha = (if (palette.isDark) 0.16f else 0.11f) * spotPresence
                        drawCircle(
                            brush = Brush.radialGradient(
                                colorStops = arrayOf(
                                    0.0f to resolvedSpotlight.copy(alpha = fillAlpha),
                                    0.35f to resolvedSpotlight.copy(alpha = fillAlpha * 0.45f),
                                    0.72f to resolvedSpotlight.copy(alpha = fillAlpha * 0.08f),
                                    1.0f to Color.Transparent
                                ),
                                center = pointerPos,
                                radius = spotRadius
                            ),
                            radius = spotRadius,
                            center = pointerPos
                        )
                        // 边框定向高光描边（EDGE_STYLE）
                        val rimRadius = size.maxDimension * 0.55f
                        val rimAlpha = (if (palette.isDark) 0.62f else 0.46f) * spotPresence
                        drawRoundRect(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    resolvedSpotlight.copy(alpha = rimAlpha),
                                    Color.Transparent
                                ),
                                center = pointerPos,
                                radius = rimRadius
                            ),
                            cornerRadius = CornerRadius(cornerRadius.toPx(), cornerRadius.toPx()),
                            style = Stroke(width = 1.3.dp.toPx())
                        )
                    }
                },
            shape = shape,
            color = resolvedBg,
            border = BorderStroke(0.9.dp, resolvedBorder),
            tonalElevation = 0.dp
        ) {
            Column(content = content)
        }
    }

    if (onClick != null && enableClickSpark) {
        ClickSparkBox(
            modifier = modifier,
            sparkRadius = 24.dp,
            sparkSize = 8.dp
        ) {
            coreCard()
        }
    } else {
        Box(modifier = modifier) {
            coreCard()
        }
    }
}

/**
 * Aceternity UI `MovingBorder` 原生 Compose 移植：
 * 使用 Path + PathMeasure 沿圆角矩形轮廓轨迹精准驱动流光彗星，
 * 仅透出外圈 1.4dp 边框，内层承托干净卡片内容。
 */
@Composable
fun MovingBorderSurface(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    borderWidth: Dp = 1.5.dp,
    durationMs: Int = 3400,
    cometColor: Color? = null,
    secondaryCometColor: Color? = null,
    baseBorderColor: Color? = null,
    containerColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = JinghuPalette.current()
    val primaryGlow = cometColor ?: palette.cyanBright
    val secondGlow = secondaryCometColor ?: palette.amberBright
    val staticBorder = baseBorderColor ?: palette.hairline
    val innerBg = containerColor ?: palette.surface

    val infiniteTransition = rememberInfiniteTransition(label = "movingBorder")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMs, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "borderOrbit"
    )

    val outerShape = RoundedCornerShape(cornerRadius)
    val innerCorner = (cornerRadius - borderWidth).coerceAtLeast(4.dp)
    val innerShape = RoundedCornerShape(innerCorner)
    val outlinePath = remember { Path() }
    val pathMeasure = remember { PathMeasure() }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (onClick != null && isPressed) 0.975f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
        label = "movingBorderScale"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(outerShape)
            .let { mod ->
                if (onClick != null) {
                    mod.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick
                    )
                } else mod
            }
            .drawWithContent {
                val rPx = cornerRadius.toPx()
                // 底框静态色
                drawRoundRect(
                    color = staticBorder.copy(alpha = 0.72f),
                    cornerRadius = CornerRadius(rPx, rPx)
                )
                // 构建外轮廓路径并采样彗星坐标（复刻 Aceternity getPointAtLength）
                outlinePath.reset()
                outlinePath.addRoundRect(
                    RoundRect(
                        rect = Rect(Offset.Zero, size),
                        cornerRadius = CornerRadius(rPx, rPx)
                    )
                )
                pathMeasure.setPath(outlinePath, forceClosed = true)
                val totalLen = pathMeasure.length
                if (totalLen > 1f) {
                    val cometRadius = (size.maxDimension * 0.34f).coerceIn(44.dp.toPx(), 130.dp.toPx())
                    val pos1 = pathMeasure.getPosition((progress * totalLen) % totalLen)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primaryGlow,
                                primaryGlow.copy(alpha = 0.45f),
                                Color.Transparent
                            ),
                            center = pos1,
                            radius = cometRadius
                        ),
                        radius = cometRadius,
                        center = pos1
                    )
                    val pos2 = pathMeasure.getPosition(((progress + 0.5f) % 1f) * totalLen)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                secondGlow.copy(alpha = 0.85f),
                                secondGlow.copy(alpha = 0.32f),
                                Color.Transparent
                            ),
                            center = pos2,
                            radius = cometRadius * 0.78f
                        ),
                        radius = cometRadius * 0.78f,
                        center = pos2
                    )
                }
                drawContent()
            }
            .padding(borderWidth)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(innerShape)
                .background(innerBg),
            content = content
        )
    }
}

/**
 * 结合 Aceternity `MovingBorder` + React Bits `ClickSpark` 的高质感主行动按钮。
 */
@Composable
fun MovingBorderButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    height: Dp = 48.dp,
    cornerRadius: Dp = 14.dp,
    leading: (@Composable () -> Unit)? = null
) {
    val palette = JinghuPalette.current()
    val bgBrush = Brush.horizontalGradient(
        colors = if (palette.isDark) {
            listOf(Color(0xFF0E454B), Color(0xFF145E65))
        } else {
            listOf(palette.cyan, palette.cyanDeep)
        }
    )

    ClickSparkBox(
        modifier = modifier,
        sparkRadius = 26.dp,
        sparkSize = 9.dp
    ) {
        MovingBorderSurface(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = cornerRadius,
            borderWidth = 1.5.dp,
            durationMs = 3200,
            cometColor = palette.amberBright,
            secondaryCometColor = palette.cyanBright,
            baseBorderColor = palette.cyan.copy(alpha = 0.4f),
            containerColor = Color.Transparent,
            onClick = onClick
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height)
                    .background(bgBrush)
                    .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (leading != null) {
                    leading()
                    Spacer(Modifier.width(8.dp))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.84f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

/**
 * React Bits `ShinyText` 原生 Compose 移植：
 * 余弦缓动（0.5 - cos(πt)/2）斜向扫光流经文字本体，适合问候语、状态徽章与倒计时高亮。
 */
@Composable
fun ShinyText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.titleMedium,
    baseColor: Color = MaterialTheme.colorScheme.onSurface,
    shineColor: Color? = null,
    durationMs: Int = 3200,
    maxLines: Int = 1
) {
    val palette = JinghuPalette.current()
    val resolvedShine = shineColor ?: if (palette.isDark) Color(0xFFFFFFFF) else palette.amberBright
    val infiniteTransition = rememberInfiniteTransition(label = "shinyText")
    val rawPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMs, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shineSweep"
    )
    // React Bits smooth easing: 0.5 - cos(π * t) / 2
    val eased = (0.5f - cos(PI.toFloat() * rawPhase) * 0.5f)
    val startX = -180f + eased * 720f
    val brush = Brush.linearGradient(
        colorStops = arrayOf(
            0.0f to baseColor,
            0.38f to baseColor,
            0.50f to resolvedShine,
            0.62f to baseColor,
            1.0f to baseColor
        ),
        start = Offset(startX, 0f),
        end = Offset(startX + 190f, 65f)
    )

    Text(
        text = text,
        style = style.copy(brush = brush),
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}

/**
 * React Bits `CountUp` 原生 Compose 移植：
 * 采用同款 cubicBezier(0.33, 1, 0.68, 1) easeOut 曲线与等宽数字特性（tnum），
 * 在金额、电量、绩点、倒计时等核心指标变化时平滑滚数。
 */
@Composable
fun AnimatedCountUpText(
    targetValue: Double,
    modifier: Modifier = Modifier,
    decimals: Int = 2,
    prefix: String = "",
    suffix: String = "",
    durationMs: Int = 780,
    style: TextStyle = MaterialTheme.typography.headlineSmall,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontWeight: FontWeight = FontWeight.ExtraBold,
    maxLines: Int = 1
) {
    val animValue = remember { Animatable(0f) }
    val easeOutBezier = remember { CubicBezierEasing(0.33f, 1f, 0.68f, 1f) }

    LaunchedEffect(targetValue) {
        animValue.animateTo(
            targetValue = targetValue.toFloat(),
            animationSpec = tween(durationMillis = durationMs, easing = easeOutBezier)
        )
    }

    val formatted = formatFixedDecimals(animValue.value.toDouble(), decimals)
    Text(
        text = "$prefix$formatted$suffix",
        style = style.copy(fontFeatureSettings = "tnum"),
        color = color,
        fontWeight = fontWeight,
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}

private fun formatFixedDecimals(value: Double, decimals: Int): String {
    if (decimals <= 0) return round(value).toLong().toString()
    var factor = 1L
    repeat(decimals) { factor *= 10L }
    val scaled = round(value * factor.toDouble()).toLong()
    val sign = if (scaled < 0L) "-" else ""
    val absScaled = kotlin.math.abs(scaled)
    val whole = absScaled / factor
    val frac = (absScaled % factor).toString().padStart(decimals, '0')
    return "$sign$whole.$frac"
}

/**
 * Aceternity UI `TracingBeam` 节点轨道（用于今日课表时间轴与考试时间轴）：
 * 左侧实时光束随状态呈现：进行中（脉动镜湖青光晕）、待进行（琥珀/青节点）、已结束（柔和实线）。
 */
@Composable
fun TracingBeamNodeRail(
    isFinished: Boolean,
    isLive: Boolean,
    isLast: Boolean,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val palette = JinghuPalette.current()
    val pulseAlpha: Float = if (isLive) {
        val transition = rememberInfiniteTransition(label = "liveNodePulse")
        val a by transition.animateFloat(
            initialValue = 0.28f,
            targetValue = 0.85f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulse"
        )
        a
    } else 0f

    Canvas(modifier = modifier.width(24.dp)) {
        val cx = size.width * 0.5f
        val nodeY = 14.dp.toPx()
        val trackWidth = 2.dp.toPx()

        // 下方连接光束
        if (!isLast) {
            val lineStart = Offset(cx, nodeY + 6.dp.toPx())
            val lineEnd = Offset(cx, size.height)
            drawLine(
                color = palette.hairline.copy(alpha = 0.72f),
                start = lineStart,
                end = lineEnd,
                strokeWidth = trackWidth,
                cap = StrokeCap.Round
            )
            if (isLive || !isFinished) {
                drawLine(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            if (isLive) palette.cyanBright else accentColor.copy(alpha = 0.75f),
                            if (isLive) palette.amberBright.copy(alpha = 0.75f) else accentColor.copy(alpha = 0.25f),
                            Color.Transparent
                        ),
                        startY = lineStart.y,
                        endY = lineEnd.y
                    ),
                    start = lineStart,
                    end = lineEnd,
                    strokeWidth = trackWidth + 0.6.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        // 节点光环（进行中脉动光晕）
        if (isLive) {
            drawCircle(
                color = palette.cyanBright.copy(alpha = pulseAlpha * 0.45f),
                radius = 10.dp.toPx(),
                center = Offset(cx, nodeY)
            )
        }
        // 外圆环
        drawCircle(
            color = palette.surface,
            radius = 5.5.dp.toPx(),
            center = Offset(cx, nodeY)
        )
        drawCircle(
            color = when {
                isLive -> palette.cyanBright
                isFinished -> palette.hairlineStrong
                else -> accentColor
            },
            radius = 5.5.dp.toPx(),
            center = Offset(cx, nodeY),
            style = Stroke(width = 1.6.dp.toPx())
        )
        // 内实心核
        if (!isFinished) {
            drawCircle(
                color = if (isLive) palette.amberBright else accentColor,
                radius = 2.6.dp.toPx(),
                center = Offset(cx, nodeY)
            )
        }
    }
}

/**
 * React Bits `AnimatedContent` 风格交错入场容器（平滑上浮 + 渐显）。
 */
@Composable
fun AnimatedEntrance(
    modifier: Modifier = Modifier,
    delayMillis: Int = 0,
    slideDistanceDp: Float = 12f,
    content: @Composable BoxScope.() -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        if (delayMillis > 0) kotlinx.coroutines.delay(delayMillis.toLong())
        progress.animateTo(
            targetValue = 1f,
            animationSpec = spring(dampingRatio = 0.82f, stiffness = 340f)
        )
    }
    val p = progress.value
    Box(
        modifier = modifier.graphicsLayer {
            alpha = p.coerceIn(0f, 1f)
            translationY = (1f - p) * slideDistanceDp.dp.toPx()
        },
        content = content
    )
}

/**
 * 矿大镜湖拾光极简几何徽标（同心水波圆环 + 琥珀菱星指南针，纯矢量，无杂乱装饰）。
 */
@Composable
fun JinghuEmblemMark(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    animated: Boolean = true
) {
    val palette = JinghuPalette.current()
    val pulse: Float = if (animated) {
        val transition = rememberInfiniteTransition(label = "jinghuMark")
        val v by transition.animateFloat(
            initialValue = 0.88f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "markPulse"
        )
        v
    } else 0.95f

    Canvas(modifier = modifier.size(size)) {
        val cx = this.size.width * 0.5f
        val cy = this.size.height * 0.5f
        val r = this.size.minDimension * 0.44f
        val stroke = (r * 0.085f).coerceAtLeast(1.1.dp.toPx())

        // 背景柔光
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    palette.cyanBright.copy(alpha = 0.22f * pulse),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = r * 1.15f
            ),
            radius = r * 1.15f,
            center = Offset(cx, cy)
        )
        // 外环镜湖弧
        drawArc(
            brush = Brush.sweepGradient(
                colors = listOf(palette.cyan, palette.cyanBright, palette.amberBright, palette.cyan)
            ),
            startAngle = -50f,
            sweepAngle = 290f,
            useCenter = false,
            topLeft = Offset(cx - r, cy - r),
            size = Size(r * 2f, r * 2f),
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        // 内环细水波
        val innerR = r * 0.62f
        drawCircle(
            color = palette.cyan.copy(alpha = 0.32f),
            radius = innerR,
            center = Offset(cx, cy),
            style = Stroke(width = stroke * 0.65f)
        )
        // 中心菱形光核（琥珀金 + 镜湖青双切面）
        val d = r * 0.42f
        val diamondTop = Path().apply {
            moveTo(cx, cy - d)
            lineTo(cx + d * 0.72f, cy)
            lineTo(cx - d * 0.72f, cy)
            close()
        }
        val diamondBottom = Path().apply {
            moveTo(cx - d * 0.72f, cy)
            lineTo(cx + d * 0.72f, cy)
            lineTo(cx, cy + d)
            close()
        }
        drawPath(diamondTop, color = palette.amberBright)
        drawPath(diamondBottom, color = palette.cyan)
    }
}

/**
 * 纯简体中文镜湖青瓷分节标题栏。
 */
@Composable
fun JinghuSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    val palette = JinghuPalette.current()
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(18.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        Brush.verticalGradient(listOf(palette.cyanBright, palette.amberBright))
                    )
            )
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = palette.ink
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.inkMuted
                    )
                }
            }
        }
        trailing?.invoke()
    }
}

/**
 * 双界面视觉风格选择器卡片（纯简体中文：镜湖青瓷（默认） ↔ 经典拾光）。
 */
@Composable
fun JinghuUiStyleChooserCard(
    currentStyle: AppUiStyle,
    onStyleSelected: (AppUiStyle) -> Unit,
    onOpenShowcase: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
) {
    val palette = JinghuPalette.current()
    val isJinghu = currentStyle == AppUiStyle.ELEGANT

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = containerColor,
        border = BorderStroke(0.9.dp, borderColor)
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
                        text = "界面视觉风格",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "默认启用全新「镜湖青瓷」动效界面，也可随时切回经典样式",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (onOpenShowcase != null) {
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        onClick = onOpenShowcase,
                        shape = RoundedCornerShape(50),
                        color = palette.cyanSoft,
                        border = BorderStroke(0.8.dp, palette.cyan.copy(alpha = 0.38f))
                    ) {
                        Text(
                            text = "动效预览",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.cyan,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                JinghuStylePreviewTile(
                    title = "镜湖青瓷",
                    tag = "默认推荐",
                    description = "非对称看板 · 悬浮 Dock · 触控流光",
                    selected = isJinghu,
                    isJinghuPreview = true,
                    onClick = { onStyleSelected(AppUiStyle.ELEGANT) },
                    modifier = Modifier.weight(1f)
                )
                JinghuStylePreviewTile(
                    title = "经典拾光",
                    tag = "怀旧兼容",
                    description = "圆润卡片 · 自由主色取色",
                    selected = !isJinghu,
                    isJinghuPreview = false,
                    onClick = { onStyleSelected(AppUiStyle.CLASSIC) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun JinghuStylePreviewTile(
    title: String,
    tag: String,
    description: String,
    selected: Boolean,
    isJinghuPreview: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = JinghuPalette.current()
    val accent = if (isJinghuPreview) palette.cyan else Color(0xFF2E6B8A)
    val tileShape = RoundedCornerShape(16.dp)

    ClickSparkBox(modifier = modifier, sparkRadius = 20.dp, sparkSize = 7.dp) {
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = tileShape,
            color = if (selected) {
                if (isJinghuPreview) palette.cyanSoft.copy(alpha = if (palette.isDark) 0.65f else 0.72f)
                else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f)
            } else {
                MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.65f)
            },
            border = BorderStroke(
                width = if (selected) 1.5.dp else 0.8.dp,
                color = if (selected) accent else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
            )
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 迷你界面结构预览窗
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(66.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(
                            if (isJinghuPreview) {
                                Brush.linearGradient(listOf(palette.canvasTop, palette.canvasBottom))
                            } else {
                                Brush.linearGradient(
                                    if (palette.isDark) listOf(Color(0xFF17262A), Color(0xFF1D2430))
                                    else listOf(Color(0xFFE7F8F4), Color(0xFFF3F7FB))
                                )
                            }
                        )
                        .border(
                            0.7.dp,
                            if (isJinghuPreview) palette.hairline else accent.copy(alpha = 0.25f),
                            RoundedCornerShape(11.dp)
                        )
                        .padding(7.dp)
                ) {
                    if (isJinghuPreview) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(1.3f)
                                        .height(34.dp)
                                        .clip(RoundedCornerShape(7.dp))
                                        .background(
                                            Brush.horizontalGradient(listOf(palette.cyan, palette.cyanDeep))
                                        )
                                )
                                Column(
                                    modifier = Modifier.weight(0.9f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(15.dp)
                                            .clip(RoundedCornerShape(5.dp))
                                            .background(palette.amberSoft)
                                            .border(0.6.dp, palette.amber.copy(alpha = 0.5f), RoundedCornerShape(5.dp))
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(15.dp)
                                            .clip(RoundedCornerShape(5.dp))
                                            .background(palette.surface)
                                            .border(0.6.dp, palette.hairline, RoundedCornerShape(5.dp))
                                    )
                                }
                            }
                            // 迷你悬浮 Dock
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(56.dp)
                                        .height(10.dp)
                                        .clip(CircleShape)
                                        .background(palette.dockBg)
                                        .border(0.6.dp, palette.cyan.copy(alpha = 0.5f), CircleShape)
                                )
                            }
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(22.dp)
                                        .clip(RoundedCornerShape(7.dp))
                                        .background(Color(0xFF0E7C86).copy(alpha = 0.78f))
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(22.dp)
                                        .clip(RoundedCornerShape(7.dp))
                                        .background(Color(0xFF4A90E2).copy(alpha = 0.75f))
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.75f)
                                    .height(16.dp)
                                    .clip(RoundedCornerShape(7.dp))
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
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) accent else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (selected) accent else MaterialTheme.colorScheme.surfaceContainerHighest
                    ) {
                        Text(
                            text = if (selected) "使用中" else tag,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }

                Text(
                    text = description,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * 纯简体中文「镜湖青瓷」交互动效实时体验弹窗（可实际触摸 3D 聚光卡片、流光边框按钮与点击星芒）。
 */
@Composable
fun JinghuStyleShowcaseDialog(
    currentStyle: AppUiStyle,
    onSelectStyle: (AppUiStyle) -> Unit,
    onDismiss: () -> Unit
) {
    val palette = JinghuPalette.current()
    var demoCounter by remember { mutableStateOf(128.50) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp)
                .widthIn(max = 520.dp),
            shape = RoundedCornerShape(24.dp),
            color = palette.canvasTop,
            border = BorderStroke(1.dp, palette.hairlineStrong.copy(alpha = 0.85f)),
            shadowElevation = 14.dp
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                JinghuDotAuroraBackdrop(
                    modifier = Modifier.matchParentSize(),
                    auroraIntensity = 0.95f
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        JinghuEmblemMark(size = 44.dp, animated = true)
                        Column(modifier = Modifier.weight(1f)) {
                            ShinyText(
                                text = "镜湖青瓷 · 交互式视觉体系",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                baseColor = palette.ink,
                                shineColor = palette.cyanBright
                            )
                            Text(
                                text = "轻触或划动下方卡片体验 3D 聚光倾角、点击星芒与流光边框",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.inkSecondary
                            )
                        }
                    }

                    // 可触摸 3D 聚光倾角 + 滚数体验卡
                    SpotlightTiltCard(
                        onClick = { demoCounter = if (demoCounter < 150.0) 186.40 else 128.50 },
                        cornerRadius = 18.dp,
                        spotlightColor = palette.amberBright
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "触控聚光卡片（点击试玩数字滚动）",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.inkSecondary
                                )
                                AnimatedCountUpText(
                                    targetValue = demoCounter,
                                    prefix = "¥ ",
                                    decimals = 2,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = palette.cyan
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = palette.amberSoft,
                                border = BorderStroke(0.8.dp, palette.amber.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = "点我试试",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.amber,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    MovingBorderButton(
                        text = if (currentStyle == AppUiStyle.ELEGANT) "继续使用镜湖青瓷" else "立即启用镜湖青瓷",
                        subtitle = "非对称 Bento 布局 · 悬浮 Dock · 丝滑微交互",
                        onClick = {
                            onSelectStyle(AppUiStyle.ELEGANT)
                            onDismiss()
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = {
                                onSelectStyle(AppUiStyle.CLASSIC)
                                onDismiss()
                            }
                        ) {
                            Text("切换为经典拾光", color = palette.inkSecondary)
                        }
                        Button(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp)
                        ) {
                            Text("完成")
                        }
                    }
                }
            }
        }
    }
}
