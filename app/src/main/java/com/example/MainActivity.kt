package com.nuur.muslim

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.nuur.muslim.data.local.DataManifest
import com.nuur.muslim.localization.AppLanguage
import com.nuur.muslim.localization.stringsFor
import com.nuur.muslim.ui.components.FullAudioPlayerSheet
import com.nuur.muslim.ui.components.MiniAudioPlayerBar
import com.nuur.muslim.ui.components.Muslim1ErrorState
import com.nuur.muslim.ui.components.Muslim1LoadingState
import com.nuur.muslim.ui.navigation.AppRoute
import com.nuur.muslim.ui.screens.AboutScreen
import com.nuur.muslim.ui.screens.AudioQuranScreen
import com.nuur.muslim.ui.screens.AuthScreen
import com.nuur.muslim.ui.screens.DownloadManagerScreen
import com.nuur.muslim.ui.screens.HomeScreen
import com.nuur.muslim.ui.screens.LanguageSelectionScreen
import com.nuur.muslim.ui.screens.MoreScreen
import com.nuur.muslim.ui.screens.NotificationsScreen
import com.nuur.muslim.ui.screens.ProfileScreen
import com.nuur.muslim.ui.screens.ReaderScreen
import com.nuur.muslim.ui.screens.SearchScreen
import com.nuur.muslim.ui.screens.SettingsScreen
import com.nuur.muslim.ui.screens.StudyHubScreen
import com.nuur.muslim.ui.screens.SurahListScreen
import com.nuur.muslim.ui.screens.TafsirLibraryScreen
import com.nuur.muslim.ui.screens.TafsirReaderScreen
import com.nuur.muslim.ui.screens.TafsirSearchScreen
import com.nuur.muslim.ui.screens.ToolsScreen
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurQuranTheme
import com.nuur.muslim.ui.viewmodel.AppViewModel
import com.nuur.muslim.ui.viewmodel.DataInitState
import com.nuur.muslim.ui.viewmodel.ToolsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    private val appViewModel: AppViewModel by viewModels {
        AppViewModel.Factory(application as NuurQuranApplication)
    }
    private val toolsViewModel: ToolsViewModel by viewModels {
        ToolsViewModel.Factory(application as NuurQuranApplication)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition {
            appViewModel.initState.value is DataInitState.Loading
        }
        enableEdgeToEdge()

        setContent {
            val settings by appViewModel.settings.collectAsStateWithLifecycle()
            val initState by appViewModel.initState.collectAsStateWithLifecycle()
            val strings = remember(settings.language) { stringsFor(settings.language) }
            val layoutDirection = if (settings.language == AppLanguage.ARABIC) {
                LayoutDirection.Rtl
            } else {
                LayoutDirection.Ltr
            }

            CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                NuurQuranTheme(themeMode = settings.themeMode) {
                    when (val state = initState) {
                        DataInitState.Loading -> {
                            Scaffold(contentWindowInsets = WindowInsets.safeDrawing) { padding ->
                                Muslim1LoadingState(
                                    message = strings.loadingData,
                                    modifier = Modifier.padding(padding)
                                )
                            }
                        }
                        is DataInitState.Error -> {
                            Scaffold(contentWindowInsets = WindowInsets.safeDrawing) { padding ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(padding)
                                        .padding(24.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Muslim1ErrorState(
                                        message = state.message,
                                        retryLabel = strings.retry,
                                        onRetry = { appViewModel.initializeDataset() }
                                    )
                                }
                            }
                        }
                        is DataInitState.Ready -> {
                            NuurQuranAppShell(
                                appViewModel = appViewModel,
                                toolsViewModel = toolsViewModel,
                                manifest = state.manifest
                            )
                        }
                    }
                }
            }
        }
    }
}

