package com.xingheyuzhuan.shiguangschedule.ui.schedule.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.xingheyuzhuan.shiguangschedule.cumt.CumtParsers
import com.xingheyuzhuan.shiguangschedule.data.db.main.CourseWithWeeks
import com.xingheyuzhuan.shiguangschedule.data.db.main.TimeSlot
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import com.xingheyuzhuan.shiguangschedule.data.model.schedule_style.BorderTypeProto
import com.xingheyuzhuan.shiguangschedule.data.model.schedule_style.ScheduleModeProto
import com.xingheyuzhuan.shiguangschedule.ui.theme.CrystalAtelierPalette
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalAppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalIsDarkTheme

@Composable
fun CourseBlock(
    courseWrapper: CourseWithWeeks,
    isVisualDemoted: Boolean,
    style: ScheduleGridStyleComposed,
    timeSlots: List<TimeSlot>,
    modifier: Modifier = Modifier,
    isFloating: Boolean = false // 标记当前块是否处于长按选中/悬浮状态
) {
    val course = courseWrapper.course
    val isDarkTheme = LocalIsDarkTheme.current
    val isElegant = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val isExam = course.id.startsWith(CumtParsers.EXAM_COURSE_ID_PREFIX)
    val useAtelierBlock = isElegant && !style.hasWallpaper
    val atelierTone = if (useAtelierBlock) {
        CrystalAtelierPalette.courseTone(course.colorInt, isDarkTheme, isExam)
    } else null

    // 颜色适配
    val colorIndex = course.colorInt.takeIf { it in style.courseColorMaps.indices }
    val courseColorAdapted: Color? = if (isExam) {
        if (isDarkTheme) Color(0xFF912E28) else Color(0xFFE8645B)
    } else {
        colorIndex?.let { index ->
            val baseColorMap = style.courseColorMaps[index]
            if (isDarkTheme) baseColorMap.dark else baseColorMap.light
        }
    }
    val fallbackColorAdapted: Color = if (isDarkTheme) style.courseColorMaps.first().dark else style.courseColorMaps.first().light

    val currentAlpha = if (isFloating) 0.95f else style.effectiveCourseAlpha
    val baseColor = atelierTone?.container ?: (courseColorAdapted ?: fallbackColorAdapted)
    val textColor = when {
        useAtelierBlock && style.courseTextColor == null -> atelierTone!!.titleInk
        style.courseTextColor != null -> style.courseTextColor
        style.hasWallpaper -> Color.White
        baseColor.luminance() > 0.72f -> Color(0xFF1C242B)
        else -> Color.White
    }
    val subTextColor = if (useAtelierBlock && style.courseTextColor == null) {
        atelierTone!!.subInk
    } else {
        textColor.copy(alpha = 0.92f)
    }
    val cardTextShadow = if (style.hasWallpaper && style.courseTextColor == null) WallpaperCardTextShadow else null

    // 字体大小
    val sTitle = (11.5f * style.fontScale).sp
    val sSub = (8.8f * style.fontScale).sp
    val sTime = (9f * style.fontScale).sp

    // 核心分支逻辑：判断 24小时模式 与 节次模式 的时间文本渲染
    val customStartTime = course.customStartTime
    val customEndTime = course.customEndTime
    val customTimeString = if (customStartTime != null && customEndTime != null) "$customStartTime-$customEndTime" else null
    val isCustomTimeCourse = customTimeString != null

    val timeTextToShow = if (style.scheduleMode == ScheduleModeProto.TIME_24H_MODE) {
        // 24小时绝对时间轴模式：全部课程都显示起止时间
        if (isCustomTimeCourse) {
            customTimeString
        } else {
            val startSlot = timeSlots.find { it.number == course.startSection }
            val endSlot = timeSlots.find { it.number == course.endSection }
            if (startSlot != null && endSlot != null) "${startSlot.startTime}-${endSlot.endTime}" else null
        }
    } else {
        // 传统节次模式：只有自定义课程显示起止时间；普通节次课程只有在开启展示开始时间时才显示开始时间
        if (isCustomTimeCourse) {
            customTimeString
        } else if (style.showStartTime) {
            timeSlots.find { it.number == course.startSection }?.startTime
        } else {
            null
        }
    }

    // 边框样式配置
    val borderColor = if (isFloating) Color(0xFF2196F3) else MaterialTheme.colorScheme.outline
    val borderWidth = if (isFloating) 2.dp else 1.dp
    val borderAlpha = if (isFloating) 1.0f else currentAlpha
    val effectiveCorner = if (useAtelierBlock) minOf(style.courseBlockCornerRadius, 8.dp) else style.courseBlockCornerRadius
    val shape = RoundedCornerShape(effectiveCorner)
    val hasExplicitBorder = style.borderType != BorderTypeProto.BORDER_TYPE_NONE || isFloating || useAtelierBlock

    val borderModifier = when {
        useAtelierBlock && !isFloating && style.borderType == BorderTypeProto.BORDER_TYPE_NONE -> {
            Modifier.border(0.8.dp, atelierTone!!.border, shape)
        }
        style.borderType == BorderTypeProto.BORDER_TYPE_SOLID -> {
            Modifier.border(borderWidth, borderColor.copy(alpha = borderAlpha), shape)
        }
        style.borderType == BorderTypeProto.BORDER_TYPE_DASHED -> {
            Modifier.drawBehind {
                val strokeWidth = borderWidth.toPx()
                val dashPathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 10f), 0f)
                drawOutline(
                    outline = shape.createOutline(size, layoutDirection, this),
                    color = borderColor.copy(alpha = borderAlpha),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = strokeWidth, pathEffect = dashPathEffect)
                )
            }
        }
        else -> {
            if (isFloating) Modifier.border(borderWidth, borderColor, shape) else Modifier
        }
    }

    val horizontalAlignment = if (style.textAlignCenterHorizontal) Alignment.CenterHorizontally else Alignment.Start
    val verticalArrangement = if (style.textAlignCenterVertical) Arrangement.Center else Arrangement.Top
    val textAlign = if (style.textAlignCenterHorizontal) TextAlign.Center else TextAlign.Start

    // 选中捏起时，增加三维物理阴影
    val floatingShadowModifier = if (isFloating) {
        Modifier.shadow(elevation = 8.dp, shape = shape, clip = false)
    } else {
        Modifier
    }

    val showTeacher = !style.hideTeacher && course.teacher.isNotBlank()
    val showLocation = !style.hideLocation && course.position.isNotBlank()
    val horizontalPad = (style.courseBlockInnerPadding - 1.5.dp).coerceAtLeast(2.5.dp)

    BoxWithConstraints(
        modifier = modifier
            .then(floatingShadowModifier)
            .fillMaxSize()
            .then(borderModifier)
            .scheduleGlassCardSurface(
                baseColor = baseColor,
                alpha = if (useAtelierBlock) 1f else currentAlpha,
                cornerRadius = effectiveCorner,
                hasWallpaper = style.hasWallpaper,
                glassEnabled = style.glassEnabled && (style.hasWallpaper || currentAlpha < 0.96f),
                cardFrost = style.cardFrost,
                customBorderApplied = hasExplicitBorder
            )
            .let { mod ->
                if (useAtelierBlock) {
                    val accentBarColor = atelierTone!!.accent
                    mod.drawBehind {
                        val barW = 2.6.dp.toPx()
                        drawRect(
                            color = accentBarColor,
                            topLeft = Offset(0f, 0f),
                            size = androidx.compose.ui.geometry.Size(barW, size.height)
                        )
                    }
                } else {
                    mod
                }
            }
    ) {
        val isWideCell = maxWidth >= 96.dp
        val isTallWideCell = isWideCell && maxHeight >= 90.dp
        val isExtraTallWideCell = isWideCell && maxHeight >= 112.dp

        if (isWideCell) {
            // 平板/桌面宽格专属排版：左侧精致色条 + 左对齐编辑式信息层级，确保教室号完整可见绝不截断
            val wideTitleSize = (12.8f * style.fontScale).sp
            val wideSubSize = (10.5f * style.fontScale).sp
            val wideTimeSize = (9.8f * style.fontScale).sp
            val wideTimeStr = timeTextToShow ?: run {
                val startSlot = timeSlots.find { it.number == course.startSection }
                val endSlot = timeSlots.find { it.number == course.endSection }
                if (startSlot != null && endSlot != null) "${startSlot.startTime}-${endSlot.endTime}" else null
            }
            val widePos = androidx.compose.runtime.remember(course.position, style.removeLocationAt) {
                formatCourseLocationCompact(course.position, style.removeLocationAt)
            }
            val accentStripeColor = when {
                useAtelierBlock -> atelierTone!!.accent
                textColor == Color.White -> Color.White.copy(alpha = 0.55f)
                else -> Color.Black.copy(alpha = 0.22f)
            }

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = if (useAtelierBlock) 9.dp else 7.dp,
                        end = 7.dp,
                        top = 6.dp,
                        bottom = 6.dp
                    ),
                verticalAlignment = Alignment.Top
            ) {
                if (!useAtelierBlock) {
                    Box(
                        modifier = Modifier
                            .width(3.dp)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(2.dp))
                            .background(accentStripeColor)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                }
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Text(
                            text = course.name,
                            fontSize = wideTitleSize,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.05.sp,
                            color = textColor,
                            maxLines = if (isTallWideCell) 2 else 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Start,
                            style = TextStyle(lineHeight = 1.20.em, shadow = cardTextShadow)
                        )
                        if (showLocation && widePos.isNotBlank()) {
                            Text(
                                text = widePos,
                                fontSize = wideSubSize,
                                fontWeight = FontWeight.Medium,
                                color = subTextColor,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Start,
                                style = TextStyle(lineHeight = 1.18.em, shadow = cardTextShadow)
                            )
                        }
                        if (showTeacher && isExtraTallWideCell) {
                            Text(
                                text = course.teacher,
                                fontSize = wideTimeSize,
                                color = subTextColor.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Start,
                                style = TextStyle(lineHeight = 1.12.em, shadow = cardTextShadow)
                            )
                        }
                    }

                    if (isTallWideCell && wideTimeStr != null) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .background(
                                    color = if (useAtelierBlock) atelierTone!!.accent.copy(alpha = 0.12f) else Color.Black.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(if (useAtelierBlock) 4.dp else 6.dp)
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = wideTimeStr,
                                fontSize = wideTimeSize,
                                fontWeight = FontWeight.Medium,
                                color = if (useAtelierBlock) atelierTone!!.accent else textColor.copy(alpha = 0.95f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = TextStyle(lineHeight = 1.1.em, shadow = cardTextShadow)
                            )
                        }
                    }
                }
            }
        } else {
            // 手机紧凑格：保留既有居中/对齐与折行优化
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = if (useAtelierBlock) horizontalPad + 2.5.dp else horizontalPad,
                        end = horizontalPad,
                        top = style.courseBlockInnerPadding,
                        bottom = style.courseBlockInnerPadding
                    ),
                horizontalAlignment = horizontalAlignment,
                verticalArrangement = verticalArrangement
            ) {
                if (timeTextToShow != null) {
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (useAtelierBlock) atelierTone!!.accent.copy(alpha = 0.12f) else Color.Black.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 4.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = timeTextToShow,
                            fontSize = sTime,
                            color = if (useAtelierBlock) atelierTone!!.accent else textColor,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            textAlign = textAlign,
                            style = TextStyle(lineHeight = 1.1.em, shadow = cardTextShadow)
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                }

                Text(
                    text = course.name,
                    fontSize = sTitle,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.1.sp,
                    color = textColor,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = textAlign,
                    modifier = Modifier.weight(1f, fill = false),
                    style = TextStyle(lineHeight = 1.24.em, shadow = cardTextShadow)
                )

                if (showTeacher || showLocation) {
                    Spacer(modifier = Modifier.height(3.dp))
                }

                if (showTeacher) {
                    Text(
                        text = course.teacher,
                        fontSize = sSub,
                        color = subTextColor,
                        textAlign = textAlign,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(lineHeight = 1.15.em, shadow = cardTextShadow)
                    )
                }

                if (showLocation) {
                    val formattedPos = androidx.compose.runtime.remember(course.position, style.removeLocationAt) {
                        formatCourseLocationCompact(course.position, style.removeLocationAt)
                    }
                    Text(
                        text = formattedPos,
                        fontSize = sSub,
                        color = subTextColor,
                        textAlign = textAlign,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(lineHeight = 1.20.em, shadow = cardTextShadow)
                    )
                }
            }
        }

        // 当单课不是当前周时，进行干净的全局遮罩染色与虚化斜线绘制
        if (isVisualDemoted && !isFloating) {
            val demotedOverlay = if (style.hasWallpaper) {
                Color.Black.copy(alpha = 0.34f)
            } else {
                (if (isDarkTheme) Color.Black else Color.White).copy(alpha = 0.618f)
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = demotedOverlay)
                    .drawBehind {
                        val stripeWidth = 5.dp.toPx()
                        val stripeColor = (if (isDarkTheme || style.hasWallpaper) Color.White else Color.Black).copy(alpha = 0.08f)
                        val brush = Brush.linearGradient(
                            0.0f to stripeColor, 0.45f to stripeColor,
                            0.55f to Color.Transparent, 1.0f to Color.Transparent,
                            start = Offset(0f, 0f), end = Offset(stripeWidth, stripeWidth), tileMode = TileMode.Repeated
                        )
                        drawRect(brush = brush)
                    }
            )
        }
    }
}