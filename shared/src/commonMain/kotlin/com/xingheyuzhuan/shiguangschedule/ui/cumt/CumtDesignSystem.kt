package com.xingheyuzhuan.shiguangschedule.ui.cumt

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuPalette
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalAppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalIsDarkTheme
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.vectorResource
import shiguangschedule.shared.generated.resources.Res
import shiguangschedule.shared.generated.resources.arrow_back_24px

enum class CumtAccent(
    val lightBg: Color,
    val lightFg: Color,
    val darkBg: Color,
    val darkFg: Color
) {
    INDIGO(Color(0xFFE3F1F8), Color(0xFF145B8A), Color(0xFF122C3F), Color(0xFF7EC5F2)),
    CORAL(Color(0xFFFFEAE6), Color(0xFFC43B2B), Color(0xFF431A15), Color(0xFFFF9687)),
    AMBER(Color(0xFFFFF2DB), Color(0xFFB8740A), Color(0xFF3E2C0F), Color(0xFFF5C15C)),
    EMERALD(Color(0xFFE1F6EE), Color(0xFF137A58), Color(0xFF113528), Color(0xFF66DBA9)),
    OCEAN(Color(0xFFE0F4F6), Color(0xFF0A6C74), Color(0xFF0E3439), Color(0xFF56D4CB)),
    TEAL(Color(0xFFE0F7F5), Color(0xFF0B7872), Color(0xFF103736), Color(0xFF68E0D8)),
    SKY(Color(0xFFE5F1FF), Color(0xFF1B64B8), Color(0xFF142D4A), Color(0xFF82BEFF)),
    VIOLET(Color(0xFFEAF3F5), Color(0xFF2B6777), Color(0xFF183138), Color(0xFF82CDD9)),
    ORANGE(Color(0xFFFFEFE2), Color(0xFFC45B12), Color(0xFF422713), Color(0xFFFFB27D)),
    SLATE(Color(0xFFECF1F3), Color(0xFF465A64), Color(0xFF212D32), Color(0xFFACC0C9));

    @Composable
    fun containerColor(): Color = if (LocalIsDarkTheme.current) darkBg else lightBg

    @Composable
    fun contentColor(): Color = if (LocalIsDarkTheme.current) darkFg else lightFg
}

@Composable
fun CumtSurfaceCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    cornerRadius: Dp = 20.dp,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.36f),
    content: @Composable ColumnScope.() -> Unit
) {
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = JinghuPalette.current()
    val resolvedCorner = if (isJinghu) cornerRadius.coerceIn(14.dp, 22.dp) else cornerRadius
    val resolvedBorderColor = if (isJinghu) {
        if (borderColor == MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)) {
            palette.hairline
        } else {
            borderColor
        }
    } else {
        borderColor
    }
    val shape = RoundedCornerShape(resolvedCorner)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (onClick != null && isPressed) 0.982f else 1f,
        animationSpec = spring(dampingRatio = 0.74f, stiffness = Spring.StiffnessMediumLow),
        label = "cardScale"
    )
    val clickModifier = if (onClick != null) {
        Modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
    } else {
        Modifier
    }
    val ceramicTopSheen = if (isJinghu) {
        Modifier.drawWithContent {
            drawContent()
            drawLine(
                brush = Brush.horizontalGradient(
                    listOf(
                        Color.Transparent,
                        Color.White.copy(alpha = if (palette.isDark) 0.11f else 0.72f),
                        Color.Transparent
                    )
                ),
                start = Offset(size.width * 0.1f, 0.8.dp.toPx()),
                end = Offset(size.width * 0.9f, 0.8.dp.toPx()),
                strokeWidth = 0.9.dp.toPx()
            )
        }
    } else Modifier

    Surface(
        modifier = modifier.then(clickModifier).then(ceramicTopSheen),
        shape = shape,
        color = containerColor,
        tonalElevation = if (isJinghu) 0.dp else 1.dp,
        border = BorderStroke(if (isJinghu) 0.9.dp else 0.8.dp, resolvedBorderColor)
    ) {
        Column(content = content)
    }
}

@Composable
fun CumtHeroGradientCard(
    modifier: Modifier = Modifier,
    gradientColors: List<Color>,
    cornerRadius: Dp = 24.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (onClick != null && isPressed) 0.985f else 1f,
        animationSpec = spring(dampingRatio = 0.74f, stiffness = Spring.StiffnessMediumLow),
        label = "heroScale"
    )

    val baseModifier = modifier
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .clip(shape)
        .background(Brush.linearGradient(gradientColors))
        .let {
            if (onClick != null) {
                it.clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            } else it
        }

    Box(modifier = baseModifier) {
        Canvas(modifier = Modifier.matchParentSize()) {
            // 柔和几何光环 + 细微点阵纹理（镜湖光泽）
            val circleColor = Color.White.copy(alpha = 0.08f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.16f), Color.Transparent),
                    center = Offset(size.width * 0.88f, size.height * 0.14f),
                    radius = size.minDimension * 0.72f
                ),
                radius = size.minDimension * 0.72f,
                center = Offset(size.width * 0.88f, size.height * 0.14f)
            )
            drawCircle(
                color = circleColor,
                radius = size.minDimension * 0.44f,
                center = Offset(size.width * 0.10f, size.height * 0.96f),
                style = Stroke(width = 1.4.dp.toPx())
            )
            // 右侧局部微点阵纹理
            val step = 16.dp.toPx()
            val startX = size.width * 0.56f
            var y = step
            while (y < size.height - step * 0.5f) {
                var x = startX
                while (x < size.width - step * 0.5f) {
                    val alpha = ((x - startX) / (size.width - startX)).coerceIn(0f, 1f) * 0.14f
                    drawCircle(
                        color = Color.White.copy(alpha = alpha),
                        radius = 1.1.dp.toPx(),
                        center = Offset(x, y)
                    )
                    x += step
                }
                y += step
            }
        }
        content()
    }
}

