package com.nuur.muslim.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.NuurRadius

private data class MoreFeatureEntry(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tag: String,
    val onClick: () -> Unit
)

@Composable
fun MoreScreen(
    strings: AppStrings,
    onOpenAudioQuran: () -> Unit,
    onOpenTafsirLibrary: () -> Unit,
    onOpenTafsirSearch: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenToolsTab: (Int) -> Unit,
    onOpenStudyTab: (Int) -> Unit,
    onOpenDownloadManager: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val entries = listOf(
        MoreFeatureEntry(strings.audioQuranTitle, strings.audioQuranSubtitle, Icons.Default.Headphones, "more_audio", onOpenAudioQuran),
        MoreFeatureEntry(strings.tafsirLibraryTitle, strings.tafsirLibrarySubtitle, Icons.AutoMirrored.Filled.MenuBook, "more_tafsir", onOpenTafsirLibrary),
        MoreFeatureEntry(strings.tafsirSearchTitle, strings.tafsirSearchHint, Icons.Default.AutoStories, "more_tafsir_search", onOpenTafsirSearch),
        MoreFeatureEntry(strings.navSearch, strings.searchHint, Icons.Default.Search, "more_search", onOpenSearch),
        MoreFeatureEntry(strings.prayerTimesTitle, strings.prayerTimesTileSubtitle, Icons.Default.AccessTime, "more_prayer", { onOpenToolsTab(0) }),
        MoreFeatureEntry(strings.qiblaDirectionTitle, strings.qiblaDirectionSubtitle, Icons.Default.Explore, "more_qibla", { onOpenToolsTab(1) }),
        MoreFeatureEntry(strings.adhkarTitle, strings.adhkarAndDuaSubtitle, Icons.Default.VolunteerActivism, "more_adhkar", { onOpenToolsTab(2) }),
        MoreFeatureEntry(strings.tasbihTitle, strings.tasbihTapPrompt, Icons.Default.TouchApp, "more_tasbih", { onOpenToolsTab(3) }),
        MoreFeatureEntry(strings.bookmarksTab, strings.bookmarksTab, Icons.Default.Bookmark, "more_bookmarks", { onOpenStudyTab(0) }),
        MoreFeatureEntry(strings.notesTab, strings.notesTab, Icons.Default.EditNote, "more_notes", { onOpenStudyTab(1) }),
        MoreFeatureEntry(strings.readingPlanTitle, strings.readingPlanTileSubtitle, Icons.Default.CalendarMonth, "more_plans", { onOpenStudyTab(2) }),
        MoreFeatureEntry(strings.downloadManagerTitle, strings.offlineTab, Icons.Default.Download, "more_downloads", onOpenDownloadManager),
        MoreFeatureEntry(strings.notificationsTitle, strings.prayerRemindersLabel, Icons.Default.Notifications, "more_notifications", onOpenNotifications),
        MoreFeatureEntry(strings.languageSelectionTitle, strings.languageLabel, Icons.Default.Language, "more_language", onOpenLanguage),
        MoreFeatureEntry(strings.settingsTitle, strings.settingsSubtitle, Icons.Default.Settings, "more_settings", onOpenSettings),
        MoreFeatureEntry(strings.aboutTitle, strings.brandTagline, Icons.Default.Info, "more_about", onOpenAbout)
    )

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.moreHubTitle,
                subtitle = strings.brandName
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("more_lazy_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(entries, key = { it.tag }) { entry ->
                    Muslim1Card(
                        contentPadding = PaddingValues(14.dp),
                        modifier = Modifier.testTag(entry.tag),
                        onClick = entry.onClick
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(NuurRadius.md),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(42.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = entry.icon,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = entry.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = entry.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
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
