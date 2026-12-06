package com.xingheyuzhuan.shiguangschedule.ui.cumt

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import org.jetbrains.compose.resources.painterResource
import shiguangschedule.shared.generated.resources.cumt_campus_banner
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xingheyuzhuan.shiguangschedule.Destination
import com.xingheyuzhuan.shiguangschedule.cumt.CumtAccountProfile
import com.xingheyuzhuan.shiguangschedule.cumt.CumtAiConfig
import com.xingheyuzhuan.shiguangschedule.cumt.CumtCampusCardInfo
import com.xingheyuzhuan.shiguangschedule.cumt.CumtConstants
import com.xingheyuzhuan.shiguangschedule.cumt.CumtDormCampus
import com.xingheyuzhuan.shiguangschedule.cumt.CumtDormCatalog
import com.xingheyuzhuan.shiguangschedule.cumt.CumtDormPowerInfo
import com.xingheyuzhuan.shiguangschedule.cumt.CumtExamItem
import com.xingheyuzhuan.shiguangschedule.cumt.CumtLocalRepository
import com.xingheyuzhuan.shiguangschedule.cumt.CumtScoreItem
import com.xingheyuzhuan.shiguangschedule.cumt.CumtServiceRepository
import com.xingheyuzhuan.shiguangschedule.data.model.AppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.components.ToastManager
import com.xingheyuzhuan.shiguangschedule.ui.schedule.components.WallpaperHeaderTextShadow
import com.xingheyuzhuan.shiguangschedule.ui.theme.AtelierMetadataFooter
import com.xingheyuzhuan.shiguangschedule.ui.theme.AtelierSectionRule
import com.xingheyuzhuan.shiguangschedule.ui.theme.CrystalAtelierBackdrop
import com.xingheyuzhuan.shiguangschedule.ui.theme.CrystalAtelierPalette
import com.xingheyuzhuan.shiguangschedule.ui.theme.CrystalPrismButton
import com.xingheyuzhuan.shiguangschedule.ui.theme.FacetedCrystalEmblem
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalAppUiStyle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinViewModel
import shiguangschedule.shared.generated.resources.Res
import shiguangschedule.shared.generated.resources.account_circle_24px
import shiguangschedule.shared.generated.resources.award_star_24px
import shiguangschedule.shared.generated.resources.bolt_24px
import shiguangschedule.shared.generated.resources.calendar_today_24px
import shiguangschedule.shared.generated.resources.chevron_right_24px
import shiguangschedule.shared.generated.resources.cloud_24px
import shiguangschedule.shared.generated.resources.credit_card_24px
import shiguangschedule.shared.generated.resources.directions_bus_24px
import shiguangschedule.shared.generated.resources.image_24px
import shiguangschedule.shared.generated.resources.menu_book_24px
import shiguangschedule.shared.generated.resources.refresh_24px
import shiguangschedule.shared.generated.resources.schedule_24px
import shiguangschedule.shared.generated.resources.school_24px
import shiguangschedule.shared.generated.resources.wifi_24px
import kotlin.math.round
import kotlin.time.Clock

