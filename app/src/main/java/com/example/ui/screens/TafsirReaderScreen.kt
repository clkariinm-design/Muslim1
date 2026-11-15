package com.nuur.muslim.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuur.muslim.data.local.AyahEntity
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.data.repository.QuranRepository
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1ErrorState
import com.nuur.muslim.ui.components.Muslim1LoadingState
import com.nuur.muslim.ui.components.Muslim1PrimaryButton
import com.nuur.muslim.ui.components.Muslim1SecondaryButton
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.LocalMuslimColors
import com.nuur.muslim.ui.theme.NuurRadius
import com.nuur.muslim.ui.viewmodel.OnlineTafsirState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TafsirReaderScreen(
    sourceId: String,
    surah: SurahEntity?,
    surahs: List<SurahEntity>,
    ayahs: List<AyahEntity>,
    initialAyahNumber: Int,
    settings: UserSettings,
    strings: AppStrings,
    bookmarkedGlobals: Set<Int>,
    cachedIbnKathirSurahs: Set<Int>,
    onlineTafsirState: OnlineTafsirState,
    downloadingTafsirSurah: Int?,
    onBack: () -> Unit,
    onSelectSurahAyah: (String, Int, Int) -> Unit,
    onLoadOnlineTafsir: (Int, Int) -> Unit,
    onResetOnlineTafsir: () -> Unit,
    onDownloadSurahTafsir: (Int) -> Unit,
    onToggleBookmark: (AyahEntity) -> Unit,
    onMarkTafsirProgress: (String, Int, Int) -> Unit,
    onTranslationSizeChange: (Float) -> Unit,
    onOpenAyahInQuran: (Int, Int) -> Unit
) {
    val context = LocalContext.current
    var activeSourceTab by remember(sourceId) {
        mutableIntStateOf(if (sourceId == QuranRepository.SOURCE_MUYASSAR_AR) 1 else 0)
    }
    var currentAyahNum by remember(surah?.number, initialAyahNumber) {
        mutableIntStateOf(initialAyahNumber.coerceAtLeast(1))
    }
    var surahMenuOpen by remember { mutableStateOf(false) }
    var showDetailsSheet by remember { mutableStateOf(false) }
    var copiedBanner by remember { mutableStateOf(false) }

    val currentAyah = remember(ayahs, currentAyahNum) {
        ayahs.firstOrNull { it.numberInSurah == currentAyahNum } ?: ayahs.firstOrNull()
    }
    val activeSourceId = if (activeSourceTab == 1) {
        QuranRepository.SOURCE_MUYASSAR_AR
    } else {
        QuranRepository.SOURCE_IBN_KATHIR_EN
    }

    LaunchedEffect(activeSourceTab, surah?.number, currentAyah?.numberInSurah) {
        val a = currentAyah ?: return@LaunchedEffect
        onMarkTafsirProgress(activeSourceId, a.surahNumber, a.numberInSurah)
        if (activeSourceTab == 0) {
            onLoadOnlineTafsir(a.surahNumber, a.numberInSurah)
        } else {
            onResetOnlineTafsir()
        }
    }

    val collections = remember(strings) { verifiedTafsirCollections(strings) }
    val activeMeta = collections.firstOrNull { it.sourceId == activeSourceId } ?: collections.first()
    val surahNum = surah?.number ?: currentAyah?.surahNumber ?: 1
    val isSurahCached = surahNum in cachedIbnKathirSurahs

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = surah?.englishName ?: "${strings.surahLabel} $surahNum",
                subtitle = "${activeMeta.title} • $surahNum:${currentAyah?.numberInSurah ?: currentAyahNum}",
                onBack = onBack,
                actions = {
                    currentAyah?.let { ayah ->
                        val isBookmarked = ayah.globalNumber in bookmarkedGlobals
                        IconButton(
                            onClick = { onToggleBookmark(ayah) },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = strings.bookmarksTab,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    IconButton(
                        onClick = { showDetailsSheet = true },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = strings.tafsirDetailsTitle,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )

            // Source Switcher Tabs (Ibn Kathir vs Al-Muyassar)
            TabRow(selectedTabIndex = activeSourceTab) {
                Tab(
                    selected = activeSourceTab == 0,
                    onClick = { activeSourceTab = 0 },
                    text = { Text("Ibn Kathir (English)", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    modifier = Modifier.testTag("tafsir_source_tab_ik")
                )
                Tab(
                    selected = activeSourceTab == 1,
                    onClick = { activeSourceTab = 1 },
                    text = { Text("Al-Muyassar (العربية)", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    modifier = Modifier.testTag("tafsir_source_tab_muyassar")
                )
            }

            if (currentAyah == null) {
                Muslim1LoadingState(message = strings.loadingData)
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("tafsir_reader_list"),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Surah Selector & Ayah Stepper
                    item {
                        Muslim1Card(contentPadding = PaddingValues(12.dp)) {
                            ExposedDropdownMenuBox(
                                expanded = surahMenuOpen,
                                onExpandedChange = { surahMenuOpen = it }
                            ) {
                                OutlinedTextField(
                                    value = "$surahNum. ${surah?.englishName ?: ""} (${surah?.arabicName ?: ""})",
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = surahMenuOpen)
                                    },
                                    shape = RoundedCornerShape(NuurRadius.md),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                )
                                ExposedDropdownMenu(
                                    expanded = surahMenuOpen,
                                    onDismissRequest = { surahMenuOpen = false }
                                ) {
                                    surahs.forEach { s ->
                                        DropdownMenuItem(
                                            text = { Text("${s.number}. ${s.englishName} (${s.arabicName})") },
                                            onClick = {
                                                surahMenuOpen = false
                                                onSelectSurahAyah(activeSourceId, s.number, 1)
                                            }
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        if (currentAyah.numberInSurah > 1) {
                                            currentAyahNum = currentAyah.numberInSurah - 1
                                        }
                                    },
                                    enabled = currentAyah.numberInSurah > 1,
                                    modifier = Modifier.testTag("tafsir_prev_ayah")
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(strings.prevAyahLabel)
                                }

                                Text(
                                    text = "${currentAyah.surahNumber}:${currentAyah.numberInSurah} / ${ayahs.size}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                OutlinedButton(
                                    onClick = {
                                        if (currentAyah.numberInSurah < ayahs.size) {
                                            currentAyahNum = currentAyah.numberInSurah + 1
                                        }
                                    },
                                    enabled = currentAyah.numberInSurah < ayahs.size,
                                    modifier = Modifier.testTag("tafsir_next_ayah")
                                ) {
                                    Text(strings.nextAyahLabel)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }

                    // Ayah Reference & Arabic Text Card
                    item {
                        val ext = LocalMuslimColors.current
                        Muslim1Card(
                            containerColor = ext.emeraldBannerBg,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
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
                                    IslamicNumberMedallion(number = currentAyah.numberInSurah, size = 32.dp)
                                    Text(
                                        text = "${surah?.englishName ?: ""} ${currentAyah.surahNumber}:${currentAyah.numberInSurah}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Muslim1SecondaryButton(
                                    text = strings.navQuran,
                                    leadingIcon = Icons.AutoMirrored.Filled.MenuBook,
                                    onClick = { onOpenAyahInQuran(currentAyah.surahNumber, currentAyah.numberInSurah) }
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    text = currentAyah.textUthmani,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = settings.arabicFontSizeSp.sp,
                                    lineHeight = (settings.arabicFontSizeSp * 1.65f).sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                            Spacer(modifier = Modifier.height(8.dp))
                            if (settings.showSomaliTranslation) {
                                Text(
                                    text = currentAyah.textSomali,
                                    fontSize = settings.translationFontSizeSp.sp,
                                    lineHeight = (settings.translationFontSizeSp * 1.45f).sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                            }
                            Text(
                                text = currentAyah.textEnglish,
                                fontSize = (settings.translationFontSizeSp - 0.5f).coerceAtLeast(12f).sp,
                                lineHeight = (settings.translationFontSizeSp * 1.4f).sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Commentary Body Card
                    item {
                        Muslim1Card(
                            modifier = Modifier.testTag("tafsir_reader_commentary_card")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = activeMeta.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    OutlinedButton(
                                        onClick = { onTranslationSizeChange((settings.translationFontSizeSp - 1f).coerceAtLeast(12f)) },
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                                    ) { Text("A-") }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    OutlinedButton(
                                        onClick = { onTranslationSizeChange((settings.translationFontSizeSp + 1f).coerceAtMost(24f)) },
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                                    ) { Text("A+") }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))

                            if (activeSourceTab == 1) {
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                    Text(
                                        text = currentAyah.tafsirMuyassar,
                                        fontFamily = AmiriFontFamily,
                                        fontSize = (settings.translationFontSizeSp + 4f).sp,
                                        lineHeight = ((settings.translationFontSizeSp + 4f) * 1.65f).sp,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                CopyTafsirRow(
                                    strings = strings,
                                    copied = copiedBanner,
                                    onCopy = {
                                        copyTafsirText(context, currentAyah.tafsirMuyassar)
                                        copiedBanner = true
                                    }
                                )
                            } else {
                                when (onlineTafsirState) {
                                    OnlineTafsirState.Idle -> {
                                        Muslim1PrimaryButton(
                                            text = strings.loadOnlineTafsir,
                                            onClick = { onLoadOnlineTafsir(currentAyah.surahNumber, currentAyah.numberInSurah) },
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                    OnlineTafsirState.Loading -> {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 24.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            CircularProgressIndicator()
                                        }
                                    }
                                    is OnlineTafsirState.Error -> {
                                        Muslim1ErrorState(
                                            message = strings.onlineTafsirError,
                                            retryLabel = strings.retry,
                                            onRetry = { onLoadOnlineTafsir(currentAyah.surahNumber, currentAyah.numberInSurah) }
                                        )
                                    }
                                    is OnlineTafsirState.Success -> {
                                        Text(
                                            text = onlineTafsirState.text,
                                            fontSize = settings.translationFontSizeSp.sp,
                                            lineHeight = (settings.translationFontSizeSp * 1.55f).sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        CopyTafsirRow(
                                            strings = strings,
                                            copied = copiedBanner,
                                            onCopy = {
                                                copyTafsirText(context, onlineTafsirState.text)
                                                copiedBanner = true
                                            }
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                if (isSurahCached) {
                                    Muslim1Badge(
                                        text = "${strings.tafsirCachedBadge} (${surah?.englishName ?: ""})",
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.primary
                                    )
                                } else {
                                    Muslim1SecondaryButton(
                                        text = if (downloadingTafsirSurah == surahNum) strings.downloading else strings.downloadSurahTafsir,
                                        leadingIcon = if (isSurahCached) Icons.Default.CloudDone else Icons.Default.Download,
                                        onClick = { onDownloadSurahTafsir(surahNum) },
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

    if (showDetailsSheet) {
        TafsirDetailsSheet(
            meta = activeMeta,
            strings = strings,
            cachedIbnKathirCount = if (isSurahCached) ayahs.size else 0,
            onReadTafsir = { showDetailsSheet = false },
            onDismiss = { showDetailsSheet = false }
        )
    }
}

@Composable
private fun CopyTafsirRow(
    strings: AppStrings,
    copied: Boolean,
    onCopy: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Muslim1SecondaryButton(
            text = strings.copyTafsir,
            leadingIcon = Icons.Default.ContentCopy,
            onClick = onCopy
        )
        if (copied) {
            Text(
                text = strings.copiedToClipboard,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

private fun copyTafsirText(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText("Muslim1 Tafsir", text))
}