@Composable
fun CumtIconBadge(
    icon: DrawableResource,
    accent: CumtAccent,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    iconSize: Dp = 22.dp,
    cornerRadius: Dp = 14.dp
) {
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    Surface(
        modifier = modifier.size(size),
        shape = RoundedCornerShape(cornerRadius),
        color = accent.containerColor(),
        border = if (isJinghu) {
            BorderStroke(0.75.dp, accent.contentColor().copy(alpha = 0.18f))
        } else null
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Icon(
                imageVector = vectorResource(icon),
                contentDescription = null,
                tint = accent.contentColor(),
                modifier = Modifier.size(iconSize)
            )
        }
    }
}

@Composable
fun CumtStatusPill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    icon: DrawableResource? = null,
    dotColor: Color? = null
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = containerColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (dotColor != null) {
                Box(
                    modifier = Modifier
                        .size(6.5.dp)
                        .clip(CircleShape)
                        .background(dotColor)
                )
            }
            if (icon != null) {
                Icon(
                    imageVector = vectorResource(icon),
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(13.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * 集成 Aceternity `Animated Tabs` 弹簧滑块分段栏：
 * 切换标签时，高亮指示胶囊在底轨内以弹簧物理轨迹平滑滑动。
 */
@Composable
fun CumtSegmentedBar(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (options.isEmpty()) return
    val safeIndex = selectedIndex.coerceIn(0, options.lastIndex)
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = JinghuPalette.current()
    val outerCorner = if (isJinghu) 15.dp else 16.dp
    val pillCorner = if (isJinghu) 11.dp else 12.dp
    val innerPad = 4.dp

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(outerCorner),
        color = if (isJinghu) {
            palette.surfaceMuted
        } else {
            MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.65f)
        },
        border = BorderStroke(
            width = 0.9.dp,
            color = if (isJinghu) palette.hairline else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
        )
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPad)
        ) {
            val segmentWidth = maxWidth / options.size
            val indicatorOffset by animateDpAsState(
                targetValue = segmentWidth * safeIndex,
                animationSpec = spring(dampingRatio = 0.78f, stiffness = 420f),
                label = "animatedTabSlide"
            )

            // 物理滑块指示胶囊
            Surface(
                modifier = Modifier
                    .offset(x = indicatorOffset)
                    .width(segmentWidth)
                    .height(36.dp),
                shape = RoundedCornerShape(pillCorner),
                color = if (isJinghu) {
                    palette.surface
                } else {
                    MaterialTheme.colorScheme.surface
                },
                border = if (isJinghu) {
                    BorderStroke(0.85.dp, palette.cyan.copy(alpha = 0.36f))
                } else null,
                shadowElevation = if (isJinghu && !palette.isDark) 2.dp else 1.dp
            ) {}

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                options.forEachIndexed { index, label ->
                    val selected = index == safeIndex
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(pillCorner))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { onSelect(index) }
                            .padding(horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) {
                                if (isJinghu) palette.cyan else MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CumtSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = JinghuPalette.current()
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(18.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        if (isJinghu) {
                            Brush.verticalGradient(listOf(palette.cyanBright, palette.amberBright))
                        } else {
                            Brush.verticalGradient(
                                listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primary)
                            )
                        }
                    )
            )
            Spacer(Modifier.width(9.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        trailing?.invoke()
    }
}

@Composable
fun CumtEmptyState(
    icon: DrawableResource,
    accent: CumtAccent,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    primaryActionText: String? = null,
    onPrimaryAction: (() -> Unit)? = null,
    secondaryActionText: String? = null,
    onSecondaryAction: (() -> Unit)? = null
) {
    Box(
        modifier = modifier.fillMaxSize().padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CumtIconBadge(
                icon = icon,
                accent = accent,
                size = 64.dp,
                iconSize = 32.dp,
                cornerRadius = 20.dp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            if (!primaryActionText.isNullOrBlank() && onPrimaryAction != null) {
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onPrimaryAction,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(primaryActionText)
                    }
                    if (!secondaryActionText.isNullOrBlank() && onSecondaryAction != null) {
                        OutlinedButton(
                            onClick = onSecondaryAction,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(secondaryActionText)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CumtTopBar(
    title: String,
    onBack: () -> Unit,
    subtitle: String? = null,
    navIcon: ImageVector? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = navIcon ?: vectorResource(Res.drawable.arrow_back_24px),
                    contentDescription = "返回"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.94f)
        ),
        actions = actions
    )
}
