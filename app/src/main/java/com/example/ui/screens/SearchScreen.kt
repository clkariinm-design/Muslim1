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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuur.muslim.data.repository.SearchResults
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.IslamicNumberMedallion
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1EmptyState
import com.nuur.muslim.ui.components.Muslim1LoadingState
import com.nuur.muslim.ui.components.Muslim1TopAppBar
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.NuurRadius

@Composable
fun SearchScreen(
    query: String,
    results: SearchResults,
    isSearching: Boolean,
    strings: AppStrings,
    onQueryChange: (String) -> Unit,
    onOpenReader: (Int, Int) -> Unit,
    onBack: (() -> Unit)? = null,
    onOpenTafsirSearch: (() -> Unit)? = null
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
        ) {
            Muslim1TopAppBar(
                title = strings.navSearch,
                subtitle = strings.searchJumpTip,
                onBack = onBack,
                actions = {
                    if (onOpenTafsirSearch != null) {
                        OutlinedButton(
                            onClick = onOpenTafsirSearch,
                            shape = RoundedCornerShape(NuurRadius.pill),
                            modifier = Modifier.testTag("open_tafsir_search_from_search")
                        ) {
                            Icon(Icons.Default.AutoStories, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.navTafsir, maxLines = 1)
                        }
                    }
                }
            )

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_input"),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(Icons.Default.Close, contentDescription = strings.close)
                            }
                        }
                    },
                    placeholder = { Text(strings.searchPlaceholder) },
                    shape = RoundedCornerShape(NuurRadius.md)
                )
                Spacer(modifier = Modifier.height(8.dp))

                val examples = listOf("2:255", "18:10", "Naxariis", "Mercy", "الرحمن")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(examples) { chip ->
                        AssistChip(
                            onClick = { onQueryChange(chip) },
                            label = { Text(chip) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            when {
                isSearching -> Muslim1LoadingState(message = strings.navSearch)
                query.isBlank() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Muslim1EmptyState(
                            icon = Icons.Default.Search,
                            title = strings.searchEmpty,
                            subtitle = strings.searchHint
                        )
                    }
                }
                results.surahs.isEmpty() && results.ayahs.isEmpty() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Muslim1EmptyState(
                            icon = Icons.Default.Search,
                            title = strings.searchNoResults,
                            subtitle = strings.searchJumpTip
                        )
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (results.surahs.isNotEmpty()) {
                            item {
                                Text(
                                    text = strings.surahsTitle,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            items(results.surahs, key = { "s_${it.number}" }) { surah ->
                                Muslim1Card(
                                    modifier = Modifier.testTag("search_surah_${surah.number}"),
                                    contentPadding = PaddingValues(14.dp),
                                    onClick = { onOpenReader(surah.number, 1) }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IslamicNumberMedallion(number = surah.number, size = 38.dp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                surah.englishName,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                "${surah.englishTranslation} • ${surah.ayahCount} ${strings.ayahsWord}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(
                                            surah.arabicName,
                                            fontFamily = AmiriFontFamily,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }

                        if (results.ayahs.isNotEmpty()) {
                            item {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${strings.ayahsWord} (${results.ayahs.size})",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            items(results.ayahs, key = { "a_${it.globalNumber}" }) { ayah ->
                                Muslim1Card(
                                    modifier = Modifier.testTag("search_ayah_${ayah.surahNumber}_${ayah.numberInSurah}"),
                                    contentPadding = PaddingValues(14.dp),
                                    onClick = { onOpenReader(ayah.surahNumber, ayah.numberInSurah) }
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Muslim1Badge(
                                            text = "${ayah.surahNumber}:${ayah.numberInSurah}",
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "${strings.juzLabel} ${ayah.juz} • ${strings.pageLabel} ${ayah.page}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                        Text(
                                            text = ayah.textUthmani,
                                            fontFamily = AmiriFontFamily,
                                            fontSize = 20.sp,
                                            lineHeight = 34.sp,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = ayah.textSomali,
                                        style = MaterialTheme.typography.bodyMedium,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = ayah.textEnglish,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis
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