@KoinViewModel
class CampusDiscoverViewModel(
    private val localRepo: CumtLocalRepository,
    private val serviceRepo: CumtServiceRepository
) : ViewModel() {

    val profile: StateFlow<CumtAccountProfile> = localRepo.profileFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CumtAccountProfile()
    )

    val cardInfo: StateFlow<CumtCampusCardInfo> = localRepo.campusCardFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CumtCampusCardInfo()
    )

    val dormPower: StateFlow<CumtDormPowerInfo> = localRepo.dormPowerFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CumtDormPowerInfo()
    )

    val exams: StateFlow<List<CumtExamItem>> = localRepo.examsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val scores: StateFlow<List<CumtScoreItem>> = localRepo.scoresFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val aiConfig: StateFlow<CumtAiConfig> = localRepo.aiConfigFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CumtAiConfig()
    )

    private val _isRefreshingCard = MutableStateFlow(false)
    val isRefreshingCard: StateFlow<Boolean> = _isRefreshingCard.asStateFlow()

    private val _isRefreshingPower = MutableStateFlow(false)
    val isRefreshingPower: StateFlow<Boolean> = _isRefreshingPower.asStateFlow()

    fun refreshCampusCard() {
        if (_isRefreshingCard.value) return
        viewModelScope.launch {
            val creds = localRepo.getSavedCredentials()
            if (creds == null) {
                ToastManager.show("请先绑定统一身份认证")
                return@launch
            }
            _isRefreshingCard.value = true
            serviceRepo.fetchCampusCardInfo(creds.first, creds.second).fold(
                onSuccess = {
                    localRepo.saveCampusCard(it)
                    ToastManager.show("一卡通余额已更新")
                },
                onFailure = { ToastManager.show(it.message ?: "刷新失败") }
            )
            _isRefreshingCard.value = false
        }
    }

    fun refreshDormPower() {
        val current = dormPower.value
        if (current.roomId.isBlank() || _isRefreshingPower.value) return
        val campus = CumtDormCampus.fromId(current.campusId)
        val building = CumtDormCatalog.resolveBuilding(current.campusId, current.buildingId, current.buildingName)
        viewModelScope.launch {
            val creds = localRepo.getSavedCredentials()
            if (creds == null) {
                ToastManager.show("请先绑定统一身份认证")
                return@launch
            }
            val sid = current.studentIdUsed.ifBlank { creds.first }
            _isRefreshingPower.value = true
            serviceRepo.queryDormPower(
                casUsername = creds.first,
                casPassword = creds.second,
                campus = campus,
                building = building,
                roomId = current.roomId,
                queryStudentId = sid
            ).fold(
                onSuccess = {
                    localRepo.saveDormPower(it.copy(maxPower = maxOf(current.maxPower, it.remainingPower, 100.0)))
                    ToastManager.show("宿舍电量已更新")
                },
                onFailure = { ToastManager.show(it.message ?: "刷新失败") }
            )
            _isRefreshingPower.value = false
        }
    }
}

private data class DiscoverToolItem(
    val title: String,
    val englishTag: String,
    val subtitle: String,
    val icon: DrawableResource,
    val accent: CumtAccent,
    val badge: String? = null,
    val onClick: () -> Unit
)

