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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nuur.muslim.audio.PlaybackUiState
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.domain.RecitersCatalog
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1CreamPillButton
import com.nuur.muslim.ui.components.Muslim1SectionHeader
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.GoldLight
import com.nuur.muslim.ui.theme.GoldPrimary
import com.nuur.muslim.ui.theme.IvoryText
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurRadius

@Composable
fun AudioQuranScreen(
    surahs: List<SurahEntity>,
    settings: UserSettings,
    strings: AppStrings,
    audioState: PlaybackUiState,
    downloadedCounts: Map<Int, Int>,
    onBack: () -> Unit,
    onReciterChange: (String) -> Unit,
    onPlaySurahNumber: (Int) -> Unit,
    onTogglePlayPause: () -> Unit,
    onExpandFullPlayer: () -> Unit,
    onDownloadSurah: (SurahEntity) -> Unit,
    onCancelDownload: () -> Unit,
    onDeleteSurahAudio: (Int) -> Unit,
    onOpenReader: (Int, Int) -> Unit
) {
    var filterQuery by remember { mutableStateOf("") }
    var offlineOnly by remember { mutableStateOf(false) }

    val filteredSurahs = remember(surahs, filterQuery, offlineOnly, downloadedCounts) {
        val q = filterQuery.trim()
        surahs.filter { surah ->
            val matchesQuery = q.isEmpty() ||
                surah.number.toString() == q ||
                surah.englishName.contains(q, ignoreCase = true) ||
                surah.arabicName.contains(q)
            val isOffline = (downloadedCounts[surah.number] ?: 0) >= surah.ayahCount
            matchesQuery && (!offlineOnly || isOffline)
        }
    }

    val activeReciter = RecitersCatalog.findById(settings.selectedReciterId)
    val ext = LocalMuslimColors.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.audioQuranTitle,
                subtitle = activeReciter.englishName,
                onBack = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("audio_quran_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Emerald Audio Hero Banner
                item {
                    Surface(
                        shape = RoundedCornerShape(NuurRadius.xl),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(ext.heroTop, ext.heroMid, ext.heroBottom)
                                    )
                                )
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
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
                                        imageVector = Icons.Default.Headphones,
                                        contentDescription = null,
                                        tint = GoldLight
                                    )
                                    Text(
                                        text = if (audioState.isActive) strings.nowPlayingLabel else strings.audioQuranTitle,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = GoldLight,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Muslim1Badge(
                                    text = "${activeReciter.bitrate} kbps",
                                    containerColor = IvoryText.copy(alpha = 0.16f),
                                    contentColor = GoldLight
                                )
                            }

                            Text(
                                text = if (audioState.isActive) {
                                    "${audioState.currentSurahName} • ${audioState.currentSurahNumber}:${audioState.currentAyahNumber}"
                                } else {
                                    activeReciter.englishName
                                },
                                style = MaterialTheme.typography.headlineSmall,
                                color = IvoryText,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = activeReciter.arabicName,
                                fontFamily = AmiriFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                color = IvoryText.copy(alpha = 0.85f)
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (audioState.isActive) {
                                    Muslim1CreamPillButton(
                                        text = if (audioState.isPlaying) strings.pause else strings.playSurah,
                                        leadingIcon = if (audioState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        onClick = onTogglePlayPause
                                    )
                                    Muslim1CreamPillButton(
                                        text = strings.openFullPlayer,
                                        leadingIcon = Icons.Default.GraphicEq,
                                        onClick = onExpandFullPlayer
                                    )
                                } else {
                                    Muslim1CreamPillButton(
                                        text = "${strings.playSurah} 1",
                                        leadingIcon = Icons.Default.PlayArrow,
                                        onClick = { onPlaySurahNumber(1) }
                                    )
                                }
                            }
                        }
                    }
                }

                // Reciter Picker Rail
                item {
                    Muslim1SectionHeader(title = strings.reciterLabel)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(RecitersCatalog.reciters, key = { it.id }) { reciter ->
                            val selected = reciter.id == settings.selectedReciterId
                            Surface(
                                shape = RoundedCornerShape(NuurRadius.md),
                                color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                ),
                                modifier = Modifier
                                    .width(196.dp)
                                    .clip(RoundedCornerShape(NuurRadius.md))
                                    .clickable { onReciterChange(reciter.id) }
                                    .testTag("reciter_card_${reciter.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${reciter.bitrate} kbps",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (selected) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = reciter.englishName,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = reciter.arabicName,
                                        fontFamily = AmiriFontFamily,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                // Filter bar
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = filterQuery,
                            onValueChange = { filterQuery = it },
                            placeholder = { Text(strings.searchPlaceholder) },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            trailingIcon = {
                                if (filterQuery.isNotEmpty()) {
                                    IconButton(onClick = { filterQuery = "" }) {
                                        Icon(Icons.Default.Close, contentDescription = strings.close)
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(NuurRadius.md),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            androidx.compose.material3.FilterChip(
                                selected = !offlineOnly,
                                onClick = { offlineOnly = false },
                                label = { Text("${strings.filterAll} (114)") }
                            )
                            androidx.compose.material3.FilterChip(
                                selected = offlineOnly,
                                onClick = { offlineOnly = true },
                                label = { Text(strings.filterOffline) }
                            )
                        }
                    }
                }

                // Surah Audio List
                items(filteredSurahs, key = { it.number }) { surah ->
                    val dlCount = downloadedCounts[surah.number] ?: 0
                    val isComplete = dlCount >= surah.ayahCount
                    val isDownloading = audioState.downloadingSurahNumber == surah.number
                    val isPlayingThis = audioState.isActive && audioState.currentSurahNumber == surah.number

                    Muslim1Card(
                        contentPadding = PaddingValues(12.dp),
                        borderColor = if (isPlayingThis) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f),
                        onClick = { onPlaySurahNumber(surah.number) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            IslamicNumberMedallion(number = surah.number, size = 38.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = surah.englishName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${surah.arabicName} • ${surah.ayahCount} ${strings.ayahsWord}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            IconButton(
                                onClick = { onOpenReader(surah.number, 1) },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                    contentDescription = strings.readQuranCta,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            if (isDownloading) {
                                IconButton(
                                    onClick = onCancelDownload,
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    CircularProgressIndicator(
                                        progress = { audioState.downloadProgress.coerceIn(0f, 1f) },
                                        modifier = Modifier.size(22.dp),
                                        strokeWidth = 2.5.dp
                                    )
                                }
                            } else if (isComplete) {
                                IconButton(
                                    onClick = { onDeleteSurahAudio(surah.number) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CloudDone,
                                        contentDescription = strings.deleteOfflineAudio,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            } else {
                                IconButton(
                                    onClick = { onDownloadSurah(surah) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = strings.downloadSurahAudio,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            IconButton(
                                onClick = {
                                    if (isPlayingThis) onTogglePlayPause() else onPlaySurahNumber(surah.number)
                                },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlayingThis && audioState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = strings.playSurah,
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
