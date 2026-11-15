package com.nuur.muslim.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {
    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Surahs : AppRoute

    @Serializable
    data class Reader(val surahNumber: Int, val targetAyah: Int = 1) : AppRoute

    @Serializable
    data object TafsirLibrary : AppRoute

    @Serializable
    data class TafsirReader(
        val sourceId: String = "qurancom.169.ibn_kathir_en",
        val surahNumber: Int = 1,
        val ayahNumber: Int = 1
    ) : AppRoute

    @Serializable
    data object TafsirSearch : AppRoute

    @Serializable
    data object AudioQuran : AppRoute

    @Serializable
    data class Study(val initialTab: Int = 0) : AppRoute

    @Serializable
    data class Tools(val initialTab: Int = 0) : AppRoute

    @Serializable
    data object More : AppRoute

    @Serializable
    data object Profile : AppRoute

    @Serializable
    data object Auth : AppRoute

    @Serializable
    data object Search : AppRoute

    @Serializable
    data object Settings : AppRoute

    @Serializable
    data object Language : AppRoute

    @Serializable
    data object DownloadManager : AppRoute

    @Serializable
    data object Notifications : AppRoute

    @Serializable
    data object About : AppRoute
}
