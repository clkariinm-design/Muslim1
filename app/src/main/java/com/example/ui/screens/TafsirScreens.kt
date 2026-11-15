package com.nuur.muslim.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.data.repository.QuranRepository
import com.nuur.muslim.data.repository.TafsirSearchHit
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1EmptyState
import com.nuur.muslim.ui.components.Muslim1ErrorState
import com.nuur.muslim.ui.components.Muslim1LoadingState
import com.nuur.muslim.ui.components.Muslim1PrimaryButton
import com.nuur.muslim.ui.components.Muslim1SecondaryButton
import com.nuur.muslim.ui.components.Muslim1SectionHeader
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.components.TafsirBooksIllustration
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.CinzelFontFamily
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurRadius

internal data class TafsirCollectionMeta(
    val sourceId: String,
    val title: String,
    val arabicTitle: String,
    val author: String,
    val languageLabel: String,
    val sourceOrigin: String,
    val summary: String,
    val isOfflineBundled: Boolean
)

internal fun verifiedTafsirCollections(strings: AppStrings): List<TafsirCollectionMeta> = listOf(
    TafsirCollectionMeta(
        sourceId = QuranRepository.SOURCE_IBN_KATHIR_EN,
        title = strings.tafsirPromoTitle,
        arabicTitle = "تفسير ابن كثير",
        author = "Imam Isma'il ibn 'Umar ibn Kathir (Abridged)",
        languageLabel = "English",
        sourceOrigin = "Quran.com API v4 (Resource 169)",
        summary = "Classical Qur'an-by-Qur'an, Hadith, and Sahabah exegesis abridged into clear English with per-Surah offline Room caching.",
        isOfflineBundled = false
    ),
    TafsirCollectionMeta(
        sourceId = QuranRepository.SOURCE_MUYASSAR_AR,
        title = "Tafsir Al-Muyassar",
        arabicTitle = "التفسير الميسر",
        author = "King Fahd Glorious Qur'an Printing Complex Scholars",
        languageLabel = "العربية • Arabic",
        sourceOrigin = "Bundled Verified Qur'an Asset (quran_bundle.bin)",
        summary = "Concise, authoritative classical Arabic commentary included 100% offline for all 6,236 ayahs.",
        isOfflineBundled = true
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TafsirLibraryScreen(
    settings: UserSettings,
    strings: AppStrings,
    surahs: List<SurahEntity>,
    cachedIbnKathirCount: Int,
    cachedIbnKathirSurahs: Set<Int>,
    downloadingTafsirSurah: Int?,
    tafsirDownloadError: String?,
    onClearTafsirDownloadError: () -> Unit,
    onDownloadSurahTafsir: (Int) -> Unit,
    onDeleteCachedSurahTafsir: (Int) -> Unit,
    onOpenTafsirReader: (String, Int, Int) -> Unit,
    onOpenTafsirSearch: () -> Unit,
    onBack: (() -> Unit)? = null
) {
    val collections = remember(strings) { verifiedTafsirCollections(strings) }
    var langFilter by remember { mutableIntStateOf(0) } // 0=All, 1=English, 2=Arabic
    var detailsMeta by remember { mutableStateOf<TafsirCollectionMeta?>(null) }
    var surahFilter by remember { mutableStateOf("") }

    val filteredCollections = remember(collections, langFilter) {
        when (langFilter) {
            1 -> collections.filter { it.sourceId == QuranRepository.SOURCE_IBN_KATHIR_EN }
            2 -> collections.filter { it.sourceId == QuranRepository.SOURCE_MUYASSAR_AR }
            else -> collections
        }
    }

    val filteredSurahs = remember(surahs, surahFilter) {
        val q = surahFilter.trim()
        if (q.isEmpty()) surahs.take(20)
        else surahs.filter {
            it.number.toString() == q ||
                it.englishName.contains(q, ignoreCase = true) ||
                it.arabicName.contains(q)
        }.take(30)
    }

    val lastTafsirSurahName = remember(surahs, settings.lastTafsirSurah) {
        surahs.firstOrNull { it.number == settings.lastTafsirSurah }?.englishName
            ?: "${strings.surahLabel} ${settings.lastTafsirSurah}"
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.tafsirLibraryTitle,
                subtitle = strings.tafsirLibrarySubtitle,
                onBack = onBack,
                actions = {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        IconButton(
                            onClick = onOpenTafsirSearch,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("tafsir_search_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = strings.tafsirSearchTitle,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("tafsir_library_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Hero & Continue Reading Tafsir Card
                item {
                    val ext = LocalMuslimColors.current
                    Muslim1Card(
                        containerColor = MaterialTheme.colorScheme.surface,
                        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Muslim1Badge(
                                    text = strings.popularBadge,
                                    containerColor = ext.goldBadgeBg,
                                    contentColor = ext.goldBadgeText
                                )
                                Text(
                                    text = strings.tafsirProgressLabel,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$lastTafsirSurahName • ${settings.lastTafsirSurah}:${settings.lastTafsirAyah}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                val progress = (settings.tafsirAyahsReadCount.coerceIn(0, 6236)) / 6236f
                                LinearProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(50))
                                )
                                Text(
                                    text = "${settings.tafsirAyahsReadCount} / 6,236 ${strings.ayahsReadLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TafsirBooksIllustration(modifier = Modifier.size(92.dp))
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Muslim1PrimaryButton(
                            text = "${strings.continueLabel}: ${settings.lastTafsirSurah}:${settings.lastTafsirAyah}",
                            leadingIcon = Icons.Default.AutoStories,
                            onClick = {
                                onOpenTafsirReader(
                                    settings.lastTafsirSourceId,
                                    settings.lastTafsirSurah,
                                    settings.lastTafsirAyah
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("tafsir_continue_button")
                        )
                    }
                }

                // Language Filters & Verified Source Notice
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(
                                0 to strings.filterAll,
                                1 to "English (Ibn Kathir)",
                                2 to "العربية (الميسر)"
                            ).forEach { (idx, label) ->
                                FilterChip(
                                    selected = langFilter == idx,
                                    onClick = { langFilter = idx },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("tafsir_lang_chip_$idx")
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(NuurRadius.md),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = strings.tafsirLicenseNotice,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Collections Cards
                items(filteredCollections, key = { it.sourceId }) { meta ->
                    val isIbnKathir = meta.sourceId == QuranRepository.SOURCE_IBN_KATHIR_EN
                    val statusText = if (meta.isOfflineBundled) {
                        "100% Offline • 6,236 ${strings.ayahsWord}"
                    } else {
                        "${strings.tafsirCachedBadge}: $cachedIbnKathirCount / 6,236 (${cachedIbnKathirSurahs.size} ${strings.surahsTitle})"
                    }

                    Muslim1Card(
                        modifier = Modifier.testTag("tafsir_collection_${meta.sourceId}"),
                        onClick = {
                            onOpenTafsirReader(
                                meta.sourceId,
                                settings.lastTafsirSurah,
                                settings.lastTafsirAyah
                            )
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = meta.arabicTitle,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 22.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = meta.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontFamily = CinzelFontFamily,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Muslim1Badge(
                                text = meta.languageLabel,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${strings.tafsirAuthorLabel}: ${meta.author}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = meta.summary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(NuurRadius.sm),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudDone,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = statusText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Muslim1PrimaryButton(
                                text = strings.readTafsirCta,
                                leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                onClick = {
                                    onOpenTafsirReader(
                                        meta.sourceId,
                                        if (isIbnKathir) settings.lastTafsirSurah else settings.lastReadSurah,
                                        if (isIbnKathir) settings.lastTafsirAyah else settings.lastReadAyah
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            )
                            Muslim1SecondaryButton(
                                text = strings.expandDetails,
                                leadingIcon = Icons.Default.Info,
                                onClick = { detailsMeta = meta }
                            )
                        }
                    }
                }

                if (!tafsirDownloadError.isNullOrBlank()) {
                    item {
                        Muslim1ErrorState(
                            message = tafsirDownloadError,
                            retryLabel = strings.close,
                            onRetry = onClearTafsirDownloadError
                        )
                    }
                }

                // Surah Browser & Offline Ibn Kathir Surah Download
                item {
                    Muslim1SectionHeader(
                        title = strings.browseAllSurahs,
                        actionLabel = strings.tafsirSearchTitle,
                        onActionClick = onOpenTafsirSearch
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = surahFilter,
                        onValueChange = { surahFilter = it },
                        placeholder = { Text(strings.searchPlaceholder) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        trailingIcon = {
                            if (surahFilter.isNotEmpty()) {
                                IconButton(onClick = { surahFilter = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = strings.close)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(NuurRadius.md),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                items(filteredSurahs, key = { it.number }) { surah ->
                    val isCached = surah.number in cachedIbnKathirSurahs
                    val isDownloadingThis = downloadingTafsirSurah == surah.number

                    Muslim1Card(
                        contentPadding = PaddingValues(14.dp),
                        onClick = {
                            val activeSrc = if (langFilter == 2) {
                                QuranRepository.SOURCE_MUYASSAR_AR
                            } else {
                                QuranRepository.SOURCE_IBN_KATHIR_EN
                            }
                            onOpenTafsirReader(activeSrc, surah.number, 1)
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            IslamicNumberMedallion(number = surah.number, size = 40.dp)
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
                            if (isDownloadingThis) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.5.dp
                                )
                            } else if (isCached) {
                                IconButton(
                                    onClick = { onDeleteCachedSurahTafsir(surah.number) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CloudDone,
                                        contentDescription = strings.tafsirCachedBadge,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            } else {
                                IconButton(
                                    onClick = { onDownloadSurahTafsir(surah.number) },
                                    enabled = downloadingTafsirSurah == null,
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Download,
                                        contentDescription = strings.downloadSurahTafsir,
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

    detailsMeta?.let { meta ->
        TafsirDetailsSheet(
            meta = meta,
            strings = strings,
            cachedIbnKathirCount = cachedIbnKathirCount,
            onReadTafsir = {
                detailsMeta = null
                onOpenTafsirReader(meta.sourceId, settings.lastTafsirSurah, settings.lastTafsirAyah)
            },
            onDismiss = { detailsMeta = null }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TafsirDetailsSheet(
    meta: TafsirCollectionMeta,
    strings: AppStrings,
    cachedIbnKathirCount: Int,
    onReadTafsir: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = strings.tafsirDetailsTitle,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${meta.title} — ${meta.arabicTitle}",
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = CinzelFontFamily,
                fontWeight = FontWeight.Bold
            )
            HorizontalDivider()
            DetailRow(label = strings.tafsirAuthorLabel, value = meta.author)
            DetailRow(label = strings.languageLabel, value = meta.languageLabel)
            DetailRow(label = "Source", value = meta.sourceOrigin)
            DetailRow(
                label = strings.offlineTab,
                value = if (meta.isOfflineBundled) "100% Bundled Offline" else "$cachedIbnKathirCount / 6,236 cached"
            )
            Text(
                text = meta.summary,
                style = MaterialTheme.typography.bodyMedium
            )
            Surface(
                shape = RoundedCornerShape(NuurRadius.md),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
            ) {
                Text(
                    text = strings.tafsirLicenseNotice,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Muslim1PrimaryButton(
                text = strings.readTafsirCta,
                leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                onClick = onReadTafsir,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun TafsirSearchScreen(
    query: String,
    results: List<TafsirSearchHit>,
    isSearching: Boolean,
    strings: AppStrings,
    onQueryChange: (String) -> Unit,
    onOpenTafsirResult: (String, Int, Int) -> Unit,
    onBack: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.tafsirSearchTitle,
                subtitle = strings.tafsirLibraryTitle,
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tafsir_search_input"),
                    placeholder = { Text(strings.searchPlaceholder) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(Icons.Default.Close, contentDescription = strings.close)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(NuurRadius.md)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = strings.tafsirSearchHint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))

                when {
                    isSearching -> Muslim1LoadingState(message = strings.searchingWorldCities)
                    query.isBlank() -> {
                        Muslim1EmptyState(
                            icon = Icons.Default.AutoStories,
                            title = strings.tafsirSearchTitle,
                            subtitle = strings.tafsirSearchHint,
                            actionLabel = "2:255 (Ayat al-Kursi)",
                            onAction = { onQueryChange("2:255") }
                        )
                    }
                    results.isEmpty() -> {
                        Muslim1EmptyState(
                            icon = Icons.Default.Search,
                            title = strings.searchNoResults,
                            subtitle = strings.tafsirSearchHint
                        )
                    }
                    else -> {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(
                                results,
                                key = { "${it.sourceId}_${it.surahNumber}_${it.ayahNumber}" }
                            ) { hit ->
                                Muslim1Card(
                                    onClick = {
                                        onOpenTafsirResult(hit.sourceId, hit.surahNumber, hit.ayahNumber)
                                    }
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${hit.surahName} • ${hit.surahNumber}:${hit.ayahNumber}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Muslim1Badge(
                                            text = hit.sourceName,
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    if (hit.arabicSnippet.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = hit.arabicSnippet,
                                                fontFamily = AmiriFontFamily,
                                                fontSize = 18.sp,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    val isAr = hit.sourceId == QuranRepository.SOURCE_MUYASSAR_AR
                                    CompositionLocalProvider(
                                        LocalLayoutDirection provides if (isAr) LayoutDirection.Rtl else LayoutDirection.Ltr
                                    ) {
                                        Text(
                                            text = hit.excerpt,
                                            fontFamily = if (isAr) AmiriFontFamily else null,
                                            style = MaterialTheme.typography.bodyMedium,
                                            maxLines = 4,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.fillMaxWidth()
                                        )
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
