package com.nuur.muslim.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.nuur.muslim.audio.PlaybackUiState
import com.nuur.muslim.data.local.DataManifest
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.localization.AppLanguage
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.IslamicStarEmblem
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1PrimaryButton
import com.nuur.muslim.ui.components.Muslim1SecondaryButton
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.CinzelFontFamily
import com.nuur.muslim.ui.theme.NuurRadius

@Composable
fun LanguageSelectionScreen(
    selectedLanguage: AppLanguage,
    strings: AppStrings,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: () -> Unit
) {
    val descriptions = mapOf(
        AppLanguage.SOMALI to "Tarjumaadda Soomaaliga (Cabduh) & Qaabka App-ka",
        AppLanguage.ARABIC to "واجهة عربية كاملة من اليمين إلى اليسار (RTL)",
        AppLanguage.ENGLISH to "Full English interface with Saheeh International translation"
    )

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.languageSelectionTitle,
                subtitle = strings.languageLabel,
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(AppLanguage.entries, key = { it.code }) { lang ->
                    val isSelected = selectedLanguage == lang
                    Muslim1Card(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        else MaterialTheme.colorScheme.surface,
                        borderColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f),
                        modifier = Modifier.testTag("language_option_${lang.code}"),
                        onClick = { onSelectLanguage(lang) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = lang.nativeName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = descriptions[lang].orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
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
fun DownloadManagerScreen(
    surahs: List<SurahEntity>,
    downloadedAudioCounts: Map<Int, Int>,
    audioState: PlaybackUiState,
    cachedTafsirSurahs: Set<Int>,
    cachedTafsirAyahCount: Int,
    downloadingTafsirSurah: Int?,
    strings: AppStrings,
    onDownloadAudioSurah: (SurahEntity) -> Unit,
    onCancelAudioDownload: () -> Unit,
    onDeleteAudioSurah: (Int) -> Unit,
    onDownloadTafsirSurah: (Int) -> Unit,
    onDeleteTafsirSurah: (Int) -> Unit,
    onClearAllTafsirCache: () -> Unit,
    onBack: () -> Unit
) {
    var tab by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.downloadManagerTitle,
                subtitle = strings.offlineTab,
                onBack = onBack
            )

            TabRow(selectedTabIndex = tab) {
                Tab(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    text = { Text(strings.audioQuranTitle, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
                Tab(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    text = { Text(strings.tafsirPromoTitle, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (tab == 0) {
                    val offlineAudioSurahs = downloadedAudioCounts.count { (sNum, cnt) ->
                        val total = surahs.firstOrNull { it.number == sNum }?.ayahCount ?: Int.MAX_VALUE
                        cnt >= total
                    }
                    item {
                        Muslim1Card {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(Icons.Default.Headphones, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Text(strings.audioQuranTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                }
                                Muslim1Badge(text = "$offlineAudioSurahs / 114")
                            }
                        }
                    }

                    items(surahs, key = { it.number }) { surah ->
                        val dl = downloadedAudioCounts[surah.number] ?: 0
                        val complete = dl >= surah.ayahCount
                        val downloading = audioState.downloadingSurahNumber == surah.number
                        Muslim1Card(contentPadding = PaddingValues(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                IslamicNumberMedallion(number = surah.number, size = 36.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(surah.englishName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = "$dl / ${surah.ayahCount} ${strings.ayahsWord}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (downloading) {
                                    IconButton(onClick = onCancelAudioDownload, modifier = Modifier.size(48.dp)) {
                                        CircularProgressIndicator(
                                            progress = { audioState.downloadProgress.coerceIn(0f, 1f) },
                                            modifier = Modifier.size(22.dp),
                                            strokeWidth = 2.dp
                                        )
                                    }
                                } else if (complete) {
                                    IconButton(onClick = { onDeleteAudioSurah(surah.number) }, modifier = Modifier.size(48.dp)) {
                                        Icon(Icons.Default.DeleteOutline, contentDescription = strings.deleteOfflineAudio, tint = MaterialTheme.colorScheme.error)
                                    }
                                } else {
                                    IconButton(onClick = { onDownloadAudioSurah(surah) }, modifier = Modifier.size(48.dp)) {
                                        Icon(Icons.Default.Download, contentDescription = strings.downloadSurahAudio, tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    item {
                        Muslim1Card {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(strings.tafsirPromoTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = "$cachedTafsirAyahCount / 6,236 ${strings.ayahsWord} (${cachedTafsirSurahs.size} ${strings.surahsTitle})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (cachedTafsirAyahCount > 0) {
                                    Muslim1SecondaryButton(text = strings.delete, onClick = onClearAllTafsirCache)
                                }
                            }
                        }
                    }

                    items(surahs, key = { it.number }) { surah ->
                        val cached = surah.number in cachedTafsirSurahs
                        val downloading = downloadingTafsirSurah == surah.number
                        Muslim1Card(contentPadding = PaddingValues(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                IslamicNumberMedallion(number = surah.number, size = 36.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(surah.englishName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = if (cached) strings.tafsirCachedBadge else "${surah.ayahCount} ${strings.ayahsWord}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (cached) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (downloading) {
                                    CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                                } else if (cached) {
                                    IconButton(onClick = { onDeleteTafsirSurah(surah.number) }, modifier = Modifier.size(48.dp)) {
                                        Icon(Icons.Default.DeleteOutline, contentDescription = strings.delete, tint = MaterialTheme.colorScheme.error)
                                    }
                                } else {
                                    IconButton(
                                        onClick = { onDownloadTafsirSurah(surah.number) },
                                        enabled = downloadingTafsirSurah == null,
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Icon(Icons.Default.Download, contentDescription = strings.downloadSurahTafsir, tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NotificationsScreen(
    settings: UserSettings,
    strings: AppStrings,
    onTogglePrayerNotifications: (Boolean) -> Unit,
    onToggleDailyReminder: (Boolean) -> Unit,
    onOpenPrayerSettings: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onTogglePrayerNotifications(true)
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.notificationsTitle,
                subtitle = strings.brandName,
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Muslim1Card {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(strings.prayerRemindersLabel, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    text = strings.prayerRemindersDesc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = settings.prayerNotificationsEnabled,
                                onCheckedChange = { enable ->
                                    if (!enable) {
                                        onTogglePrayerNotifications(false)
                                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        val granted = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (granted) onTogglePrayerNotifications(true)
                                        else permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onTogglePrayerNotifications(true)
                                    }
                                },
                                modifier = Modifier.testTag("notifications_prayer_switch")
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Muslim1SecondaryButton(
                            text = "${strings.prayerTimesTitle} & ${strings.locationSectionTitle}",
                            onClick = onOpenPrayerSettings
                        )
                    }
                }

                item {
                    Muslim1Card {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Default.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(strings.dailyReminderLabel, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(
                                    text = strings.dailyReminderDesc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = settings.dailyReminderEnabled,
                                onCheckedChange = onToggleDailyReminder,
                                modifier = Modifier.testTag("notifications_daily_switch")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(
    manifest: DataManifest?,
    strings: AppStrings,
    onBack: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.aboutTitle,
                subtitle = strings.brandTagline,
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Muslim1Card(borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            IslamicStarEmblem(size = 38.dp, tint = MaterialTheme.colorScheme.primary)
                            Column {
                                Text(
                                    text = strings.brandName,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontFamily = CinzelFontFamily,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${strings.appTitle} • ${strings.dataVerifiedBadge}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = strings.aboutMission,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                item {
                    Muslim1Card {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(strings.dataSourcesTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        if (manifest != null) {
                            Text(
                                text = "Bundle SHA-256: ${manifest.quranBundleUncompressedSha256}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            manifest.editions.forEach { (k, v) ->
                                Text("• $k: $v", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Text("• Tafsir Al-Muyassar (Arabic): King Fahd Complex (Bundled Offline)", style = MaterialTheme.typography.bodySmall)
                        Text("• Tafsir Ibn Kathir (English Abridged): Quran.com API v4 (ID 169)", style = MaterialTheme.typography.bodySmall)
                        Text("• Qur'an Audio Recitations: Islamic Network CDN (https://cdn.islamic.network)", style = MaterialTheme.typography.bodySmall)
                        Text("• Adhkar Dataset: MIT-licensed Seen-Arabic collection (34 verified entries)", style = MaterialTheme.typography.bodySmall)
                    }
                }

                item {
                    Muslim1Card {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(strings.privacyPolicyTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = strings.privacyPolicyCommitment,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.privacyPolicyBody,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
