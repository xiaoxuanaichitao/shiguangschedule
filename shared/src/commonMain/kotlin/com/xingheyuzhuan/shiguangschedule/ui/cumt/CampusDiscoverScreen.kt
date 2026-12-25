package com.xingheyuzhuan.shiguangschedule.ui.cumt

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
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
import com.xingheyuzhuan.shiguangschedule.ui.theme.AnimatedCountUpText
import com.xingheyuzhuan.shiguangschedule.ui.theme.AnimatedEntrance
import com.xingheyuzhuan.shiguangschedule.ui.theme.ClickSparkBox
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuDotAuroraBackdrop
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuPalette
import com.xingheyuzhuan.shiguangschedule.ui.theme.JinghuSectionHeader
import com.xingheyuzhuan.shiguangschedule.ui.theme.LocalAppUiStyle
import com.xingheyuzhuan.shiguangschedule.ui.theme.MovingBorderButton
import com.xingheyuzhuan.shiguangschedule.ui.theme.MovingBorderSurface
import com.xingheyuzhuan.shiguangschedule.ui.theme.ShinyText
import com.xingheyuzhuan.shiguangschedule.ui.theme.SpotlightTiltCard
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
import org.jetbrains.compose.resources.painterResource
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
import shiguangschedule.shared.generated.resources.cumt_campus_banner
import shiguangschedule.shared.generated.resources.directions_bus_24px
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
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

    val allClassicTools = listOf(
        DiscoverToolItem(
            title = "教务导课表",
            subtitle = "本科 / 研究生正方导入",
            icon = Res.drawable.school_24px,
            accent = CumtAccent.OCEAN,
            onClick = { onNavigate(Destination.CumtCourseImport) }
        ),
        DiscoverToolItem(
            title = "考试倒计时",
            subtitle = "抓考表与同步进课表",
            icon = Res.drawable.schedule_24px,
            accent = CumtAccent.CORAL,
            badge = if (upcomingExamCount > 0) "待考 $upcomingExamCount" else null,
            onClick = { onNavigate(Destination.CumtExams) }
        ),
        DiscoverToolItem(
            title = "成绩与绩点",
            subtitle = "加权均分与保研计算",
            icon = Res.drawable.award_star_24px,
            accent = CumtAccent.AMBER,
            badge = if (scores.isNotEmpty()) "${scores.size} 门" else null,
            onClick = { onNavigate(Destination.CumtScores) }
        ),
        DiscoverToolItem(
            title = "矿大图书馆",
            subtitle = "在借续借与馆藏检索",
            icon = Res.drawable.menu_book_24px,
            accent = CumtAccent.EMERALD,
            onClick = { onNavigate(Destination.CumtLibrary) }
        ),
        DiscoverToolItem(
            title = "校车时刻表",
            subtitle = "南湖 / 文昌实时倒计时",
            icon = Res.drawable.directions_bus_24px,
            accent = CumtAccent.SKY,
            onClick = { onNavigate(Destination.CumtSchoolBus) }
        ),
        DiscoverToolItem(
            title = "校园网登录",
            subtitle = "四网合一与自动认证",
            icon = Res.drawable.wifi_24px,
            accent = CumtAccent.TEAL,
            onClick = { onNavigate(Destination.CumtCampusNet) }
        ),
        DiscoverToolItem(
            title = "矿大校历",
            subtitle = "官方教学周历与放假",
            icon = Res.drawable.calendar_today_24px,
            accent = CumtAccent.ORANGE,
            onClick = { onNavigate(Destination.WebView(CumtConstants.SCHOOL_CALENDAR_URL, null)) }
        ),
        DiscoverToolItem(
            title = "校外 VPN 指引",
            subtitle = "校外访问教务与校内网",
            icon = Res.drawable.cloud_24px,
            accent = CumtAccent.SLATE,
            onClick = { showVpnDialog = true }
        )
    )

    // 镜湖青瓷 Bento 模式下，「教务导课表」与「考试倒计时」已提级为上方非对称焦点卡，百宝箱呈现其余 6 项服务
    val bentoServiceTools = remember(allClassicTools) { allClassicTools.drop(2) }

    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT
    val palette = JinghuPalette.current()

    val cardBgColor = when {
        hasSharedWallpaper -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.82f)
        isJinghu -> palette.surface.copy(alpha = 0.94f)
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    val cardBorderColor = when {
        hasSharedWallpaper -> Color.White.copy(alpha = 0.36f)
        isJinghu -> palette.hairline
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.28f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (isJinghu && !hasSharedWallpaper) {
            JinghuDotAuroraBackdrop(auroraIntensity = 0.92f)
        }

        Scaffold(
            containerColor = if (hasSharedWallpaper || isJinghu) Color.Transparent else MaterialTheme.colorScheme.background,
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        if (isJinghu) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(if (hasSharedWallpaper) Color.White else palette.cyanBright)
                                )
                                Text(
                                    text = "矿大校园",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (hasSharedWallpaper) Color.White else palette.ink,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        shadow = if (hasSharedWallpaper) WallpaperHeaderTextShadow else null
                                    )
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
                val isWide = maxWidth >= 680.dp
                val toolColumns = if (isJinghu) {
                    if (isWide) 3 else 2
                } else {
                    if (isWide) 4 else 2
                }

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
                    // 1. 顶部校园主视觉 Hero 卡片
                    item {
                        val isBound = profile.username.isNotBlank()
                        val studentName = profile.name.trim()
                        if (isJinghu) {
                            AnimatedEntrance {
                                SpotlightTiltCard(
                                    onClick = { onNavigate(Destination.CumtAuth) },
                                    cornerRadius = 24.dp,
                                    containerColor = Color(0xFF0A2A31),
                                    borderColor = if (hasSharedWallpaper) Color.White.copy(alpha = 0.35f) else palette.cyan.copy(alpha = 0.38f),
                                    spotlightColor = palette.amberBright,
                                    tiltAmplitude = 4.2f,
                                    enableClickSpark = false,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        Image(
                                            painter = painterResource(Res.drawable.cumt_campus_banner),
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.matchParentSize()
                                        )
                                        Box(
                                            modifier = Modifier
                                                .matchParentSize()
                                                .background(
                                                    Brush.horizontalGradient(
                                                        0.0f to Color(0xEC07252B),
                                                        0.62f to Color(0xC909353D),
                                                        1.0f to Color(0x520A3C45)
                                                    )
                                                )
                                        )
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 18.dp, vertical = 16.dp),
                                            verticalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    ShinyText(
                                                        text = greeting,
                                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                        baseColor = Color.White,
                                                        shineColor = Color(0xFFFFD88A)
                                                    )
                                                    CumtStatusPill(
                                                        text = if (isBound) "已认证" else "未绑定",
                                                        containerColor = Color.White.copy(alpha = 0.18f),
                                                        contentColor = Color.White,
                                                        dotColor = if (isBound) Color(0xFF63E3DA) else Color(0xFFFFCA73)
                                                    )
                                                }
                                                Surface(
                                                    onClick = { onNavigate(Destination.CumtAuth) },
                                                    shape = CircleShape,
                                                    color = Color.White.copy(alpha = 0.16f),
                                                    border = BorderStroke(0.75.dp, Color.White.copy(alpha = 0.28f))
                                                ) {
                                                    Text(
                                                        text = "认证管理",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color.White,
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                                    )
                                                }
                                            }

                                            Text(
                                                text = when {
                                                    isBound && studentName.isNotBlank() ->
                                                        "$studentName · 统一身份认证已就绪 · 南湖与文昌双校区官服直连"
                                                    isBound ->
                                                        "统一身份认证已就绪 · 凭据本地加密保存，直连校内官服"
                                                    else ->
                                                        "绑定矿大统一身份认证，解锁教务导课、一卡通、电量与图书馆"
                                                },
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color.White.copy(alpha = 0.88f),
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )

                                            MovingBorderButton(
                                                text = if (isBound) "一键同步正方教务课表" else "绑定矿大统一身份认证",
                                                height = 42.dp,
                                                cornerRadius = 13.dp,
                                                onClick = {
                                                    if (isBound) onNavigate(Destination.CumtCourseImport)
                                                    else onNavigate(Destination.CumtAuth)
                                                },
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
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

                    // 2. 校园卡 & 宿舍电量双实时看板（非对称比例 + React Bits CountUp 滚数 + 触控聚光）
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(IntrinsicSize.Max),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val cardContent: @Composable () -> Unit = {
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
                                        ClickSparkBox(enabled = isJinghu, sparkRadius = 16.dp, sparkSize = 5.dp) {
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
                                    }
                                    Spacer(Modifier.height(12.dp))
                                    if (cardInfo.updatedAtMillis > 0L) {
                                        if (isJinghu) {
                                            AnimatedCountUpText(
                                                targetValue = cardInfo.balance,
                                                prefix = "¥ ",
                                                decimals = 2,
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = palette.cyan
                                            )
                                        } else {
                                            Text(
                                                text = "¥ ${formatDecimal(cardInfo.balance)}",
                                                style = MaterialTheme.typography.headlineSmall,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = CumtAccent.OCEAN.contentColor()
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = "点击查询",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isJinghu) palette.ink else CumtAccent.OCEAN.contentColor()
                                        )
                                    }
                                    Spacer(Modifier.weight(1f))
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = "流水明细与在线充值",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isJinghu) {
                                SpotlightTiltCard(
                                    onClick = { onNavigate(Destination.CumtCampusCard) },
                                    containerColor = cardBgColor,
                                    borderColor = cardBorderColor,
                                    spotlightColor = palette.cyanBright,
                                    tiltAmplitude = 4.5f,
                                    modifier = Modifier
                                        .weight(1.04f)
                                        .fillMaxHeight()
                                ) {
                                    cardContent()
                                }
                            } else {
                                CumtSurfaceCard(
                                    onClick = { onNavigate(Destination.CumtCampusCard) },
                                    containerColor = cardBgColor,
                                    borderColor = cardBorderColor,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    cardContent()
                                }
                            }

                            val powerLow = dormPower.roomId.isNotBlank() && dormPower.remainingPower < 15.0
                            val powerAccent = if (powerLow) CumtAccent.CORAL else CumtAccent.TEAL
                            val powerRatio = if (dormPower.maxPower > 0.0 && dormPower.roomId.isNotBlank()) {
                                (dormPower.remainingPower / dormPower.maxPower).toFloat().coerceIn(0f, 1f)
                            } else 0f

                            val powerContent: @Composable () -> Unit = {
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
                                        ClickSparkBox(enabled = isJinghu, sparkRadius = 16.dp, sparkSize = 5.dp) {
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
                                    }
                                    Spacer(Modifier.height(12.dp))
                                    if (dormPower.roomId.isNotBlank()) {
                                        if (isJinghu) {
                                            AnimatedCountUpText(
                                                targetValue = dormPower.remainingPower,
                                                suffix = " 度",
                                                decimals = 2,
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = if (powerLow) palette.vermilion else palette.jade
                                            )
                                        } else {
                                            Text(
                                                text = "${formatDecimal(dormPower.remainingPower)} 度",
                                                style = MaterialTheme.typography.headlineSmall,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = powerAccent.contentColor()
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = "点击绑定",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isJinghu) palette.ink else powerAccent.contentColor()
                                        )
                                    }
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
                                            "南湖 / 文昌实时查电"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }

                            if (isJinghu) {
                                SpotlightTiltCard(
                                    onClick = { onNavigate(Destination.CumtDormPower) },
                                    containerColor = cardBgColor,
                                    borderColor = cardBorderColor,
                                    spotlightColor = if (powerLow) palette.vermilion else palette.amberBright,
                                    tiltAmplitude = 4.5f,
                                    modifier = Modifier
                                        .weight(0.96f)
                                        .fillMaxHeight()
                                ) {
                                    powerContent()
                                }
                            } else {
                                CumtSurfaceCard(
                                    onClick = { onNavigate(Destination.CumtDormPower) },
                                    containerColor = cardBgColor,
                                    borderColor = cardBorderColor,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    powerContent()
                                }
                            }
                        }
                    }

                    // 3. 近期考试聚焦条（14 天内存在考试时以 MovingBorder 流光高亮）
                    if (nearestSpotlight != null) {
                        item {
                            val (exam, daysLeft) = nearestSpotlight
                            val examRow: @Composable () -> Unit = {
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

                            if (isJinghu) {
                                MovingBorderSurface(
                                    onClick = { onNavigate(Destination.CumtExams) },
                                    cornerRadius = 18.dp,
                                    borderWidth = 1.4.dp,
                                    cometColor = palette.vermilion,
                                    secondaryCometColor = palette.amberBright,
                                    containerColor = palette.vermilionSoft.copy(alpha = if (hasSharedWallpaper) 0.88f else 0.78f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    examRow()
                                }
                            } else {
                                CumtSurfaceCard(
                                    onClick = { onNavigate(Destination.CumtExams) },
                                    containerColor = CumtAccent.CORAL.containerColor().copy(alpha = 0.65f),
                                    borderColor = CumtAccent.CORAL.contentColor().copy(alpha = 0.28f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    examRow()
                                }
                            }
                        }
                    }

                    // 4. 核心功能区：镜湖青瓷采用非对称 Bento 组合（左 AI 助手主卡 + 右 教务导课/考试倒计时叠卡）
                    if (isJinghu) {
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // 左侧主推 Bento：矿大 AI 课表助手
                                SpotlightTiltCard(
                                    onClick = { onNavigate(Destination.CumtAiCourseImport) },
                                    containerColor = cardBgColor,
                                    borderColor = cardBorderColor,
                                    spotlightColor = palette.cyanBright,
                                    tiltAmplitude = 4.2f,
                                    modifier = Modifier
                                        .weight(1.12f)
                                        .fillMaxHeight()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(14.dp),
                                        verticalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            AiOrbAvatarSurface(aiConfig = aiConfig, size = 42.dp)
                                            CumtStatusPill(
                                                text = if (aiConfig.hasApiKey) "已就绪" else "去配置",
                                                containerColor = if (aiConfig.hasApiKey) palette.jadeSoft else palette.amberSoft,
                                                contentColor = if (aiConfig.hasApiKey) palette.jade else palette.amber,
                                                dotColor = if (aiConfig.hasApiKey) palette.jade else palette.amber
                                            )
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(
                                                text = "矿大 AI 助手",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = palette.ink
                                            )
                                            Text(
                                                text = "对话加调课 · 实验表识图 · 查空课与 MCP",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.inkSecondary,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            listOf("识图导课", "悬浮对话").forEach { tag ->
                                                Surface(
                                                    shape = RoundedCornerShape(8.dp),
                                                    color = palette.cyanSoft
                                                ) {
                                                    Text(
                                                        text = tag,
                                                        fontSize = 10.5.sp,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = palette.cyan,
                                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                // 右侧双层叠卡 Bento：教务导课表 + 考试倒计时
                                Column(
                                    modifier = Modifier
                                        .weight(0.88f)
                                        .fillMaxHeight(),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    SpotlightTiltCard(
                                        onClick = { onNavigate(Destination.CumtCourseImport) },
                                        containerColor = if (hasSharedWallpaper) cardBgColor else palette.cyanSoft.copy(alpha = if (palette.isDark) 0.55f else 0.70f),
                                        borderColor = palette.cyan.copy(alpha = 0.30f),
                                        spotlightColor = palette.cyanBright,
                                        tiltAmplitude = 4.5f,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .weight(1f)
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(12.dp),
                                            verticalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                CumtIconBadge(
                                                    icon = Res.drawable.school_24px,
                                                    accent = CumtAccent.OCEAN,
                                                    size = 30.dp,
                                                    iconSize = 17.dp,
                                                    cornerRadius = 9.dp
                                                )
                                                Icon(
                                                    vectorResource(Res.drawable.chevron_right_24px),
                                                    contentDescription = null,
                                                    tint = palette.cyan,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                            Spacer(Modifier.height(6.dp))
                                            Column {
                                                Text(
                                                    text = "教务导课表",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = palette.ink,
                                                    maxLines = 1
                                                )
                                                Text(
                                                    text = "本科 / 研究生正方",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.inkSecondary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }

                                    SpotlightTiltCard(
                                        onClick = { onNavigate(Destination.CumtExams) },
                                        containerColor = cardBgColor,
                                        borderColor = cardBorderColor,
                                        spotlightColor = palette.amberBright,
                                        tiltAmplitude = 4.5f,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .weight(1f)
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(12.dp),
                                            verticalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                CumtIconBadge(
                                                    icon = Res.drawable.schedule_24px,
                                                    accent = CumtAccent.CORAL,
                                                    size = 30.dp,
                                                    iconSize = 17.dp,
                                                    cornerRadius = 9.dp
                                                )
                                                if (upcomingExamCount > 0) {
                                                    CumtStatusPill(
                                                        text = "待考 $upcomingExamCount",
                                                        containerColor = palette.vermilionSoft,
                                                        contentColor = palette.vermilion
                                                    )
                                                }
                                            }
                                            Spacer(Modifier.height(6.dp))
                                            Column {
                                                Text(
                                                    text = "考试倒计时",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = palette.ink,
                                                    maxLines = 1
                                                )
                                                Text(
                                                    text = "抓考表与同步提醒",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.inkSecondary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        // 经典模式：AI 独立横幅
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
                                    AiOrbAvatarSurface(aiConfig = aiConfig, size = 44.dp)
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
                                                containerColor = if (aiConfig.hasApiKey) CumtAccent.EMERALD.containerColor() else CumtAccent.SLATE.containerColor(),
                                                contentColor = if (aiConfig.hasApiKey) CumtAccent.EMERALD.contentColor() else CumtAccent.SLATE.contentColor()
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
                    }

                    // 5. 矿大百宝箱分节标题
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
                        } else if (isJinghu) {
                            JinghuSectionHeader(
                                title = "矿大百宝箱",
                                subtitle = "校内教务、图书、出行与网络服务直达"
                            )
                        } else {
                            CumtSectionHeader(
                                title = "矿大百宝箱",
                                subtitle = "点击直达校内教务与生活服务"
                            )
                        }
                    }

                    // 6. 响应式服务 Bento 矩阵
                    val displayTools = if (isJinghu) bentoServiceTools else allClassicTools
                    val rows = displayTools.chunked(toolColumns)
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
    val isJinghu = LocalAppUiStyle.current == AppUiStyle.ELEGANT

    val innerContent: @Composable () -> Unit = {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                CumtIconBadge(
                    icon = item.icon,
                    accent = item.accent,
                    size = 40.dp,
                    iconSize = 20.dp,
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
            Spacer(Modifier.height(11.dp))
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

    if (isJinghu) {
        SpotlightTiltCard(
            onClick = item.onClick,
            cornerRadius = 18.dp,
            containerColor = containerColor,
            borderColor = borderColor,
            spotlightColor = item.accent.contentColor(),
            tiltAmplitude = 4.5f,
            modifier = modifier
        ) {
            innerContent()
        }
    } else {
        CumtSurfaceCard(
            onClick = item.onClick,
            containerColor = containerColor,
            borderColor = borderColor,
            modifier = modifier
        ) {
            innerContent()
        }
    }
}
