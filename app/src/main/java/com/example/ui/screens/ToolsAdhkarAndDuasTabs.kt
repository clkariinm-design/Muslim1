package com.nuur.muslim.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuur.muslim.data.local.AdhkarItem
import com.nuur.muslim.data.local.AyahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.domain.PrayerTimesCalculator
import com.nuur.muslim.localization.AppLanguage
import com.nuur.muslim.localization.AppStrings
import com.nuur.muslim.ui.components.Muslim1Badge
import com.nuur.muslim.ui.components.Muslim1Card
import com.nuur.muslim.ui.components.Muslim1PrimaryButton
import com.nuur.muslim.ui.components.Muslim1SectionHeader
import com.nuur.muslim.ui.theme.AmiriFontFamily
import com.nuur.muslim.ui.theme.LocalMuslimColors

@Composable
internal fun AdhkarAndHijriTab(
    settings: UserSettings,
    strings: AppStrings,
    adhkarList: List<AdhkarItem>,
    adhkarCounters: Map<Int, Int>,
    onIncrementDhikr: (Int, Int) -> Unit,
    onToggleFavoriteAdhkar: (Int) -> Unit = {}
) {
    var filterType by remember { mutableIntStateOf(-1) }
    val hijri = remember(settings.timezoneId) {
        PrayerTimesCalculator.currentHijriDate(settings.timezoneId)
    }
    val filtered = remember(adhkarList, filterType, settings.favoriteAdhkarOrders) {
        when (filterType) {
            -1 -> adhkarList
            3 -> adhkarList.filter { it.order in settings.favoriteAdhkarOrders }
            else -> adhkarList.filter { it.type == filterType || it.type == 0 }
        }
    }
    val isArabic = settings.language == AppLanguage.ARABIC
    val ext = LocalMuslimColors.current

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Muslim1Card(
                containerColor = ext.emeraldBannerBg,
                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    strings.hijriCalendarTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${hijri.day} ${hijri.monthNameLatin} ${hijri.year} AH",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${hijri.day} ${hijri.monthNameAr} ${hijri.year}",
                        fontFamily = AmiriFontFamily,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        if (settings.language == AppLanguage.SOMALI) {
            item {
                Text(
                    text = strings.adhkarSomaliNotice,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = filterType == -1,
                        onClick = { filterType = -1 },
                        label = { Text(strings.filterAll) }
                    )
                }
                item {
                    FilterChip(
                        selected = filterType == 1,
                        onClick = { filterType = 1 },
                        label = { Text(strings.morningAdhkar) }
                    )
                }
                item {
                    FilterChip(
                        selected = filterType == 2,
                        onClick = { filterType = 2 },
                        label = { Text(strings.eveningAdhkar) }
                    )
                }
                item {
                    FilterChip(
                        selected = filterType == 3,
                        onClick = { filterType = 3 },
                        label = { Text("${strings.favoritesLabel} (${settings.favoriteAdhkarOrders.size})") },
                        modifier = Modifier.testTag("adhkar_filter_favorites")
                    )
                }
            }
        }

        items(filtered, key = { it.order }) { item ->
            val currentCount = adhkarCounters[item.order] ?: 0
            val isFavorite = item.order in settings.favoriteAdhkarOrders
            val isCompleted = item.order in settings.completedAdhkarToday
            val countDesc = if (isArabic && item.countDescAr.isNotBlank()) item.countDescAr else item.countDescEn
            val sourceText = if (isArabic && item.sourceAr.isNotBlank()) item.sourceAr else item.sourceEn

            Muslim1Card(
                borderColor = if (isCompleted) {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                } else {
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = strings.completedLabel,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = strings.completedLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.height(1.dp))
                    }

                    IconButton(
                        onClick = { onToggleFavoriteAdhkar(item.order) },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("adhkar_fav_${item.order}")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.StarOutline,
                            contentDescription = strings.favoritesLabel,
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = item.arabic,
                        fontFamily = AmiriFontFamily,
                        fontSize = 22.sp,
                        lineHeight = 38.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (!isArabic && item.transliteration.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.transliteration,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (!isArabic && item.english.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.english,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                if (sourceText.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = sourceText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Muslim1PrimaryButton(
                    text = "$currentCount / ${item.count} ($countDesc)",
                    onClick = { onIncrementDhikr(item.order, item.count) },
                    modifier = Modifier.testTag("dhikr_counter_${item.order}")
                )
            }
        }
    }
}

@Composable
internal fun QuranicDuasTab(
    strings: AppStrings,
    duas: List<AyahEntity>,
    onOpenReader: (Int, Int) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Muslim1SectionHeader(title = strings.quranicDuasTitle)
        }
        items(duas, key = { it.globalNumber }) { ayah ->
            Muslim1Card(
                onClick = { onOpenReader(ayah.surahNumber, ayah.numberInSurah) }
            ) {
                Muslim1Badge(
                    text = "${strings.surahLabel} ${ayah.surahNumber}:${ayah.numberInSurah}",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = ayah.textUthmani,
                        fontFamily = AmiriFontFamily,
                        fontSize = 23.sp,
                        lineHeight = 38.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = ayah.textSomali, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = ayah.textEnglish,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
