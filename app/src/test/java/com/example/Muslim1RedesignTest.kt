package com.nuur.muslim

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.nuur.muslim.audio.PlaybackUiState
import com.nuur.muslim.data.local.AyahEntity
import com.nuur.muslim.data.local.CachedTafsirEntity
import com.nuur.muslim.data.local.QuranDatabase
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.UserSettings
import com.nuur.muslim.data.repository.QuranRepository
import com.nuur.muslim.data.repository.TafsirSearchHit
import com.nuur.muslim.localization.AppLanguage
import com.nuur.muslim.localization.stringsFor
import com.nuur.muslim.ui.screens.AboutScreen
import com.nuur.muslim.ui.screens.AudioQuranScreen
import com.nuur.muslim.ui.screens.AuthScreen
import com.nuur.muslim.ui.screens.DownloadManagerScreen
import com.nuur.muslim.ui.screens.LanguageSelectionScreen
import com.nuur.muslim.ui.screens.MoreScreen
import com.nuur.muslim.ui.screens.NotificationsScreen
import com.nuur.muslim.ui.screens.ProfileScreen
import com.nuur.muslim.ui.screens.TafsirLibraryScreen
import com.nuur.muslim.ui.screens.TafsirReaderScreen
import com.nuur.muslim.ui.screens.TafsirSearchScreen
import com.nuur.muslim.ui.theme.AppThemeMode
import com.nuur.muslim.ui.theme.NuurQuranTheme
import com.nuur.muslim.ui.viewmodel.OnlineTafsirState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp")
class Muslim1RedesignTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val sampleSurah = SurahEntity(1, "سُورَةُ ٱلْفَاتِحَةِ", "Al-Faatiha", "The Opening", "Meccan", 7)
    private val sampleAyah = AyahEntity(
        globalNumber = 1,
        surahNumber = 1,
        numberInSurah = 1,
        textUthmani = "بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ",
        textTajweed = "بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ",
        textSomali = "Magaca Eebe yaan ku bilaabayaa",
        textEnglish = "In the name of Allah, the Entirely Merciful, the Especially Merciful.",
        tafsirMuyassar = "أبدأ قراءة القرآن باسم الله مستعيناً به.",
        juz = 1,
        manzil = 1,
        page = 1,
        ruku = 1,
        hizbQuarter = 1,
        sajdah = false,
        searchArabicNormalized = "بسم الله الرحمن الرحيم"
    )

    @Test
    fun `tafsir library renders verified collections in light theme`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        val settings = UserSettings(language = AppLanguage.ENGLISH, themeMode = AppThemeMode.LIGHT)
        var openedSource = ""

        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                TafsirLibraryScreen(
                    settings = settings,
                    strings = strings,
                    surahs = listOf(sampleSurah),
                    cachedIbnKathirCount = 7,
                    cachedIbnKathirSurahs = setOf(1),
                    downloadingTafsirSurah = null,
                    tafsirDownloadError = null,
                    onClearTafsirDownloadError = {},
                    onDownloadSurahTafsir = {},
                    onDeleteCachedSurahTafsir = {},
                    onOpenTafsirReader = { src, _, _ -> openedSource = src },
                    onOpenTafsirSearch = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("tafsir_search_button").assertIsDisplayed()
        composeRule.onNodeWithTag("tafsir_library_list")
            .performScrollToNode(hasTestTag("tafsir_collection_${QuranRepository.SOURCE_IBN_KATHIR_EN}"))
        composeRule.onNodeWithTag("tafsir_collection_${QuranRepository.SOURCE_IBN_KATHIR_EN}").assertIsDisplayed()
        composeRule.onNodeWithTag("tafsir_library_list")
            .performScrollToNode(hasTestTag("tafsir_collection_${QuranRepository.SOURCE_MUYASSAR_AR}"))
        composeRule.onNodeWithTag("tafsir_collection_${QuranRepository.SOURCE_MUYASSAR_AR}")
            .assertIsDisplayed()
            .performClick()
        assertEquals(QuranRepository.SOURCE_MUYASSAR_AR, openedSource)
    }

    @Test
    fun `tafsir reader switches between Ibn Kathir and Al-Muyassar`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        val settings = UserSettings(language = AppLanguage.ENGLISH)

        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                TafsirReaderScreen(
                    sourceId = QuranRepository.SOURCE_IBN_KATHIR_EN,
                    surah = sampleSurah,
                    surahs = listOf(sampleSurah),
                    ayahs = listOf(sampleAyah),
                    initialAyahNumber = 1,
                    settings = settings,
                    strings = strings,
                    bookmarkedGlobals = emptySet(),
                    cachedIbnKathirSurahs = emptySet(),
                    onlineTafsirState = OnlineTafsirState.Success("Basmalah commentary from Ibn Kathir."),
                    downloadingTafsirSurah = null,
                    onBack = {},
                    onSelectSurahAyah = { _, _, _ -> },
                    onLoadOnlineTafsir = { _, _ -> },
                    onResetOnlineTafsir = {},
                    onDownloadSurahTafsir = {},
                    onToggleBookmark = {},
                    onMarkTafsirProgress = { _, _, _ -> },
                    onTranslationSizeChange = {},
                    onOpenAyahInQuran = { _, _ -> }
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("tafsir_reader_list")
            .performScrollToNode(hasText("Basmalah commentary from Ibn Kathir."))
        composeRule.onNodeWithText("Basmalah commentary from Ibn Kathir.").assertIsDisplayed()
        composeRule.onNodeWithTag("tafsir_source_tab_muyassar").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("tafsir_reader_list")
            .performScrollToNode(hasText(sampleAyah.tafsirMuyassar))
        composeRule.onNodeWithText(sampleAyah.tafsirMuyassar).assertIsDisplayed()
    }

    @Test
    fun `auth screen saves local profile`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        val settings = UserSettings(language = AppLanguage.ENGLISH)
        var savedName = ""

        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.DARK) {
                AuthScreen(
                    settings = settings,
                    strings = strings,
                    onSaveProfile = { name, _ -> savedName = name },
                    onSignOut = {},
                    onImportBackup = {},
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("auth_name_input").performTextInput("Amina Hassan")
        composeRule.onNodeWithTag("auth_submit_button").performClick()
        assertEquals("Amina Hassan", savedName)
    }

    @Test
    fun `tafsir search screen displays hit and triggers callback`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        var openedHit = false

        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                TafsirSearchScreen(
                    query = "2:255",
                    results = listOf(
                        TafsirSearchHit(
                            sourceId = QuranRepository.SOURCE_MUYASSAR_AR,
                            sourceName = "Al-Muyassar",
                            surahNumber = 2,
                            surahName = "Al-Baqara",
                            ayahNumber = 255,
                            arabicSnippet = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ",
                            excerpt = "تفسير آية الكرسي"
                        )
                    ),
                    isSearching = false,
                    strings = strings,
                    onQueryChange = {},
                    onOpenTafsirResult = { _, _, _ -> openedHit = true },
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("تفسير آية الكرسي").assertIsDisplayed().performClick()
        assertTrue(openedHit)
    }

    @Test
    fun `audio quran screen renders reciters and surahs in Arabic RTL`() {
        val strings = stringsFor(AppLanguage.ARABIC)
        val settings = UserSettings(language = AppLanguage.ARABIC, themeMode = AppThemeMode.LIGHT)

        composeRule.setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                    Box(modifier = Modifier.size(390.dp, 844.dp)) {
                        AudioQuranScreen(
                            surahs = listOf(sampleSurah),
                            settings = settings,
                            strings = strings,
                            audioState = PlaybackUiState(),
                            downloadedCounts = emptyMap(),
                            onBack = {},
                            onReciterChange = {},
                            onPlaySurahNumber = {},
                            onTogglePlayPause = {},
                            onExpandFullPlayer = {},
                            onDownloadSurah = {},
                            onCancelDownload = {},
                            onDeleteSurahAudio = {},
                            onOpenReader = { _, _ -> }
                        )
                    }
                }
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("audio_quran_list")
            .performScrollToNode(hasText("Al-Faatiha"))
        composeRule.onNodeWithText("Al-Faatiha").assertIsDisplayed()
    }

    @Test
    fun `more screen renders feature list`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                MoreScreen(
                    strings = strings,
                    onOpenAudioQuran = {},
                    onOpenTafsirLibrary = {},
                    onOpenTafsirSearch = {},
                    onOpenSearch = {},
                    onOpenToolsTab = {},
                    onOpenStudyTab = {},
                    onOpenDownloadManager = {},
                    onOpenNotifications = {},
                    onOpenLanguage = {},
                    onOpenSettings = {},
                    onOpenAbout = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("more_audio").assertIsDisplayed()
    }

    @Test
    fun `profile screen renders dark emerald theme and auth cta`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        val settings = UserSettings(language = AppLanguage.ENGLISH, themeMode = AppThemeMode.DARK)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.DARK) {
                ProfileScreen(
                    settings = settings,
                    strings = strings,
                    bookmarksCount = 3,
                    notesCount = 2,
                    cachedTafsirCount = 7,
                    onOpenAuth = {},
                    onSignOut = {},
                    onOpenStudyTab = {},
                    onOpenSettings = {},
                    onOpenDownloadManager = {},
                    onExportBackup = {},
                    onImportBackup = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("profile_open_auth_button").assertIsDisplayed()
    }

    @Test
    fun `language selection screen renders all three languages`() {
        val strings = stringsFor(AppLanguage.SOMALI)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                LanguageSelectionScreen(
                    selectedLanguage = AppLanguage.SOMALI,
                    strings = strings,
                    onSelectLanguage = {},
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("language_option_so").assertIsDisplayed()
        composeRule.onNodeWithTag("language_option_ar").assertIsDisplayed()
        composeRule.onNodeWithTag("language_option_en").assertIsDisplayed()
    }

    @Test
    fun `download manager screen renders audio and tafsir tabs`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                DownloadManagerScreen(
                    surahs = listOf(sampleSurah),
                    downloadedAudioCounts = mapOf(1 to 7),
                    audioState = PlaybackUiState(),
                    cachedTafsirSurahs = setOf(1),
                    cachedTafsirAyahCount = 7,
                    downloadingTafsirSurah = null,
                    strings = strings,
                    onDownloadAudioSurah = {},
                    onCancelAudioDownload = {},
                    onDeleteAudioSurah = {},
                    onDownloadTafsirSurah = {},
                    onDeleteTafsirSurah = {},
                    onClearAllTafsirCache = {},
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Al-Faatiha").assertIsDisplayed()
    }

    @Test
    fun `notifications screen renders prayer and daily reminder toggles`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        val settings = UserSettings(language = AppLanguage.ENGLISH)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                NotificationsScreen(
                    settings = settings,
                    strings = strings,
                    onTogglePrayerNotifications = {},
                    onToggleDailyReminder = {},
                    onOpenPrayerSettings = {},
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("notifications_prayer_switch").assertIsDisplayed()
        composeRule.onNodeWithTag("notifications_daily_switch").assertIsDisplayed()
    }

    @Test
    fun `about screen renders mission and verified sources`() {
        val strings = stringsFor(AppLanguage.ENGLISH)
        composeRule.setContent {
            NuurQuranTheme(themeMode = AppThemeMode.LIGHT) {
                AboutScreen(
                    manifest = null,
                    strings = strings,
                    onBack = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText(strings.aboutTitle).assertIsDisplayed()
    }

    @Test
    fun `repository searches tafsir across reference Al-Muyassar and cached Ibn Kathir`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, QuranDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            QuranDatabase.ensureSeededAndVerified(context, db)
            db.tafsirCacheDao().insertTafsir(
                CachedTafsirEntity(
                    surahNumber = 2,
                    ayahNumber = 255,
                    sourceId = QuranRepository.SOURCE_IBN_KATHIR_EN,
                    sourceName = "Tafsir Ibn Kathir",
                    text = "This is Ayat al-Kursi, the greatest verse in the Book of Allah.",
                    fetchedAt = 1000L
                )
            )
            val repo = QuranRepository(context, db)
            val refHits = repo.searchTafsir("2:255")
            assertTrue(refHits.any { it.sourceId == QuranRepository.SOURCE_MUYASSAR_AR && it.ayahNumber == 255 })
            assertTrue(refHits.any { it.sourceId == QuranRepository.SOURCE_IBN_KATHIR_EN && it.ayahNumber == 255 })

            val textHits = repo.searchTafsir("greatest verse")
            assertTrue(textHits.any { it.surahNumber == 2 && it.ayahNumber == 255 })
        } finally {
            db.close()
        }
    }
}
