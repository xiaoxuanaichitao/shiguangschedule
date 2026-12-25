package com.xingheyuzhuan.shiguangschedule.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xingheyuzhuan.shiguangschedule.Destination
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.theme.ClickSparkBox
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuEmblemMark
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuPalette
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalAppUiStyle
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import shiguangschedule.shared.generated.resources.Res
import shiguangschedule.shared.generated.resources.account_circle_24px
import shiguangschedule.shared.generated.resources.account_circle_filled_24px
import shiguangschedule.shared.generated.resources.explore_24px
import shiguangschedule.shared.generated.resources.explore_outlined_24px
import shiguangschedule.shared.generated.resources.nav_course_schedule
import shiguangschedule.shared.generated.resources.nav_settings
import shiguangschedule.shared.generated.resources.nav_today_schedule
import shiguangschedule.shared.generated.resources.view_agenda_24px
import shiguangschedule.shared.generated.resources.view_agenda_filled_24px
import shiguangschedule.shared.generated.resources.view_week_24px
import shiguangschedule.shared.generated.resources.view_week_filled_24px

@Immutable
private data class NavItemData(
    val label: String,
    val destination: Destination,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

/**
 * 自适应导航栏组件（镜湖青瓷模式采用 Aceternity Floating Dock + React Bits ClickSpark 悬浮 Dock；经典模式保留原胶囊导航）
 */
@Composable
fun AdaptiveNavigationScaffold(
    currentDestination: Destination,
    onTabSelected: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    showNavigation: Boolean = true,
    navHideFractionProvider: () -> Float = { 0f },
    isTransparent: Boolean = false,
    isFrostedGlass: Boolean = false,
    navigationModifier: Modifier = Modifier,
    content: @Composable (PaddingValues) -> Unit
) {
    val todayLabel = stringResource(Res.string.nav_today_schedule)
    val courseLabel = stringResource(Res.string.nav_course_schedule)
    val campusLabel = "校园"
    val settingsLabel = stringResource(Res.string.nav_settings)

    val todaySelectedIcon = vectorResource(Res.drawable.view_agenda_filled_24px)
    val todayUnselectedIcon = vectorResource(Res.drawable.view_agenda_24px)
    val courseSelectedIcon = vectorResource(Res.drawable.view_week_filled_24px)
    val courseUnselectedIcon = vectorResource(Res.drawable.view_week_24px)
    val campusSelectedIcon = vectorResource(Res.drawable.explore_24px)
    val campusUnselectedIcon = vectorResource(Res.drawable.explore_outlined_24px)
    val settingsSelectedIcon = vectorResource(Res.drawable.account_circle_filled_24px)
    val settingsUnselectedIcon = vectorResource(Res.drawable.account_circle_24px)

    val navItems = remember(
        todayLabel, courseLabel, campusLabel, settingsLabel,
        todaySelectedIcon, todayUnselectedIcon,
        courseSelectedIcon, courseUnselectedIcon,
        campusSelectedIcon, campusUnselectedIcon,
        settingsSelectedIcon, settingsUnselectedIcon
    ) {
        listOf(
            NavItemData(
                label = todayLabel,
                destination = Destination.TodaySchedule,
                selectedIcon = todaySelectedIcon,
                unselectedIcon = todayUnselectedIcon
            ),
            NavItemData(
                label = courseLabel,
                destination = Destination.CourseSchedule,
                selectedIcon = courseSelectedIcon,
                unselectedIcon = courseUnselectedIcon
            ),
            NavItemData(
                label = campusLabel,
                destination = Destination.CampusDiscover,
                selectedIcon = campusSelectedIcon,
                unselectedIcon = campusUnselectedIcon
            ),
            NavItemData(
                label = settingsLabel,
                destination = Destination.Settings,
                selectedIcon = settingsSelectedIcon,
                unselectedIcon = settingsUnselectedIcon
            )
        )
    }

    val layoutType = NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(currentWindowAdaptiveInfo())
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = JinghuPalette.current()

    Box(modifier = modifier.fillMaxSize()) {
        when (layoutType) {
            NavigationSuiteType.NavigationRail -> {
                Row(modifier = Modifier.fillMaxSize()) {
                    AnimatedVisibility(
                        visible = showNavigation,
                        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(tween(260)),
                        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut(tween(260))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .statusBarsPadding()
                                .navigationBarsPadding()
                                .padding(start = 12.dp, end = 4.dp, top = 12.dp, bottom = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ClickSparkBox(enabled = isJinghu, sparkRadius = 22.dp, sparkSize = 7.dp) {
                                Surface(
                                    shape = RoundedCornerShape(if (isJinghu) 24.dp else 26.dp),
                                    color = when {
                                        isTransparent -> Color.Transparent
                                        isFrostedGlass -> Color(0xFF0E171B).copy(alpha = 0.56f)
                                        isJinghu -> palette.dockBg
                                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                                    },
                                    shadowElevation = when {
                                        isTransparent || isFrostedGlass -> 0.dp
                                        isJinghu && !palette.isDark -> 8.dp
                                        isJinghu -> 2.dp
                                        else -> 4.dp
                                    },
                                    border = when {
                                        isTransparent -> null
                                        isFrostedGlass -> BorderStroke(0.9.dp, Color.White.copy(alpha = 0.28f))
                                        isJinghu -> BorderStroke(1.dp, palette.dockBorder)
                                        else -> BorderStroke(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.36f)
                                        )
                                    }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        if (isJinghu) {
                                            JinghuEmblemMark(size = 34.dp, animated = false)
                                            Box(
                                                modifier = Modifier
                                                    .width(26.dp)
                                                    .height(1.dp)
                                                    .background(
                                                        if (isFrostedGlass) Color.White.copy(alpha = 0.25f)
                                                        else palette.hairline
                                                    )
                                            )
                                        }
                                        navItems.forEach { item ->
                                            key(item.destination) {
                                                val isSelected = currentDestination::class == item.destination::class
                                                val interactionSource = remember { MutableInteractionSource() }
                                                val isPressed by interactionSource.collectIsPressedAsState()
                                                val iconScale by animateFloatAsState(
                                                    targetValue = when {
                                                        isPressed -> 0.90f
                                                        isSelected && isJinghu -> 1.12f
                                                        else -> 1f
                                                    },
                                                    animationSpec = spring(dampingRatio = 0.62f, stiffness = 360f),
                                                    label = "railScale"
                                                )
                                                val itemBg by animateColorAsState(
                                                    targetValue = when {
                                                        !isSelected -> Color.Transparent
                                                        isFrostedGlass -> Color.White.copy(alpha = 0.22f)
                                                        isJinghu -> palette.cyanSoft
                                                        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
                                                    },
                                                    animationSpec = tween(220),
                                                    label = "railBg"
                                                )
                                                val itemTint = when {
                                                    isFrostedGlass && isSelected -> Color.White
                                                    isFrostedGlass -> Color.White.copy(alpha = 0.78f)
                                                    isJinghu && isSelected -> palette.cyan
                                                    isJinghu -> palette.inkSecondary
                                                    isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                                }
                                                Column(
                                                    modifier = Modifier
                                                        .width(62.dp)
                                                        .clip(RoundedCornerShape(16.dp))
                                                        .background(itemBg)
                                                        .clickable(
                                                            interactionSource = interactionSource,
                                                            indication = null
                                                        ) { if (!isSelected) onTabSelected(item.destination) }
                                                        .padding(vertical = 10.dp, horizontal = 4.dp),
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                                        contentDescription = item.label,
                                                        tint = itemTint,
                                                        modifier = Modifier
                                                            .size(22.dp)
                                                            .graphicsLayer {
                                                                scaleX = iconScale
                                                                scaleY = iconScale
                                                            }
                                                    )
                                                    Text(
                                                        text = item.label,
                                                        color = itemTint,
                                                        fontSize = 11.sp,
                                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                        maxLines = 1
                                                    )
                                                    if (isJinghu && isSelected) {
                                                        Box(
                                                            modifier = Modifier
                                                                .width(14.dp)
                                                                .height(2.5.dp)
                                                                .clip(CircleShape)
                                                                .background(
                                                                    if (isFrostedGlass) Color.White else palette.amberBright
                                                                )
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        content(PaddingValues(0.dp))
                    }
                }
            }

            NavigationSuiteType.NavigationBar -> {
                val density = LocalDensity.current
                val navBarBottomInsetPx = with(density) {
                    WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding().toPx()
                }
                val navBarTotalHeightPx = with(density) { 88.dp.toPx() } + navBarBottomInsetPx

                Box(modifier = Modifier.fillMaxSize()) {
                    content(PaddingValues(0.dp))

                    AnimatedVisibility(
                        visible = showNavigation,
                        enter = slideInHorizontally(initialOffsetX = { -it / 3 }, animationSpec = tween(300)) + fadeIn(tween(300)),
                        exit = slideOutHorizontally(targetOffsetX = { -it / 3 }, animationSpec = tween(300)) + fadeOut(tween(300)),
                        modifier = Modifier.align(Alignment.BottomCenter)
                    ) {
                        Box(
                            modifier = Modifier
                                .wrapContentSize()
                                .then(navigationModifier)
                                .graphicsLayer {
                                    val fraction = navHideFractionProvider()
                                    translationY = navBarTotalHeightPx * fraction
                                    alpha = (1f - fraction).coerceIn(0f, 1f)
                                }
                                .windowInsetsPadding(WindowInsets.navigationBars)
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ClickSparkBox(enabled = isJinghu, sparkRadius = 24.dp, sparkSize = 7.5.dp) {
                                Surface(
                                    shape = if (isJinghu) RoundedCornerShape(26.dp) else CircleShape,
                                    color = when {
                                        isTransparent -> Color.Transparent
                                        isFrostedGlass -> Color(0xFF0E171B).copy(alpha = 0.56f)
                                        isJinghu -> palette.dockBg
                                        else -> NavigationBarDefaults.containerColor
                                    },
                                    shadowElevation = when {
                                        isTransparent || isFrostedGlass -> 0.dp
                                        isJinghu && !palette.isDark -> 10.dp
                                        isJinghu -> 3.dp
                                        else -> 6.dp
                                    },
                                    tonalElevation = if (isFrostedGlass || isJinghu) 0.dp else 3.dp,
                                    border = when {
                                        isTransparent -> null
                                        isFrostedGlass -> BorderStroke(0.95.dp, Color.White.copy(alpha = 0.34f))
                                        isJinghu -> BorderStroke(1.dp, palette.dockBorder)
                                        else -> BorderStroke(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                                        )
                                    },
                                    modifier = if (isJinghu && !isTransparent) {
                                        Modifier.drawWithContent {
                                            drawContent()
                                            drawLine(
                                                brush = Brush.horizontalGradient(
                                                    listOf(
                                                        Color.Transparent,
                                                        Color.White.copy(alpha = if (palette.isDark || isFrostedGlass) 0.22f else 0.85f),
                                                        Color.Transparent
                                                    )
                                                ),
                                                start = Offset(size.width * 0.14f, 0.9.dp.toPx()),
                                                end = Offset(size.width * 0.86f, 0.9.dp.toPx()),
                                                strokeWidth = 1.dp.toPx()
                                            )
                                        }
                                    } else Modifier
                                ) {
                                    if (isJinghu) {
                                        JinghuFloatingDockRow(
                                            navItems = navItems,
                                            currentDestination = currentDestination,
                                            onTabSelected = onTabSelected,
                                            isFrostedGlass = isFrostedGlass,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                        )
                                    } else {
                                        FixedWidthNavBarContainer(
                                            navItems = navItems,
                                            currentDestination = currentDestination,
                                            onTabSelected = onTabSelected,
                                            isFrostedGlass = isFrostedGlass,
                                            minSpacing = 4.dp,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            else -> {
                content(PaddingValues(0.dp))
            }
        }
    }
}

/**
 * 镜湖青瓷悬浮 Dock（借鉴 Aceternity Floating Dock + React Bits Dock 弹簧缩放与平滑胶囊展开）。
 */
@Composable
private fun JinghuFloatingDockRow(
    navItems: List<NavItemData>,
    currentDestination: Destination,
    onTabSelected: (Destination) -> Unit,
    isFrostedGlass: Boolean,
    modifier: Modifier = Modifier
) {
    val palette = JinghuPalette.current()
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        navItems.forEach { item ->
            key(item.destination) {
                val isSelected = currentDestination::class == item.destination::class
                val interactionSource = remember { MutableInteractionSource() }
                val isPressed by interactionSource.collectIsPressedAsState()

                val iconScale by animateFloatAsState(
                    targetValue = when {
                        isPressed -> 0.88f
                        isSelected -> 1.12f
                        else -> 0.98f
                    },
                    animationSpec = spring(dampingRatio = 0.58f, stiffness = 340f),
                    label = "dockIconScale"
                )
                val iconLiftPx by animateFloatAsState(
                    targetValue = if (isSelected) -1.5f else 0f,
                    animationSpec = spring(dampingRatio = 0.65f, stiffness = 360f),
                    label = "dockIconLift"
                )
                val bgColor by animateColorAsState(
                    targetValue = when {
                        !isSelected -> Color.Transparent
                        isFrostedGlass -> Color.White.copy(alpha = 0.22f)
                        else -> palette.cyanSoft
                    },
                    animationSpec = tween(220),
                    label = "dockBg"
                )
                val tintColor by animateColorAsState(
                    targetValue = when {
                        isFrostedGlass && isSelected -> Color.White
                        isFrostedGlass -> Color.White.copy(alpha = 0.78f)
                        isSelected -> palette.cyan
                        else -> palette.inkSecondary
                    },
                    animationSpec = tween(200),
                    label = "dockTint"
                )
                val horizontalPad by animateDpAsState(
                    targetValue = if (isSelected) 15.dp else 12.dp,
                    animationSpec = spring(dampingRatio = 0.74f, stiffness = 380f),
                    label = "dockPad"
                )

                Row(
                    modifier = Modifier
                        .height(42.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(bgColor)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null
                        ) { if (!isSelected) onTabSelected(item.destination) }
                        .padding(horizontal = horizontalPad),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label,
                        tint = tintColor,
                        modifier = Modifier
                            .size(21.dp)
                            .graphicsLayer {
                                scaleX = iconScale
                                scaleY = iconScale
                                translationY = iconLiftPx.dp.toPx()
                            }
                    )
                    if (isSelected) {
                        Text(
                            text = item.label,
                            color = tintColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            softWrap = false
                        )
                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(CircleShape)
                                .background(if (isFrostedGlass) Color.White else palette.amberBright)
                        )
                    }
                }
            }
        }
    }
}

/**
 * 保持总宽度固定的导航栏容器布局（经典拾光模式保留）
 */
@Composable
private fun FixedWidthNavBarContainer(
    navItems: List<NavItemData>,
    currentDestination: Destination,
    onTabSelected: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    isFrostedGlass: Boolean = false,
    minSpacing: Dp = 8.dp
) {
    SubcomposeLayout(modifier = modifier) { constraints ->
        val minSpacingPx = minSpacing.roundToPx()

        val unselectedWidths = navItems.mapIndexed { index, item ->
            subcompose("measure_unselected_$index") {
                TabContent(item = item, isSelected = false, textAlpha = 0f, isFrostedGlass = isFrostedGlass)
            }.first().measure(constraints).width
        }

        val selectedWidths = navItems.mapIndexed { index, item ->
            subcompose("measure_selected_$index") {
                TabContent(item = item, isSelected = true, textAlpha = 1f, isFrostedGlass = isFrostedGlass)
            }.first().measure(constraints).width
        }

        var maxCapsuleWidth = 0
        navItems.indices.forEach { selectedIndex ->
            val comboWidth = navItems.indices.sumOf { i ->
                if (i == selectedIndex) selectedWidths[i] else unselectedWidths[i]
            } + (navItems.size - 1) * minSpacingPx

            if (comboWidth > maxCapsuleWidth) {
                maxCapsuleWidth = comboWidth
            }
        }

        val placeables = navItems.mapIndexed { index, item ->
            val isSelected = currentDestination::class == item.destination::class
            subcompose("real_$index") {
                key(item.destination) {
                    AnimatedTabItem(
                        item = item,
                        isSelected = isSelected,
                        collapsedWidth = with(this@SubcomposeLayout) { unselectedWidths[index].toDp() },
                        expandedWidth = with(this@SubcomposeLayout) { selectedWidths[index].toDp() },
                        isFrostedGlass = isFrostedGlass,
                        onSelect = { onTabSelected(item.destination) }
                    )
                }
            }.first().measure(constraints)
        }

        val maxHeight = placeables.maxOfOrNull { it.height } ?: 0
        val sumTabWidths = placeables.sumOf { it.width }
        val remainingSpace = maxCapsuleWidth - sumTabWidths
        val gapCount = (placeables.size - 1).coerceAtLeast(1)
        val dynamicGap = remainingSpace.toFloat() / gapCount

        layout(maxCapsuleWidth, maxHeight) {
            var xCursor = 0f
            placeables.forEachIndexed { _, placeable ->
                placeable.placeRelative(xCursor.toInt(), 0)
                xCursor += placeable.width + dynamicGap
            }
        }
    }
}

@Composable
private fun AnimatedTabItem(
    item: NavItemData,
    isSelected: Boolean,
    collapsedWidth: Dp,
    expandedWidth: Dp,
    isFrostedGlass: Boolean = false,
    onSelect: () -> Unit
) {
    val animatedWidth by animateDpAsState(
        targetValue = if (isSelected) expandedWidth else collapsedWidth,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "TabWidthAnimation"
    )

    val totalDelta = (expandedWidth - collapsedWidth).value
    val currentDelta = (animatedWidth - collapsedWidth).value
    val progress = if (totalDelta > 0f) {
        (currentDelta / totalDelta).coerceIn(0f, 1f)
    } else {
        if (isSelected) 1f else 0f
    }

    val pillBgColor = when {
        !isSelected -> Color.Transparent
        isFrostedGlass -> Color.White.copy(alpha = 0.22f)
        else -> MaterialTheme.colorScheme.secondaryContainer
    }

    Box(
        modifier = Modifier
            .width(animatedWidth)
            .height(40.dp)
            .clip(CircleShape)
            .background(pillBgColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { if (!isSelected) onSelect() },
        contentAlignment = Alignment.CenterStart
    ) {
        TabContent(
            item = item,
            isSelected = isSelected,
            textAlpha = progress,
            isFrostedGlass = isFrostedGlass
        )
    }
}

@Composable
private fun TabContent(
    item: NavItemData,
    isSelected: Boolean,
    textAlpha: Float,
    isFrostedGlass: Boolean = false
) {
    val contentColor = when {
        isFrostedGlass && isSelected -> Color.White
        isFrostedGlass -> Color.White.copy(alpha = 0.78f)
        isSelected -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = Modifier.padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
            contentDescription = item.label,
            tint = Color.Unspecified,
            modifier = Modifier
                .size(24.dp)
                .graphicsLayer {
                    colorFilter = ColorFilter.tint(contentColor)
                }
        )

        if (textAlpha > 0f) {
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = item.label,
                color = contentColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.graphicsLayer {
                    alpha = textAlpha
                }
            )
        }
    }
}