private data class TopNavItem(
    val route: AppRoute,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

@Composable
private fun NuurQuranAppShell(
    appViewModel: AppViewModel,
    toolsViewModel: ToolsViewModel,
    manifest: DataManifest
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination
    val scope = rememberCoroutineScope()

    val settings by appViewModel.settings.collectAsStateWithLifecycle()
    val strings = remember(settings.language) { stringsFor(settings.language) }
    val surahs by appViewModel.surahs.collectAsStateWithLifecycle()
    val juzEntries by appViewModel.juzEntries.collectAsStateWithLifecycle()
    val hizbEntries by appViewModel.hizbEntries.collectAsStateWithLifecycle()
    val bookmarkedGlobals by appViewModel.bookmarkedGlobalAyahs.collectAsStateWithLifecycle()
    val bookmarks by appViewModel.bookmarks.collectAsStateWithLifecycle()
    val notes by appViewModel.notes.collectAsStateWithLifecycle()
    val readingPlans by appViewModel.readingPlans.collectAsStateWithLifecycle()
    val quranicDuas by appViewModel.quranicDuas.collectAsStateWithLifecycle()
    val downloadedCounts by appViewModel.downloadedCounts.collectAsStateWithLifecycle()
    val audioState by appViewModel.audioState.collectAsStateWithLifecycle()
    val searchQuery by appViewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by appViewModel.searchResults.collectAsStateWithLifecycle()
    val isSearching by appViewModel.isSearching.collectAsStateWithLifecycle()
    val onlineTafsirState by appViewModel.onlineTafsirState.collectAsStateWithLifecycle()
    val cachedIbnKathirCount by appViewModel.cachedIbnKathirCount.collectAsStateWithLifecycle()
    val cachedIbnKathirSurahs by appViewModel.cachedIbnKathirSurahs.collectAsStateWithLifecycle()
    val tafsirSearchQuery by appViewModel.tafsirSearchQuery.collectAsStateWithLifecycle()
    val tafsirSearchResults by appViewModel.tafsirSearchResults.collectAsStateWithLifecycle()
    val isSearchingTafsir by appViewModel.isSearchingTafsir.collectAsStateWithLifecycle()
    val downloadingTafsirSurah by appViewModel.downloadingTafsirSurah.collectAsStateWithLifecycle()
    val tafsirDownloadError by appViewModel.tafsirDownloadError.collectAsStateWithLifecycle()

    val adhkarList by toolsViewModel.adhkarList.collectAsStateWithLifecycle()
    val adhkarCounters by toolsViewModel.adhkarCounters.collectAsStateWithLifecycle()
    val deviceAzimuth by toolsViewModel.deviceAzimuth.collectAsStateWithLifecycle()
    val hasCompassSensor by toolsViewModel.hasCompassSensor.collectAsStateWithLifecycle()
    val compassAccuracy by toolsViewModel.compassAccuracy.collectAsStateWithLifecycle()
    val locationFeedback by toolsViewModel.locationFeedback.collectAsStateWithLifecycle()
    val locationStatus by toolsViewModel.locationStatus.collectAsStateWithLifecycle()
    val isAdhanPlaying by toolsViewModel.isAdhanPlaying.collectAsStateWithLifecycle()
    val adhanFeedback by toolsViewModel.adhanFeedback.collectAsStateWithLifecycle()

    var showFullAudioPlayer by remember { mutableStateOf(false) }
    var backupFeedback by remember { mutableStateOf<String?>(null) }

    // 5 Primary Bottom Tabs matching Muslim1 Design: Home, Qur'an, Tafsir, More, Profile
    val navItems = listOf(
        TopNavItem(AppRoute.Home, strings.navHome, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        TopNavItem(AppRoute.Surahs, strings.navQuran, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook, "nav_surahs"),
        TopNavItem(AppRoute.TafsirLibrary, strings.navTafsir, Icons.Filled.Layers, Icons.Outlined.Layers, "nav_tafsir"),
        TopNavItem(AppRoute.More, strings.navMore, Icons.Filled.Apps, Icons.Outlined.Apps, "nav_more"),
        TopNavItem(AppRoute.Profile, strings.navProfile, Icons.Filled.Person, Icons.Outlined.Person, "nav_profile")
    )

    val isFullScreenReader = currentDest?.hasRoute<AppRoute.Reader>() == true ||
        currentDest?.hasRoute<AppRoute.TafsirReader>() == true

    fun navigateTop(route: AppRoute) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openReader(surahNum: Int, ayahNum: Int) {
        navController.navigate(AppRoute.Reader(surahNumber = surahNum, targetAyah = ayahNum))
    }

    fun openTafsirReader(sourceId: String, surahNum: Int, ayahNum: Int) {
        navController.navigate(
            AppRoute.TafsirReader(sourceId = sourceId, surahNumber = surahNum, ayahNumber = ayahNum)
        )
    }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var lastLocationGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    val startupLocationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        lastLocationGranted = granted
        if (granted) {
            toolsViewModel.applyDeviceCoarseLocation(strings, silent = false)
        }
    }

    LaunchedEffect(Unit) {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        lastLocationGranted = granted
        if (granted) {
            if (settings.useCustomGpsCoords || !settings.hasExplicitManualCity) {
                toolsViewModel.applyDeviceCoarseLocation(strings, silent = true)
            }
        } else if (!settings.hasPromptedLocation && !settings.hasExplicitManualCity) {
            toolsViewModel.markLocationPermissionPrompted()
            startupLocationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }

    DisposableEffect(lifecycleOwner, locationStatus.isProviderDisabled) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val nowGranted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
                if (!lastLocationGranted && nowGranted) {
                    lastLocationGranted = true
                    toolsViewModel.applyDeviceCoarseLocation(strings, silent = false)
                } else if (nowGranted && locationStatus.isProviderDisabled) {
                    val lm = context.getSystemService(android.content.Context.LOCATION_SERVICE) as? android.location.LocationManager
                    if (lm != null && LocationManagerCompat.isLocationEnabled(lm)) {
                        toolsViewModel.applyDeviceCoarseLocation(strings, silent = false)
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    var askedNotificationPermission by remember { mutableStateOf(false) }
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { _ -> }

    fun ensurePlaybackNotificationRequested() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !askedNotificationPermission) {
            askedNotificationPermission = true
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val res = appViewModel.exportBackupJson()
            res.onSuccess { jsonPayload ->
                val writeOk = withContext(Dispatchers.IO) {
                    runCatching {
                        context.contentResolver.openOutputStream(uri)?.use { os ->
                            os.write(jsonPayload.toByteArray(Charsets.UTF_8))
                        } ?: error("Cannot open output stream")
                    }
                }
                backupFeedback = if (writeOk.isSuccess) strings.backupExportSuccess else strings.backupError
            }.onFailure {
                backupFeedback = strings.backupError
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val raw = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        input.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Cannot open input stream")
                }
            }
            raw.onSuccess { text ->
                val res = appViewModel.importBackupJson(text)
                backupFeedback = res.fold(
                    onSuccess = { summary ->
                        "${strings.backupImportSuccess} (${summary.bookmarksRestored}/${summary.notesRestored}/${summary.plansRestored})"
                    },
                    onFailure = { strings.backupError }
                )
            }.onFailure {
                backupFeedback = strings.backupError
            }
        }
    }

    val ext = LocalMuslimColors.current

    fun isNavSelected(item: TopNavItem): Boolean = when (item.route) {
        is AppRoute.TafsirLibrary -> currentDest?.hasRoute<AppRoute.TafsirLibrary>() == true ||
            currentDest?.hasRoute<AppRoute.TafsirSearch>() == true
        is AppRoute.More -> currentDest?.hasRoute<AppRoute.More>() == true ||
            currentDest?.hasRoute<AppRoute.Tools>() == true ||
            currentDest?.hasRoute<AppRoute.Study>() == true ||
            currentDest?.hasRoute<AppRoute.AudioQuran>() == true ||
            currentDest?.hasRoute<AppRoute.Settings>() == true ||
            currentDest?.hasRoute<AppRoute.DownloadManager>() == true ||
            currentDest?.hasRoute<AppRoute.Notifications>() == true ||
            currentDest?.hasRoute<AppRoute.Language>() == true ||
            currentDest?.hasRoute<AppRoute.About>() == true ||
            currentDest?.hasRoute<AppRoute.Search>() == true
        is AppRoute.Profile -> currentDest?.hasRoute<AppRoute.Profile>() == true ||
            currentDest?.hasRoute<AppRoute.Auth>() == true
        else -> currentDest?.hasRoute(item.route::class) == true
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                Column {
                    MiniAudioPlayerBar(
                        audioState = audioState,
                        strings = strings,
                        onTogglePlayPause = { appViewModel.togglePlayPause() },
                        onPrevious = { appViewModel.previousAyah() },
                        onNext = { appViewModel.nextAyah() },
                        onSeek = { appViewModel.seekTo(it) },
                        onCycleRepeat = { appViewModel.cycleRepeatMode() },
                        onDismiss = { appViewModel.dismissAudio() },
                        onOpenReader = { s, a -> openReader(s, a) },
                        onExpandPlayer = { showFullAudioPlayer = true },
                        onRetryDownload = { failedSurahNum ->
                            surahs.firstOrNull { it.number == failedSurahNum }?.let { surah ->
                                appViewModel.downloadSurahAudio(surah)
                            }
                        }
                    )
                    if (!useRail && !isFullScreenReader) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            windowInsets = WindowInsets.navigationBars,
                            modifier = Modifier.testTag("bottom_navigation_bar")
                        ) {
                            navItems.forEach { item ->
                                val selected = isNavSelected(item)
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTop(item.route) },
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = ext.navActivePill,
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = item.label,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(3.dp))
                                            Box(
                                                modifier = Modifier
                                                    .width(34.dp)
                                                    .height(2.5.dp)
                                                    .clip(RoundedCornerShape(50))
                                                    .background(
                                                        if (selected) MaterialTheme.colorScheme.primary
                                                        else Color.Transparent
                                                    )
                                            )
                                        }
                                    },
                                    modifier = Modifier.testTag(item.tag)
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && !isFullScreenReader) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.testTag("side_navigation_rail")
                    ) {
                        Spacer(modifier = Modifier.height(12.dp))
                        navItems.forEach { item ->
                            val selected = isNavSelected(item)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTop(item.route) },
                                colors = NavigationRailItemDefaults.colors(
                                    indicatorColor = ext.navActivePill,
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                ),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label,
                                        modifier = Modifier.size(22.dp)
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag(item.tag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = AppRoute.Home,
                    modifier = Modifier.weight(1f)
                ) {
                    composable<AppRoute.Home> {
                        HomeScreen(
                            settings = settings,
                            strings = strings,
                            surahs = surahs,
                            readingPlans = readingPlans,
                            onOpenReader = { s, a -> openReader(s, a) },
                            onBrowseSurahs = { navigateTop(AppRoute.Surahs) },
                            onOpenToolsTab = { tab -> navController.navigate(AppRoute.Tools(initialTab = tab)) },
                            onOpenStudy = { navController.navigate(AppRoute.Study()) },
                            onOpenTafsir = { navigateTop(AppRoute.TafsirLibrary) },
                            onOpenTafsirReader = { src, s, a -> openTafsirReader(src, s, a) },
                            onOpenAudioQuran = { navController.navigate(AppRoute.AudioQuran) },
                            onOpenSearch = { navController.navigate(AppRoute.Search) },
                            onOpenSettings = { navController.navigate(AppRoute.Settings) },
                            onOpenNotifications = { navController.navigate(AppRoute.Notifications) },
                            onOpenMore = { navigateTop(AppRoute.More) }
                        )
                    }

                    composable<AppRoute.Surahs> {
                        SurahListScreen(
                            surahs = surahs,
                            downloadedCounts = downloadedCounts,
                            audioState = audioState,
                            strings = strings,
                            onOpenSurah = { s -> openReader(s, 1) },
                            onDownloadSurah = { surah -> appViewModel.downloadSurahAudio(surah) },
                            onCancelDownload = { appViewModel.cancelSurahDownload() },
                            juzEntries = juzEntries,
                            hizbEntries = hizbEntries,
                            onOpenReader = { s, a -> openReader(s, a) },
                            onOpenStudy = { navController.navigate(AppRoute.Study()) },
                            onOpenAudioQuran = { navController.navigate(AppRoute.AudioQuran) }
                        )
                    }

                    composable<AppRoute.Reader> { entry ->
                        val route: AppRoute.Reader = entry.toRoute()
                        val surah by appViewModel.observeSurah(route.surahNumber)
                            .collectAsStateWithLifecycle(initialValue = null)
                        val ayahs by appViewModel.observeAyahs(route.surahNumber)
                            .collectAsStateWithLifecycle(initialValue = emptyList())

                        ReaderScreen(
                            surah = surah,
                            ayahs = ayahs,
                            targetAyah = route.targetAyah,
                            settings = settings,
                            strings = strings,
                            bookmarkedGlobals = bookmarkedGlobals,
                            downloadedCount = downloadedCounts[route.surahNumber] ?: 0,
                            audioState = audioState,
                            onlineTafsirState = onlineTafsirState,
                            onBack = { navController.popBackStack() },
                            onPlaySurah = { s, list, idx ->
                                ensurePlaybackNotificationRequested()
                                appViewModel.playSurah(s, list, idx)
                            },
                            onDownloadSurah = { s -> appViewModel.downloadSurahAudio(s) },
                            onCancelDownload = { appViewModel.cancelSurahDownload() },
                            onDeleteSurahAudio = { sNum -> appViewModel.deleteSurahAudio(sNum) },
                            onToggleBookmark = { ayah -> appViewModel.toggleBookmark(ayah) },
                            onSaveNote = { ayah, title, body ->
                                appViewModel.saveNote(ayah, 0L, title, body)
                            },
                            onMarkLastRead = { ayah ->
                                appViewModel.markLastRead(ayah.surahNumber, ayah.numberInSurah, ayah.globalNumber)
                            },
                            onResetTafsir = { appViewModel.resetOnlineTafsir() },
                            onLoadOnlineTafsir = { s, a -> appViewModel.loadOnlineIbnKathir(s, a) },
                            onArabicSizeChange = { appViewModel.setArabicFontSize(it) },
                            onTranslationSizeChange = { appViewModel.setTranslationFontSize(it) },
                            onToggleSomali = { appViewModel.setShowSomali(it) },
                            onToggleEnglish = { appViewModel.setShowEnglish(it) },
                            onToggleTajweed = { appViewModel.setShowTajweed(it) },
                            onReadingThemeChange = { appViewModel.setReadingTheme(it) },
                            onNavigateSurah = { targetSurah ->
                                navController.navigate(AppRoute.Reader(surahNumber = targetSurah, targetAyah = 1)) {
                                    popUpTo<AppRoute.Reader> { inclusive = true }
                                }
                            },
                            onOpenFullTafsir = { s, a ->
                                openTafsirReader(settings.lastTafsirSourceId, s, a)
                            }
                        )
                    }

                    composable<AppRoute.TafsirLibrary> {
                        TafsirLibraryScreen(
                            settings = settings,
                            strings = strings,
                            surahs = surahs,
                            cachedIbnKathirCount = cachedIbnKathirCount,
                            cachedIbnKathirSurahs = cachedIbnKathirSurahs,
                            downloadingTafsirSurah = downloadingTafsirSurah,
                            tafsirDownloadError = tafsirDownloadError,
                            onClearTafsirDownloadError = { appViewModel.clearTafsirDownloadError() },
                            onDownloadSurahTafsir = { sNum -> appViewModel.downloadSurahIbnKathir(sNum) },
                            onDeleteCachedSurahTafsir = { sNum -> appViewModel.deleteCachedIbnKathirSurah(sNum) },
                            onOpenTafsirReader = { src, s, a -> openTafsirReader(src, s, a) },
                            onOpenTafsirSearch = { navController.navigate(AppRoute.TafsirSearch) }
                        )
                    }

                    composable<AppRoute.TafsirReader> { entry ->
                        val route: AppRoute.TafsirReader = entry.toRoute()
                        val surah by appViewModel.observeSurah(route.surahNumber)
                            .collectAsStateWithLifecycle(initialValue = null)
                        val ayahs by appViewModel.observeAyahs(route.surahNumber)
                            .collectAsStateWithLifecycle(initialValue = emptyList())

                        TafsirReaderScreen(
                            sourceId = route.sourceId,
                            surah = surah,
                            surahs = surahs,
                            ayahs = ayahs,
                            initialAyahNumber = route.ayahNumber,
                            settings = settings,
                            strings = strings,
                            bookmarkedGlobals = bookmarkedGlobals,
                            cachedIbnKathirSurahs = cachedIbnKathirSurahs,
                            onlineTafsirState = onlineTafsirState,
                            downloadingTafsirSurah = downloadingTafsirSurah,
                            onBack = { navController.popBackStack() },
                            onSelectSurahAyah = { src, sNum, aNum ->
                                navController.navigate(AppRoute.TafsirReader(src, sNum, aNum)) {
                                    popUpTo<AppRoute.TafsirReader> { inclusive = true }
                                }
                            },
                            onLoadOnlineTafsir = { s, a -> appViewModel.loadOnlineIbnKathir(s, a) },
                            onResetOnlineTafsir = { appViewModel.resetOnlineTafsir() },
                            onDownloadSurahTafsir = { sNum -> appViewModel.downloadSurahIbnKathir(sNum) },
                            onToggleBookmark = { ayah -> appViewModel.toggleBookmark(ayah) },
                            onMarkTafsirProgress = { src, s, a -> appViewModel.markTafsirProgress(src, s, a) },
                            onTranslationSizeChange = { appViewModel.setTranslationFontSize(it) },
                            onOpenAyahInQuran = { s, a -> openReader(s, a) }
                        )
                    }

                    composable<AppRoute.TafsirSearch> {
                        TafsirSearchScreen(
                            query = tafsirSearchQuery,
                            results = tafsirSearchResults,
                            isSearching = isSearchingTafsir,
                            strings = strings,
                            onQueryChange = { appViewModel.updateTafsirSearchQuery(it) },
                            onOpenTafsirResult = { src, s, a -> openTafsirReader(src, s, a) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.AudioQuran> {
                        AudioQuranScreen(
                            surahs = surahs,
                            settings = settings,
                            strings = strings,
                            audioState = audioState,
                            downloadedCounts = downloadedCounts,
                            onBack = { navController.popBackStack() },
                            onReciterChange = { appViewModel.switchReciterAndReloadIfActive(it) },
                            onPlaySurahNumber = { sNum ->
                                ensurePlaybackNotificationRequested()
                                appViewModel.playSurahByNumber(sNum)
                            },
                            onTogglePlayPause = { appViewModel.togglePlayPause() },
                            onExpandFullPlayer = { showFullAudioPlayer = true },
                            onDownloadSurah = { surah -> appViewModel.downloadSurahAudio(surah) },
                            onCancelDownload = { appViewModel.cancelSurahDownload() },
                            onDeleteSurahAudio = { sNum -> appViewModel.deleteSurahAudio(sNum) },
                            onOpenReader = { s, a -> openReader(s, a) }
                        )
                    }

                    composable<AppRoute.Search> {
                        SearchScreen(
                            query = searchQuery,
                            results = searchResults,
                            isSearching = isSearching,
                            strings = strings,
                            onQueryChange = { appViewModel.updateSearchQuery(it) },
                            onOpenReader = { s, a -> openReader(s, a) },
                            onBack = { navController.popBackStack() },
                            onOpenTafsirSearch = { navController.navigate(AppRoute.TafsirSearch) }
                        )
                    }

                    composable<AppRoute.Study> { entry ->
                        val route: AppRoute.Study = entry.toRoute()
                        StudyHubScreen(
                            settings = settings,
                            strings = strings,
                            surahs = surahs,
                            bookmarks = bookmarks,
                            notes = notes,
                            readingPlans = readingPlans,
                            downloadedCounts = downloadedCounts,
                            onOpenReader = { s, a -> openReader(s, a) },
                            onRemoveBookmark = { g, _, _ -> appViewModel.removeBookmark(g) },
                            onSaveEditedNote = { item, title, body ->
                                appViewModel.updateNote(
                                    noteId = item.note.id,
                                    globalAyahNumber = item.note.globalAyahNumber,
                                    surahNumber = item.note.surahNumber,
                                    ayahNumber = item.note.ayahNumber,
                                    title = title,
                                    body = body
                                )
                            },
                            onDeleteNote = { appViewModel.deleteNote(it) },
                            onCreatePlan = { title, days -> appViewModel.createReadingPlan(title, days) },
                            onDeletePlan = { appViewModel.deletePlan(it) },
                            onResetKhatam = { appViewModel.resetKhatam() },
                            onDeleteOfflineSurah = { appViewModel.deleteSurahAudio(it) },
                            initialTab = route.initialTab,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.Tools> { entry ->
                        val route: AppRoute.Tools = entry.toRoute()
                        ToolsScreen(
                            initialTab = route.initialTab,
                            settings = settings,
                            strings = strings,
                            adhkarList = adhkarList,
                            adhkarCounters = adhkarCounters,
                            quranicDuas = quranicDuas,
                            deviceAzimuth = deviceAzimuth,
                            hasCompassSensor = hasCompassSensor,
                            locationFeedback = locationFeedback,
                            onSelectCity = { toolsViewModel.selectManualCity(it, strings) },
                            onSelectMethod = { toolsViewModel.setCalculationMethod(it) },
                            onSelectTimezone = { toolsViewModel.setTimezone(it) },
                            onRequestDeviceLocation = { toolsViewModel.applyDeviceCoarseLocation(strings) },
                            onLocationDenied = { toolsViewModel.setLocationDeniedMessage(it) },
                            onStartCompass = { toolsViewModel.startCompass() },
                            onStopCompass = { toolsViewModel.stopCompass() },
                            onIncrementDhikr = { o, max -> toolsViewModel.incrementDhikrCounter(o, max) },
                            onOpenReader = { s, a -> openReader(s, a) },
                            compassAccuracy = compassAccuracy,
                            onSelectAsrMadhhab = { toolsViewModel.setAsrMadhhab(it) },
                            onTogglePrayerNotifications = { toolsViewModel.setPrayerNotificationsEnabled(it) },
                            isAdhanPlaying = isAdhanPlaying,
                            adhanFeedback = adhanFeedback,
                            onStopAdhan = { toolsViewModel.stopAdhanPlayback() },
                            onToggleFavoriteAdhkar = { toolsViewModel.toggleFavoriteAdhkar(it) },
                            onIncrementTasbih = { toolsViewModel.incrementTasbih() },
                            onResetTasbih = { toolsViewModel.resetTasbih() },
                            onSelectTasbihTarget = { toolsViewModel.setTasbihTarget(it) },
                            onSelectTasbihLabel = { toolsViewModel.setTasbihLabel(it) },
                            onToggleTasbihHaptic = { toolsViewModel.setTasbihHaptic(it) },
                            locationStatus = locationStatus,
                            onSearchWorldCities = { query -> toolsViewModel.searchWorldCitiesOnline(query) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.More> {
                        MoreScreen(
                            strings = strings,
                            onOpenAudioQuran = { navController.navigate(AppRoute.AudioQuran) },
                            onOpenTafsirLibrary = { navigateTop(AppRoute.TafsirLibrary) },
                            onOpenTafsirSearch = { navController.navigate(AppRoute.TafsirSearch) },
                            onOpenSearch = { navController.navigate(AppRoute.Search) },
                            onOpenToolsTab = { tab -> navController.navigate(AppRoute.Tools(initialTab = tab)) },
                            onOpenStudyTab = { tab -> navController.navigate(AppRoute.Study(initialTab = tab)) },
                            onOpenDownloadManager = { navController.navigate(AppRoute.DownloadManager) },
                            onOpenNotifications = { navController.navigate(AppRoute.Notifications) },
                            onOpenLanguage = { navController.navigate(AppRoute.Language) },
                            onOpenSettings = { navController.navigate(AppRoute.Settings) },
                            onOpenAbout = { navController.navigate(AppRoute.About) }
                        )
                    }

                    composable<AppRoute.Profile> {
                        ProfileScreen(
                            settings = settings,
                            strings = strings,
                            bookmarksCount = bookmarks.size,
                            notesCount = notes.size,
                            cachedTafsirCount = cachedIbnKathirCount,
                            onOpenAuth = { navController.navigate(AppRoute.Auth) },
                            onSignOut = { appViewModel.signOutLocalProfile() },
                            onOpenStudyTab = { tab -> navController.navigate(AppRoute.Study(initialTab = tab)) },
                            onOpenSettings = { navController.navigate(AppRoute.Settings) },
                            onOpenDownloadManager = { navController.navigate(AppRoute.DownloadManager) },
                            onExportBackup = { exportLauncher.launch("muslim1_backup.json") },
                            onImportBackup = { importLauncher.launch(arrayOf("application/json", "text/plain")) }
                        )
                    }

                    composable<AppRoute.Auth> {
                        AuthScreen(
                            settings = settings,
                            strings = strings,
                            onSaveProfile = { name, email -> appViewModel.saveLocalProfile(name, email) },
                            onSignOut = { appViewModel.signOutLocalProfile() },
                            onImportBackup = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.Settings> {
                        SettingsScreen(
                            settings = settings,
                            strings = strings,
                            manifest = manifest,
                            onLanguageChange = { appViewModel.setLanguage(it) },
                            onThemeChange = { appViewModel.setThemeMode(it) },
                            onArabicSizeChange = { appViewModel.setArabicFontSize(it) },
                            onTranslationSizeChange = { appViewModel.setTranslationFontSize(it) },
                            onToggleSomali = { appViewModel.setShowSomali(it) },
                            onToggleEnglish = { appViewModel.setShowEnglish(it) },
                            onToggleTajweed = { appViewModel.setShowTajweed(it) },
                            onReciterChange = { appViewModel.setReciter(it) },
                            onReadingThemeChange = { appViewModel.setReadingTheme(it) },
                            onDailyGoalChange = { appViewModel.setDailyAyahGoal(it) },
                            onPlaybackSpeedChange = { appViewModel.setPlaybackSpeed(it) },
                            onExportBackup = { exportLauncher.launch("muslim1_backup.json") },
                            onImportBackup = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                            backupFeedback = backupFeedback,
                            onOpenLocationSettings = {
                                navController.navigate(AppRoute.Tools(initialTab = 0)) {
                                    launchSingleTop = true
                                }
                            },
                            onBack = { navController.popBackStack() },
                            onOpenLanguage = { navController.navigate(AppRoute.Language) },
                            onOpenDownloadManager = { navController.navigate(AppRoute.DownloadManager) },
                            onOpenNotifications = { navController.navigate(AppRoute.Notifications) },
                            onOpenAbout = { navController.navigate(AppRoute.About) }
                        )
                    }

                    composable<AppRoute.Language> {
                        LanguageSelectionScreen(
                            selectedLanguage = settings.language,
                            strings = strings,
                            onSelectLanguage = { appViewModel.setLanguage(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.DownloadManager> {
                        DownloadManagerScreen(
                            surahs = surahs,
                            downloadedAudioCounts = downloadedCounts,
                            audioState = audioState,
                            cachedTafsirSurahs = cachedIbnKathirSurahs,
                            cachedTafsirAyahCount = cachedIbnKathirCount,
                            downloadingTafsirSurah = downloadingTafsirSurah,
                            strings = strings,
                            onDownloadAudioSurah = { surah -> appViewModel.downloadSurahAudio(surah) },
                            onCancelAudioDownload = { appViewModel.cancelSurahDownload() },
                            onDeleteAudioSurah = { sNum -> appViewModel.deleteSurahAudio(sNum) },
                            onDownloadTafsirSurah = { sNum -> appViewModel.downloadSurahIbnKathir(sNum) },
                            onDeleteTafsirSurah = { sNum -> appViewModel.deleteCachedIbnKathirSurah(sNum) },
                            onClearAllTafsirCache = { appViewModel.deleteAllCachedIbnKathir() },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.Notifications> {
                        NotificationsScreen(
                            settings = settings,
                            strings = strings,
                            onTogglePrayerNotifications = { toolsViewModel.setPrayerNotificationsEnabled(it) },
                            onToggleDailyReminder = { appViewModel.setDailyReminderEnabled(it) },
                            onOpenPrayerSettings = { navController.navigate(AppRoute.Tools(initialTab = 0)) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable<AppRoute.About> {
                        AboutScreen(
                            manifest = manifest,
                            strings = strings,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    if (showFullAudioPlayer && audioState.isActive) {
        val currentSurah = surahs.firstOrNull { it.number == audioState.currentSurahNumber }
        FullAudioPlayerSheet(
            audioState = audioState,
            surah = currentSurah,
            downloadedCount = downloadedCounts[audioState.currentSurahNumber] ?: 0,
            strings = strings,
            onTogglePlayPause = { appViewModel.togglePlayPause() },
            onPrevious = { appViewModel.previousAyah() },
            onNext = { appViewModel.nextAyah() },
            onSeek = { appViewModel.seekTo(it) },
            onCycleRepeat = { appViewModel.cycleRepeatMode() },
            onSpeedChange = { appViewModel.setPlaybackSpeed(it) },
            onReciterChange = { appViewModel.switchReciterAndReloadIfActive(it) },
            onDownloadSurah = { s -> appViewModel.downloadSurahAudio(s) },
            onCancelDownload = { appViewModel.cancelSurahDownload() },
            onOpenReader = { s, a -> openReader(s, a) },
            onDismiss = { showFullAudioPlayer = false }
        )
    }
}