private fun formatDecimal(value: Double): String {
    val cents = round(value * 100.0).toLong()
    return "${cents / 100}.${kotlin.math.abs(cents % 100).toString().padStart(2, '0')}"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampusDiscoverScreen(
    onNavigate: (Destination) -> Unit,
    hasSharedWallpaper: Boolean = false,
    viewModel: CampusDiscoverViewModel = koinViewModel()
) {
    val profile by viewModel.profile.collectAsState()
    val cardInfo by viewModel.cardInfo.collectAsState()
    val dormPower by viewModel.dormPower.collectAsState()
    val exams by viewModel.exams.collectAsState()
    val scores by viewModel.scores.collectAsState()
    val aiConfig by viewModel.aiConfig.collectAsState()
    val isRefreshingCard by viewModel.isRefreshingCard.collectAsState()
    val isRefreshingPower by viewModel.isRefreshingPower.collectAsState()

    var showVpnDialog by remember { mutableStateOf(false) }

    val now = remember {
        Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
    }
    val today = now.date
    val greeting = remember(now.hour) {
        when (now.hour) {
            in 5..11 -> "早安，矿大人"
            in 12..13 -> "午安，矿大人"
            in 14..17 -> "下午好，矿大人"
            else -> "晚上好，矿大人"
        }
    }

    val upcomingExams = remember(exams, today) {
        exams.mapNotNull { e ->
            val d = runCatching { LocalDate(e.year, e.month, e.day) }.getOrNull() ?: return@mapNotNull null
            val diff = today.daysUntil(d)
            if (diff >= 0) e to diff else null
        }.sortedBy { it.second }
    }
    val upcomingExamCount = upcomingExams.size
    val nearestSpotlight = upcomingExams.firstOrNull()?.takeIf { it.second <= 14 }

    val tools = listOf(
        DiscoverToolItem(
            title = "教务导课表",
            englishTag = "IMPORT",
            subtitle = "本科 / 研究生正方导入",
            icon = Res.drawable.school_24px,
            accent = CumtAccent.INDIGO,
            onClick = { onNavigate(Destination.CumtCourseImport) }
        ),
        DiscoverToolItem(
            title = "考试倒计时",
            englishTag = "EXAMS",
            subtitle = "抓考表与同步进课表",
            icon = Res.drawable.schedule_24px,
            accent = CumtAccent.CORAL,
            badge = if (upcomingExamCount > 0) "待考 $upcomingExamCount" else null,
            onClick = { onNavigate(Destination.CumtExams) }
        ),
        DiscoverToolItem(
            title = "成绩与绩点",
            englishTag = "GPA",
            subtitle = "加权均分与保研计算",
            icon = Res.drawable.award_star_24px,
            accent = CumtAccent.AMBER,
            badge = if (scores.isNotEmpty()) "${scores.size} 门" else null,
            onClick = { onNavigate(Destination.CumtScores) }
        ),
        DiscoverToolItem(
            title = "矿大图书馆",
            englishTag = "LIBRARY",
            subtitle = "在借续借与馆藏检索",
            icon = Res.drawable.menu_book_24px,
            accent = CumtAccent.EMERALD,
            onClick = { onNavigate(Destination.CumtLibrary) }
        ),
        DiscoverToolItem(
            title = "校车时刻表",
            englishTag = "SHUTTLE",
            subtitle = "南湖 / 文昌实时倒计时",
            icon = Res.drawable.directions_bus_24px,
            accent = CumtAccent.SKY,
            onClick = { onNavigate(Destination.CumtSchoolBus) }
        ),
        DiscoverToolItem(
            title = "校园网登录",
            englishTag = "NETWORK",
            subtitle = "四网合一与自动认证",
            icon = Res.drawable.wifi_24px,
            accent = CumtAccent.VIOLET,
            onClick = { onNavigate(Destination.CumtCampusNet) }
        ),
        DiscoverToolItem(
            title = "矿大校历",
            englishTag = "CALENDAR",
            subtitle = "官方教学周历与放假",
            icon = Res.drawable.calendar_today_24px,
            accent = CumtAccent.ORANGE,
            onClick = { onNavigate(Destination.WebView(CumtConstants.SCHOOL_CALENDAR_URL, null)) }
        ),
        DiscoverToolItem(
            title = "校外 VPN 指引",
            englishTag = "VPN",
            subtitle = "校外访问教务与校内网",
            icon = Res.drawable.cloud_24px,
            accent = CumtAccent.SLATE,
            onClick = { showVpnDialog = true }
        )
    )

    val isElegant = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = CrystalAtelierPalette.current()

    val cardBgColor = when {
        hasSharedWallpaper -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.82f)
        isElegant -> palette.surface.copy(alpha = 0.94f)
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    val cardBorderColor = when {
        hasSharedWallpaper -> Color.White.copy(alpha = 0.36f)
        isElegant -> palette.hairline
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (isElegant && !hasSharedWallpaper) {
            CrystalAtelierBackdrop()
        }

    Scaffold(
        containerColor = if (hasSharedWallpaper || isElegant) Color.Transparent else MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    if (isElegant) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(5.5.dp)
                                    .graphicsLayer { rotationZ = 45f }
                                    .background(if (hasSharedWallpaper) Color.White else palette.ruby)
                            )
                            Text(
                                text = "CAMPUS",
                                fontFamily = FontFamily.Serif,
                                fontSize = 15.sp,
                                letterSpacing = 3.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (hasSharedWallpaper) Color.White else palette.ink,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    shadow = if (hasSharedWallpaper) WallpaperHeaderTextShadow else null
                                )
                            )
                            Text(
                                text = "//",
                                fontSize = 12.sp,
                                color = if (hasSharedWallpaper) Color.White.copy(alpha = 0.7f) else palette.ruby.copy(alpha = 0.75f)
                            )
                            Text(
                                text = "矿大校园",
                                fontSize = 13.5.sp,
                                letterSpacing = 1.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (hasSharedWallpaper) Color.White.copy(alpha = 0.9f) else palette.inkMuted
                            )
                        }
                    } else {
                        Text(
                            text = "矿大校园",
                            fontWeight = FontWeight.ExtraBold,
                            color = if (hasSharedWallpaper) Color.White else MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.titleLarge.copy(
                                shadow = if (hasSharedWallpaper) WallpaperHeaderTextShadow else null
                            )
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        val navBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.TopCenter
        ) {
        val toolColumns = if (maxWidth >= 680.dp) 4 else 2
        LazyColumn(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth()
                .widthIn(max = 920.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 4.dp,
                bottom = navBottom + 96.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 顶部认证 Hero 卡（晶曜雅韵模式呈现多面晶核与棱柱按钮；经典模式保留南湖图书馆横幅）
            item {
                val isBound = profile.username.isNotBlank()
                val studentName = profile.name.trim()
                if (isElegant) {
                    Surface(
                        onClick = { onNavigate(Destination.CumtAuth) },
                        shape = RoundedCornerShape(12.dp),
                        color = cardBgColor,
                        border = BorderStroke(0.85.dp, cardBorderColor),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                FacetedCrystalEmblem(size = 86.dp, animated = true)
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = greeting,
                                            fontFamily = FontFamily.Serif,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            letterSpacing = 0.8.sp,
                                            color = palette.ink,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(4.dp),
                                            color = if (isBound) palette.rubySoft else palette.surfaceSubtle,
                                            border = BorderStroke(
                                                0.7.dp,
                                                if (isBound) palette.ruby.copy(alpha = 0.45f) else palette.hairlineStrong
                                            )
                                        ) {
                                            Text(
                                                text = if (isBound) "◆ 已认证" else "◇ 未绑定",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (isBound) palette.ruby else palette.inkMuted,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = when {
                                            isBound && studentName.isNotBlank() -> "$studentName · 统一身份认证已就绪"
                                            isBound -> "统一身份认证已就绪 · 本地加密直连官服"
                                            else -> "绑定矿大统一身份认证，解锁教务 / 图书馆 / 一卡通"
                                        },
                                        fontSize = 12.sp,
                                        color = palette.inkMuted,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    CrystalPrismButton(
                                        title = if (isBound) "IMPORT SCHEDULE" else "CONNECT CUMT",
                                        subtitle = if (isBound) "一键同步正方教务课表" else "绑定矿大统一身份认证",
                                        height = 44.dp,
                                        onClick = {
                                            if (isBound) onNavigate(Destination.CumtCourseImport)
                                            else onNavigate(Destination.CumtAuth)
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                            AtelierMetadataFooter(
                                prefix = "CUMT ARCHIVE",
                                detail = "南湖 · 文昌双校区直连 | 点击管理统一身份认证"
                            )
                        }
                    }
                } else {
                val cardShape = RoundedCornerShape(24.dp)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(118.dp)
                        .clip(cardShape)
                        .clickable { onNavigate(Destination.CumtAuth) }
                ) {
                    Image(
                        painter = painterResource(Res.drawable.cumt_campus_banner),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    // 仅左侧柔和暗化渐变蒙版，保证白字高对比度同时保留右侧南湖图书馆与镜湖倒影
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.horizontalGradient(
                                    0.0f to Color(0xDE0E3A4D),
                                    0.56f to Color(0xB30E3A4D),
                                    1.0f to Color(0x220E3A4D)
                                )
                            )
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.16f),
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    vectorResource(Res.drawable.account_circle_24px),
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = greeting,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                CumtStatusPill(
                                    text = if (isBound) "已认证" else "未绑定",
                                    containerColor = Color.White.copy(alpha = 0.22f),
                                    contentColor = Color.White,
                                    dotColor = if (isBound) Color(0xFF7BE0B2) else Color(0xFFFFCA73)
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = when {
                                    isBound && studentName.isNotBlank() ->
                                        "$studentName · 统一身份认证已就绪"
                                    isBound ->
                                        "统一身份认证已就绪 · 本地加密直连官服"
                                    else ->
                                        "绑定矿大统一身份认证，解锁一卡通 / 图书馆 / 自动填表"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.90f),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            vectorResource(Res.drawable.chevron_right_24px),
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.88f)
                        )
                    }
                }
                }
            }

            // 校园卡 & 宿舍电量双实时看板（等高对齐）
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CumtSurfaceCard(
                        onClick = { onNavigate(Destination.CumtCampusCard) },
                        containerColor = cardBgColor,
                        borderColor = cardBorderColor,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CumtIconBadge(
                                        icon = Res.drawable.credit_card_24px,
                                        accent = CumtAccent.OCEAN,
                                        size = 32.dp,
                                        iconSize = 18.dp,
                                        cornerRadius = 10.dp
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = "校园卡",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                IconButton(
                                    onClick = viewModel::refreshCampusCard,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    if (isRefreshingCard) {
                                        CircularProgressIndicator(modifier = Modifier.size(15.dp), strokeWidth = 2.dp)
                                    } else {
                                        Icon(
                                            vectorResource(Res.drawable.refresh_24px),
                                            contentDescription = "刷新校园卡",
                                            modifier = Modifier.size(18.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = if (cardInfo.updatedAtMillis > 0L) "¥ ${formatDecimal(cardInfo.balance)}" else "未查询",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontFamily = if (isElegant) FontFamily.Serif else FontFamily.Default,
                                    letterSpacing = if (isElegant) 0.6.sp else 0.sp
                                ),
                                fontWeight = if (isElegant) FontWeight.SemiBold else FontWeight.ExtraBold,
                                color = if (isElegant) palette.ink else CumtAccent.OCEAN.contentColor()
                            )
                            Spacer(Modifier.weight(1f))
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "流水与在线充值",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    val powerLow = dormPower.roomId.isNotBlank() && dormPower.remainingPower < 15.0
                    val powerAccent = if (powerLow) CumtAccent.CORAL else CumtAccent.TEAL
                    val powerRatio = if (dormPower.maxPower > 0.0 && dormPower.roomId.isNotBlank()) {
                        (dormPower.remainingPower / dormPower.maxPower).toFloat().coerceIn(0f, 1f)
                    } else 0f

                    CumtSurfaceCard(
                        onClick = { onNavigate(Destination.CumtDormPower) },
                        containerColor = cardBgColor,
                        borderColor = cardBorderColor,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CumtIconBadge(
                                        icon = Res.drawable.bolt_24px,
                                        accent = powerAccent,
                                        size = 32.dp,
                                        iconSize = 18.dp,
                                        cornerRadius = 10.dp
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = "宿舍电量",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                IconButton(
                                    onClick = viewModel::refreshDormPower,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    if (isRefreshingPower) {
                                        CircularProgressIndicator(modifier = Modifier.size(15.dp), strokeWidth = 2.dp)
                                    } else {
                                        Icon(
                                            vectorResource(Res.drawable.refresh_24px),
                                            contentDescription = "刷新电量",
                                            modifier = Modifier.size(18.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = if (dormPower.roomId.isNotBlank()) {
                                    "${formatDecimal(dormPower.remainingPower)} 度"
                                } else {
                                    "点击绑定"
                                },
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontFamily = if (isElegant) FontFamily.Serif else FontFamily.Default,
                                    letterSpacing = if (isElegant) 0.6.sp else 0.sp
                                ),
                                fontWeight = if (isElegant) FontWeight.SemiBold else FontWeight.ExtraBold,
                                color = when {
                                    isElegant && powerLow -> palette.ruby
                                    isElegant -> palette.ink
                                    else -> powerAccent.contentColor()
                                }
                            )
                            Spacer(Modifier.weight(1f))
                            Spacer(Modifier.height(6.dp))
                            if (dormPower.roomId.isNotBlank()) {
                                LinearProgressIndicator(
                                    progress = { powerRatio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .clip(RoundedCornerShape(2.dp)),
                                    color = powerAccent.contentColor(),
                                    trackColor = powerAccent.containerColor(),
                                    strokeCap = StrokeCap.Round
                                )
                                Spacer(Modifier.height(4.dp))
                            }
                            Text(
                                text = if (dormPower.roomId.isNotBlank()) {
                                    "${dormPower.buildingName} ${dormPower.roomId}"
                                } else {
                                    "南湖 / 文昌双校区实时查电"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Notion 极简风「矿大 AI 助手」独立入口横幅（同时让下方矿大百宝箱形成对称 4x2 网格）
            item {
                CumtSurfaceCard(
                    onClick = { onNavigate(Destination.CumtAiCourseImport) },
                    containerColor = cardBgColor,
                    borderColor = cardBorderColor,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 15.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AiOrbAvatarSurface(
                            aiConfig = aiConfig,
                            size = 44.dp
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "矿大 AI 课表助手",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                CumtStatusPill(
                                    text = if (aiConfig.hasApiKey) "已就绪" else "去配置",
                                    containerColor = if (aiConfig.hasApiKey) {
                                        CumtAccent.EMERALD.containerColor()
                                    } else {
                                        CumtAccent.SLATE.containerColor()
                                    },
                                    contentColor = if (aiConfig.hasApiKey) {
                                        CumtAccent.EMERALD.contentColor()
                                    } else {
                                        CumtAccent.SLATE.contentColor()
                                    }
                                )
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = "自然语言加调课 · 实验表识图 · 悬浮窗与 MCP 服务",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            vectorResource(Res.drawable.chevron_right_24px),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 近期考试聚焦条（14 天内存在考试时展示）
            if (nearestSpotlight != null) {
                item {
                    val (exam, daysLeft) = nearestSpotlight
                    CumtSurfaceCard(
                        onClick = { onNavigate(Destination.CumtExams) },
                        containerColor = CumtAccent.CORAL.containerColor().copy(alpha = 0.65f),
                        borderColor = CumtAccent.CORAL.contentColor().copy(alpha = 0.28f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CumtIconBadge(
                                icon = Res.drawable.schedule_24px,
                                accent = CumtAccent.CORAL,
                                size = 42.dp,
                                iconSize = 20.dp
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    CumtStatusPill(
                                        text = if (daysLeft == 0) "今天考试" else "距下一场 $daysLeft 天",
                                        containerColor = CumtAccent.CORAL.contentColor(),
                                        contentColor = MaterialTheme.colorScheme.surface
                                    )
                                    if (exam.syncedToSchedule) {
                                        CumtStatusPill(
                                            text = "已入课表",
                                            containerColor = MaterialTheme.colorScheme.surface,
                                            contentColor = CumtAccent.EMERALD.contentColor()
                                        )
                                    }
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = exam.courseName,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = CumtAccent.CORAL.contentColor(),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                val meta = listOf(
                                    exam.dateTimeRaw,
                                    exam.location,
                                    exam.seatNumber.takeIf { it.isNotBlank() }?.let { "座$it" } ?: ""
                                ).filter { it.isNotBlank() }.joinToString(" · ")
                                if (meta.isNotBlank()) {
                                    Text(
                                        text = meta,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CumtAccent.CORAL.contentColor().copy(alpha = 0.85f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            Icon(
                                vectorResource(Res.drawable.chevron_right_24px),
                                contentDescription = null,
                                tint = CumtAccent.CORAL.contentColor()
                            )
                        }
                    }
                }
            }

            // 校园功能网格标题
            item {
                if (hasSharedWallpaper) {
                    Column(modifier = Modifier.padding(horizontal = 2.dp)) {
                        Text(
                            text = "矿大百宝箱",
                            style = MaterialTheme.typography.titleMedium.copy(shadow = WallpaperHeaderTextShadow),
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "点击直达校内教务与生活服务",
                            style = MaterialTheme.typography.labelSmall.copy(shadow = WallpaperHeaderTextShadow),
                            color = Color.White.copy(alpha = 0.86f)
                        )
                    }
                } else if (isElegant) {
                    AtelierSectionRule(
                        englishTag = "SERVICES",
                        chineseTitle = "矿大百宝箱"
                    )
                } else {
                    CumtSectionHeader(
                        title = "矿大百宝箱",
                        subtitle = "点击直达校内教务与生活服务"
                    )
                }
            }

            // 响应式卡片网格（手机 2 列，平板 4 列）
            val rows = tools.chunked(toolColumns)
            items(rows.size) { rowIdx ->
                val rowItems = rows[rowIdx]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { tool ->
                        DiscoverToolCard(
                            item = tool,
                            containerColor = cardBgColor,
                            borderColor = cardBorderColor,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(toolColumns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        }
    }
    }

    if (showVpnDialog) {
        AlertDialog(
            onDismissRequest = { showVpnDialog = false },
            title = { Text("校外访问矿大内网指引") },
            text = {
                Text("本科/研究生教务与部分校内服务仅限校内网访问。处于校外网络时，可参考信息中心官方教程使用 WebVPN 或客户端 VPN 接入。")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showVpnDialog = false
                        onNavigate(Destination.WebView(CumtConstants.VPN_GUIDE_WEB_URL, null))
                    }
                ) { Text("WebVPN 教程") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showVpnDialog = false
                        onNavigate(Destination.WebView(CumtConstants.VPN_GUIDE_CLIENT_URL, null))
                    }
                ) { Text("客户端 VPN 教程") }
            }
        )
    }
}

@Composable
private fun DiscoverToolCard(
    item: DiscoverToolItem,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f),
    modifier: Modifier = Modifier
) {
    val isElegant = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = CrystalAtelierPalette.current()

    CumtSurfaceCard(
        onClick = item.onClick,
        containerColor = containerColor,
        borderColor = borderColor,
        modifier = modifier
    ) {
        if (isElegant) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(4.5.dp)
                                .graphicsLayer { rotationZ = 45f }
                                .background(palette.ruby)
                        )
                        Box(
                            modifier = Modifier
                                .width(10.dp)
                                .height(0.8.dp)
                                .background(palette.hairlineStrong)
                        )
                        Text(
                            text = item.englishTag,
                            fontFamily = FontFamily.Serif,
                            fontSize = 10.sp,
                            letterSpacing = 1.6.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.inkMuted,
                            maxLines = 1
                        )
                    }
                    Icon(
                        imageVector = vectorResource(item.icon),
                        contentDescription = null,
                        tint = palette.ruby.copy(alpha = 0.85f),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.4.sp,
                        color = palette.ink,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (!item.badge.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = palette.rubySoft,
                            border = BorderStroke(0.6.dp, palette.ruby.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = item.badge,
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.ruby,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp),
                                maxLines = 1
                            )
                        }
                    }
                }
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.inkSubtle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        } else {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    CumtIconBadge(
                        icon = item.icon,
                        accent = item.accent,
                        size = 42.dp,
                        iconSize = 21.dp,
                        cornerRadius = 13.dp
                    )
                    if (!item.badge.isNullOrBlank()) {
                        CumtStatusPill(
                            text = item.badge,
                            containerColor = item.accent.containerColor(),
                            contentColor = item.accent.contentColor()
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
