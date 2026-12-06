package com.xingheyuzhuan.shiguangschedule.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import com.materialkolor.PaletteStyle
import com.materialkolor.rememberDynamicColorScheme
import com.xingheyuzhuan.shiguangschedule.data.model.AppSettingsModel
import com.xingheyuzhuan.shiguangschedule.data.model.AppThemeMode
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle

/**
 * 定义一个用于全局同步深色模式状态的 Local 变量
 */
val LocalIsDarkTheme = staticCompositionLocalOf { false }

/**
 * 全局同步界面视觉风格（经典拾光 CLASSIC / 晶曜雅韵 ELEGANT）
 */
val LocalAppUiStyle = staticCompositionLocalOf { AppUiStyle.CLASSIC }

private val ElegantLightColorScheme = lightColorScheme(
    primary = Color(0xFF9B1B30),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF9E6EA),
    onPrimaryContainer = Color(0xFF5D0C1B),
    secondary = Color(0xFFA6864F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF5EFE3),
    onSecondaryContainer = Color(0xFF4B3A1D),
    tertiary = Color(0xFF5B6D92),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFEAF0FA),
    onTertiaryContainer = Color(0xFF23324D),
    background = Color(0xFFFAF9F8),
    onBackground = Color(0xFF1F1E24),
    surface = Color(0xFFFAF9F8),
    onSurface = Color(0xFF1F1E24),
    surfaceVariant = Color(0xFFF1EFF4),
    onSurfaceVariant = Color(0xFF666470),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFF6F4F7),
    surfaceContainerHigh = Color(0xFFF0EDF3),
    surfaceContainerHighest = Color(0xFFE8E4EC),
    outline = Color(0xFFC9C5D0),
    outlineVariant = Color(0xFFE0DCE6),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF)
)

private val ElegantDarkColorScheme = darkColorScheme(
    primary = Color(0xFFE45C76),
    onPrimary = Color(0xFF28050D),
    primaryContainer = Color(0xFF421521),
    onPrimaryContainer = Color(0xFFFFD8DF),
    secondary = Color(0xFFD6B984),
    onSecondary = Color(0xFF2B210E),
    secondaryContainer = Color(0xFF342B1D),
    onSecondaryContainer = Color(0xFFF5E6C8),
    tertiary = Color(0xFF9FB4DF),
    onTertiary = Color(0xFF15223B),
    tertiaryContainer = Color(0xFF212B42),
    onTertiaryContainer = Color(0xFFDCE6FA),
    background = Color(0xFF0E0E13),
    onBackground = Color(0xFFF2EFF5),
    surface = Color(0xFF0E0E13),
    onSurface = Color(0xFFF2EFF5),
    surfaceVariant = Color(0xFF1D1C24),
    onSurfaceVariant = Color(0xFFA09CAE),
    surfaceContainerLowest = Color(0xFF0A0A0E),
    surfaceContainerLow = Color(0xFF15151C),
    surfaceContainer = Color(0xFF1A1A23),
    surfaceContainerHigh = Color(0xFF22212C),
    surfaceContainerHighest = Color(0xFF2A2936),
    outline = Color(0xFF4B4857),
    outlineVariant = Color(0xFF2E2C38),
    error = Color(0xFFF28B82),
    onError = Color(0xFF4A0C08)
)

/**
 * 外部调用的快捷主题函数
 * 自动根据 AppSettingsModel 处理所有主题逻辑
 */
@Composable
fun ShiguangScheduleTheme(
    settings: AppSettingsModel,
    content: @Composable () -> Unit
) {
    val darkTheme = when (settings.themeMode) {
        AppThemeMode.FOLLOW_SYSTEM -> isSystemInDarkTheme()
        AppThemeMode.LIGHT -> false
        AppThemeMode.DARK -> true
    }

    CompositionLocalProvider(
        LocalIsDarkTheme provides darkTheme,
        LocalAppUiStyle provides settings.uiStyle
    ) {
        ShiguangScheduleTheme(
            darkTheme = darkTheme,
            dynamicColor = settings.useDynamicColor,
            customLightPrimary = Color(settings.customPrimaryColor.light),
            customDarkPrimary = Color(settings.customPrimaryColor.dark),
            themeMode = settings.themeMode,
            uiStyle = settings.uiStyle,
            appUiFontScale = settings.appUiFontScale,
            content = content
        )
    }
}

/**
 * 核心主题实现函数（跨平台通用）
 */
@Composable
fun ShiguangScheduleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    customLightPrimary: Color = DefaultThemeColor,
    customDarkPrimary: Color = DefaultThemeColor,
    themeMode: AppThemeMode = AppThemeMode.FOLLOW_SYSTEM,
    uiStyle: AppUiStyle = AppUiStyle.CLASSIC,
    appUiFontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (uiStyle == AppUiStyle.ELEGANT) {
        if (darkTheme) ElegantDarkColorScheme else ElegantLightColorScheme
    } else {
        rememberColorScheme(
            darkTheme = darkTheme,
            dynamicColor = dynamicColor,
            customLightPrimary = customLightPrimary,
            customDarkPrimary = customDarkPrimary
        )
    }

    // 应用平台特定的窗口与系统栏外观控制
    SetupPlatformThemeEffects(
        colorScheme = colorScheme,
        darkTheme = darkTheme,
        themeMode = themeMode
    )

    // 忽略手机系统字体缩放，统一使用应用内自定义的界面字号倍率（课表网格内部单独锁定为 1.0f）
    val currentDensity = LocalDensity.current
    val normalizedScale = appUiFontScale.coerceIn(0.85f, 1.25f)
    val appFontScaleDensity = remember(currentDensity, normalizedScale) {
        currentDensity.withAppFontScale(normalizedScale)
    }

    CompositionLocalProvider(LocalDensity provides appFontScaleDensity) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

internal fun Density.withDefaultFontScale(): Density =
    if (fontScale == 1f) this else Density(density = density, fontScale = 1f)

internal fun Density.withAppFontScale(scale: Float): Density {
    val clamped = scale.coerceIn(0.85f, 1.25f)
    return if (fontScale == clamped) this else Density(density = density, fontScale = clamped)
}

/**
 * 共享的 MaterialKolor 动态配色方案生成函数
 */
@Composable
fun rememberMaterialKolorScheme(
    darkTheme: Boolean,
    seedColor: Color,
    style: PaletteStyle = PaletteStyle.TonalSpot
): ColorScheme {
    return rememberDynamicColorScheme(
        seedColor = seedColor,
        isDark = darkTheme,
        style = style
    )
}

/**
 * 平台特定的配色生成声明
 */
@Composable
expect fun rememberColorScheme(
    darkTheme: Boolean,
    dynamicColor: Boolean,
    customLightPrimary: Color,
    customDarkPrimary: Color
): ColorScheme

/**
 * 平台特定的窗口与系统栏外观控制声明
 */
@Composable
expect fun SetupPlatformThemeEffects(
    colorScheme: ColorScheme,
    darkTheme: Boolean,
    themeMode: AppThemeMode
)

/**
 * 沉浸式自定义壁纸页面状态栏白色图标联动（浅色模式下进入带暗角的壁纸页自动切为白色状态栏文字，离开时恢复）
 */
@Composable
expect fun SyncImmersiveStatusBarIcons(
    forceLightContent: Boolean,
    darkTheme: Boolean
)

/**
 * 平台特定的能力：当前系统/平台是否支持 Dynamic Color (动态取色)
 */
expect val supportsDynamicColor: Boolean