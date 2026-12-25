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
 * 全局同步界面视觉风格（镜湖青瓷 ELEGANT / 经典拾光 CLASSIC）
 */
val LocalAppUiStyle = staticCompositionLocalOf { AppUiStyle.ELEGANT }

private val JinghuLightColorScheme = lightColorScheme(
    primary = Color(0xFF0A6C74),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD7F2F0),
    onPrimaryContainer = Color(0xFF04393E),
    secondary = Color(0xFFC4831D),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFF0D4),
    onSecondaryContainer = Color(0xFF4A2E00),
    tertiary = Color(0xFF1F6E5C),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD7F4EA),
    onTertiaryContainer = Color(0xFF07382D),
    background = Color(0xFFF6FAFA),
    onBackground = Color(0xFF0F1E22),
    surface = Color(0xFFF6FAFA),
    onSurface = Color(0xFF0F1E22),
    surfaceVariant = Color(0xFFE7F0F0),
    onSurfaceVariant = Color(0xFF4C6268),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFEDF4F4),
    surfaceContainerHigh = Color(0xFFE4EEED),
    surfaceContainerHighest = Color(0xFFDAE6E5),
    outline = Color(0xFF9EB5B8),
    outlineVariant = Color(0xFFD5E3E3),
    error = Color(0xFFC43B2B),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE5E0),
    onErrorContainer = Color(0xFF5F140C)
)

private val JinghuDarkColorScheme = darkColorScheme(
    primary = Color(0xFF39C5BB),
    onPrimary = Color(0xFF032826),
    primaryContainer = Color(0xFF0D3E42),
    onPrimaryContainer = Color(0xFFB5F5EE),
    secondary = Color(0xFFF0B44C),
    onSecondary = Color(0xFF2D1C00),
    secondaryContainer = Color(0xFF3E2D10),
    onSecondaryContainer = Color(0xFFFFE4B5),
    tertiary = Color(0xFF5CD6A8),
    onTertiary = Color(0xFF042D1E),
    tertiaryContainer = Color(0xFF103E2F),
    onTertiaryContainer = Color(0xFFC8F9E5),
    background = Color(0xFF090F12),
    onBackground = Color(0xFFECF4F5),
    surface = Color(0xFF090F12),
    onSurface = Color(0xFFECF4F5),
    surfaceVariant = Color(0xFF172429),
    onSurfaceVariant = Color(0xFF93ACB1),
    surfaceContainerLowest = Color(0xFF060B0D),
    surfaceContainerLow = Color(0xFF101A1E),
    surfaceContainer = Color(0xFF152227),
    surfaceContainerHigh = Color(0xFF1C2C32),
    surfaceContainerHighest = Color(0xFF24373E),
    outline = Color(0xFF425960),
    outlineVariant = Color(0xFF223339),
    error = Color(0xFFFF8A7A),
    onError = Color(0xFF4A0D07),
    errorContainer = Color(0xFF4A1B16),
    onErrorContainer = Color(0xFFFFDAD4)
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
    uiStyle: AppUiStyle = AppUiStyle.ELEGANT,
    appUiFontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (uiStyle == AppUiStyle.ELEGANT) {
        if (darkTheme) JinghuDarkColorScheme else JinghuLightColorScheme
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