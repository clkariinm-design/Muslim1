package com.nuur.muslim.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuur.muslim.data.local.ReadingPlanEntity
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.domain.PrayerTimesCalculator
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1CreamPillButton
import com.nuur.muslim.ui.components.Muslim1FeatureTile
import com.nuur.muslim.ui.components.Muslim1HeroArchBackdrop
import com.nuur.muslim.ui.components.Muslim1SectionHeader
import com.nuur.muslim.ui.components.OrnateQuranRihalIllustration
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.CinzelFontFamily
import com.nuur.muslim.ui.theme.GoldLight
import com.nuur.muslim.ui.theme.GoldPrimary
import com.nuur.muslim.ui.theme.IvoryText
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurRadius
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    settings: UserSettings,
    strings: AppStrings,
    surahs: List<SurahEntity>,
    readingPlans: List<ReadingPlanEntity>,
    onOpenReader: (Int, Int) -> Unit,
    onBrowseSurahs: () -> Unit,
    onOpenToolsTab: (Int) -> Unit,
    onOpenStudy: () -> Unit,
    onOpenTafsir: () -> Unit = {},
    onOpenTafsirReader: (String, Int, Int) -> Unit = { _, _, _ -> },
    onOpenAudioQuran: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    onOpenNotifications: () -> Unit = {},
    onOpenMore: () -> Unit = {}
) {
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            nowMillis = System.currentTimeMillis()
        }
    }

    val lastSurah = remember(surahs, settings.lastReadSurah) {
        surahs.firstOrNull { it.number == settings.lastReadSurah }
    }
    val hijri = remember(settings.timezoneId) {
        PrayerTimesCalculator.currentHijriDate(settings.timezoneId)
    }

    val prayerTimes = remember(
        settings.customLatitude,
        settings.customLongitude,
        settings.timezoneId,
        settings.calculationMethod,
        settings.asrMadhhab
    ) {
        PrayerTimesCalculator.calculatePrayerTimes(
            latitude = settings.customLatitude,
            longitude = settings.customLongitude,
            timezoneId = settings.timezoneId,
            method = settings.calculationMethod,
            asrMadhhab = settings.asrMadhhab
        )
    }

    val countdown = remember(
        settings.customLatitude,
        settings.customLongitude,
        settings.timezoneId,
        settings.calculationMethod,
        settings.asrMadhhab,
        nowMillis
    ) {
        PrayerTimesCalculator.calculateNextPrayerCountdown(
            latitude = settings.customLatitude,
            longitude = settings.customLongitude,
            timezoneId = settings.timezoneId,
            method = settings.calculationMethod,
            asrMadhhab = settings.asrMadhhab,
            epochMillis = nowMillis
        )
    }

    val nextPrayerLabel = when (countdown.prayerIndex) {
        0 -> strings.fajrLabel.substringBefore(" (")
        1 -> strings.sunriseLabel.substringBefore(" (")
        2 -> strings.dhuhrLabel.substringBefore(" (")
        3 -> strings.asrLabel.substringBefore(" (")
        4 -> strings.maghribLabel.substringBefore(" (")
        else -> strings.ishaLabel.substringBefore(" (")
    }

    val cityLabel = settings.activeLocationDisplayName()
    val featuredSurahs = remember(surahs) {
        val ids = setOf(1, 2, 18, 36, 55, 67)
        surahs.filter { it.number in ids }
    }

    val pagerState = rememberPagerState(pageCount = { 3 })

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
                .testTag("home_lazy_list"),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 1. Emerald Mosque Arch Hero with Muslim1 Branding, Search/Settings/Notifications & Qur'an Rihal
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(264.dp)
                            .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                    ) {
                        Muslim1HeroArchBackdrop(modifier = Modifier.fillMaxSize())

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Top Branding Row + Search / Notifications / Settings Circle Icons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = strings.brandName,
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontFamily = CinzelFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            color = IvoryText
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(NuurRadius.pill),
                                            color = IvoryText.copy(alpha = 0.14f),
                                            border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.45f))
                                        ) {
                                            Text(
                                                text = strings.appTitle,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = GoldLight,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "${strings.brandTagline} • ${hijri.day} ${hijri.monthNameLatin}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = IvoryText.copy(alpha = 0.85f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    HeroActionCircleButton(
                                        icon = Icons.Default.Search,
                                        contentDescription = strings.navSearch,
                                        tag = "home_search_button",
                                        onClick = onOpenSearch
                                    )
                                    HeroActionCircleButton(
                                        icon = Icons.Default.Notifications,
                                        contentDescription = strings.notificationsTitle,
                                        tag = "home_notifications_button",
                                        onClick = onOpenNotifications
                                    )
                                    HeroActionCircleButton(
                                        icon = Icons.Default.Settings,
                                        contentDescription = strings.navSettings,
                                        tag = "home_settings_button",
                                        onClick = onOpenSettings
                                    )
                                }
                            }

                            // Hero Swipeable Pager (Slide 0: Holy Qur'an + Read Qur'an CTA)
                            HorizontalPager(
                                state = pagerState,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                            ) { page ->
                                when (page) {
                                    0 -> {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(top = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            OrnateQuranRihalIllustration(
                                                modifier = Modifier
                                                    .width(106.dp)
                                                    .height(118.dp)
                                            )
                                            Column(
                                                modifier = Modifier.weight(1f),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.Center
                                            ) {
                                                Text(
                                                    text = "القرآن الكريم",
                                                    fontFamily = AmiriFontFamily,
                                                    fontSize = 22.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = GoldLight,
                                                    textAlign = TextAlign.Center
                                                )
                                                Text(
                                                    text = "The Holy Qur’an",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontFamily = CinzelFontFamily,
                                                    fontWeight = FontWeight.Bold,
                                                    color = IvoryText,
                                                    textAlign = TextAlign.Center
                                                )
                                                Text(
                                                    text = strings.surahCountSummary,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = GoldLight.copy(alpha = 0.9f),
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                    textAlign = TextAlign.Center
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = "${strings.heroQuote} ${strings.heroQuoteRef}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = IvoryText.copy(alpha = 0.85f),
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                    textAlign = TextAlign.Center
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Muslim1CreamPillButton(
                                                    text = strings.readQuranCta,
                                                    leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                                    trailingIcon = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                                    onClick = { onOpenReader(settings.lastReadSurah, settings.lastReadAyah) },
                                                    modifier = Modifier.testTag("home_continue_reading_button")
                                                )
                                            }
                                        }
                                    }
                                    1 -> {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(horizontal = 8.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = strings.lastReadPrefix,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = GoldLight
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "${lastSurah?.englishName ?: "Al-Faatiha"} • ${settings.lastReadSurah}:${settings.lastReadAyah}",
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = IvoryText,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Muslim1CreamPillButton(
                                                text = strings.continueReading,
                                                leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                                onClick = { onOpenReader(settings.lastReadSurah, settings.lastReadAyah) }
                                            )
                                        }
                                    }
                                    else -> {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(horizontal = 8.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = strings.tafsirPromoTitle,
                                                style = MaterialTheme.typography.headlineSmall,
                                                fontFamily = CinzelFontFamily,
                                                color = GoldLight
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = strings.tafsirPromoDesc,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = IvoryText.copy(alpha = 0.9f),
                                                textAlign = TextAlign.Center
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Muslim1CreamPillButton(
                                                text = strings.readTafsirCta,
                                                leadingIcon = Icons.Default.AutoStories,
                                                onClick = onOpenTafsir
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Carousel Pager Dots
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(3) { idx ->
                            val selected = pagerState.currentPage == idx
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .size(if (selected) 8.dp else 7.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (selected) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outline
                                    )
                            )
                        }
                    }
                }
            }

            // 2. Live Next Prayer Countdown Banner (above-the-fold status bar)
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    HomeNextPrayerCountdownBanner(
                        nextPrayerName = nextPrayerLabel,
                        countdown = countdown,
                        cityLabel = cityLabel,
                        strings = strings,
                        onClick = { onOpenToolsTab(0) }
                    )
                }
            }

            // 3. Key Features 3x2 Pastel Grid (Matching Reference Mockup)
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Muslim1SectionHeader(
                        title = strings.keyFeaturesTitle,
                        actionLabel = strings.seeAll,
                        actionTestTag = "home_see_all_features_button",
                        onActionClick = onOpenMore
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Muslim1FeatureTile(
                            title = strings.tafsirLibraryTitle,
                            subtitle = strings.tafsirLibrarySubtitle,
                            icon = Icons.AutoMirrored.Filled.MenuBook,
                            tintIndex = 0,
                            tag = "feature_tafsir_tile",
                            onClick = onOpenTafsir,
                            modifier = Modifier.weight(1f)
                        )
                        Muslim1FeatureTile(
                            title = strings.audioQuranTitle,
                            subtitle = strings.audioQuranSubtitle,
                            icon = Icons.Default.Headphones,
                            tintIndex = 1,
                            tag = "feature_audio_tile",
                            onClick = onOpenAudioQuran,
                            modifier = Modifier.weight(1f)
                        )
                        Muslim1FeatureTile(
                            title = strings.prayerTimesTitle,
                            subtitle = strings.prayerTimesTileSubtitle,
                            icon = Icons.Default.AccessTime,
                            tintIndex = 2,
                            tag = "quick_prayer_tile",
                            onClick = { onOpenToolsTab(0) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Muslim1FeatureTile(
                            title = strings.qiblaDirectionTitle,
                            subtitle = strings.qiblaDirectionSubtitle,
                            icon = Icons.Default.Explore,
                            tintIndex = 3,
                            tag = "quick_qibla_tile",
                            onClick = { onOpenToolsTab(1) },
                            modifier = Modifier.weight(1f)
                        )
                        Muslim1FeatureTile(
                            title = strings.adhkarAndDuaTitle,
                            subtitle = strings.adhkarAndDuaSubtitle,
                            icon = Icons.Default.VolunteerActivism,
                            tintIndex = 4,
                            tag = "quick_adhkar_tile",
                            onClick = { onOpenToolsTab(2) },
                            modifier = Modifier.weight(1f)
                        )
                        Muslim1FeatureTile(
                            title = strings.readingPlanTitle,
                            subtitle = strings.readingPlanTileSubtitle,
                            icon = Icons.Default.CalendarMonth,
                            tintIndex = 5,
                            tag = "feature_reading_plan_tile",
                            onClick = onOpenStudy,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 4. Tafsir Ibn Kathir Promotional Card with Gold "Popular" Pill & Stacked Books
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    HomeTafsirPromoBanner(
                        strings = strings,
                        onReadTafsir = {
                            onOpenTafsirReader(
                                settings.lastTafsirSourceId,
                                settings.lastTafsirSurah,
                                settings.lastTafsirAyah
                            )
                        }
                    )
                }
            }

            // 5. Your Activity / Last Read Card
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Muslim1SectionHeader(
                        title = strings.yourActivityTitle,
                        actionLabel = strings.seeAll,
                        onActionClick = onOpenStudy
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    HomeLastActivityCard(
                        lastSurah = lastSurah,
                        settings = settings,
                        strings = strings,
                        onContinue = { onOpenReader(settings.lastReadSurah, settings.lastReadAyah) }
                    )
                }
            }

            // 6. Daily Worship Overview + Goal + Streak + Tasbih Shortcut
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    HomeDailyWorshipOverviewCard(
                        settings = settings,
                        strings = strings,
                        onOpenTasbih = { onOpenToolsTab(3) },
                        onOpenAdhkar = { onOpenToolsTab(2) }
                    )
                }
            }

            // 7. Daily Reminder Card
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    HomeDailyReminderBanner(
                        strings = strings,
                        onOpenNotifications = onOpenNotifications
                    )
                }
            }

            // 8. Prayer Snapshot Card
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    HomePrayerSnapshotCard(
                        cityLabel = cityLabel,
                        prayerTimes = prayerTimes,
                        strings = strings,
                        onClick = { onOpenToolsTab(0) }
                    )
                }
            }

            // 9. Khatam Progress Summary Card
            item {
                val readCount = settings.khatamAyahsRead.coerceIn(0, 6236)
                val progress = readCount.toFloat() / 6236f
                val activePlan = readingPlans.firstOrNull { it.isActive }
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Muslim1Card(
                        modifier = Modifier.testTag("home_khatam_card"),
                        onClick = onOpenStudy
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoStories,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = strings.khatamProgress,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "${(progress * 100).toInt()}%",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$readCount / 6,236 ${strings.ayahsReadLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (activePlan != null) {
                            val remaining = (6236 - readCount).coerceAtLeast(0)
                            val daily = (remaining / activePlan.targetDays.coerceAtLeast(1)).coerceAtLeast(1)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${activePlan.title} • ${strings.dailyTargetLabel}: $daily ${strings.ayahsWord}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // 10. Featured Surahs Horizontal Rail
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Muslim1SectionHeader(
                        title = strings.surahsTitle,
                        actionLabel = strings.browseAllSurahs,
                        actionTestTag = "home_all_surahs_button",
                        onActionClick = onBrowseSurahs
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(featuredSurahs, key = { it.number }) { surah ->
                            Muslim1Card(
                                modifier = Modifier.width(172.dp),
                                contentPadding = PaddingValues(14.dp),
                                onClick = { onOpenReader(surah.number, 1) }
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IslamicNumberMedallion(number = surah.number, size = 34.dp)
                                    Text(
                                        text = surah.arabicName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontFamily = AmiriFontFamily,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = surah.englishName,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${surah.ayahCount} ${strings.ayahsWord}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroActionCircleButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = CircleShape,
        color = Color(0x33FFFFFF),
        border = BorderStroke(1.dp, GoldLight.copy(alpha = 0.45f))
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(48.dp)
                .testTag(tag)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = IvoryText,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
