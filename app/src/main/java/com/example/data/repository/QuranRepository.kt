package com.nuur.muslim.data.repository

import android.content.Context
import androidx.core.text.HtmlCompat
import com.nuur.muslim.data.local.AudioDownloadDao
import com.nuur.muslim.data.local.AyahEntity
import com.nuur.muslim.data.local.BookmarkEntity
import com.nuur.muslim.data.local.BookmarkWithAyah
import com.nuur.muslim.data.local.CachedTafsirEntity
import com.nuur.muslim.data.local.DataManifest
import com.nuur.muslim.data.local.HizbIndexEntry
import com.nuur.muslim.data.local.JuzIndexEntry
import com.nuur.muslim.data.local.NoteEntity
import com.nuur.muslim.data.local.NoteWithAyah
import com.nuur.muslim.data.local.QuranDao
import com.nuur.muslim.data.local.QuranDatabase
import com.nuur.muslim.data.local.ReadingPlanEntity
import com.nuur.muslim.data.local.SurahDownloadCount
import com.nuur.muslim.data.local.SurahEntity
import com.nuur.muslim.data.local.TafsirCacheDao
import com.nuur.muslim.data.local.UserStudyDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeUnit

data class SearchResults(
    val surahs: List<SurahEntity> = emptyList(),
    val ayahs: List<AyahEntity> = emptyList()
)

data class TafsirSearchHit(
    val sourceId: String,
    val sourceName: String,
    val surahNumber: Int,
    val ayahNumber: Int,
    val surahName: String,
    val excerpt: String,
    val arabicSnippet: String
)

class QuranRepository(
    private val context: Context,
    private val db: QuranDatabase
) {
    private val quranDao: QuranDao = db.quranDao()
    private val studyDao: UserStudyDao = db.userStudyDao()
    private val audioDao: AudioDownloadDao = db.audioDownloadDao()
    private val tafsirDao: TafsirCacheDao = db.tafsirCacheDao()

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    suspend fun initializeAndVerify(): DataManifest = withContext(Dispatchers.IO) {
        QuranDatabase.ensureSeededAndVerified(context, db)
    }

    fun observeAllSurahs(): Flow<List<SurahEntity>> = quranDao.observeAllSurahs()

    fun observeSurah(surahNumber: Int): Flow<SurahEntity?> = quranDao.observeSurah(surahNumber)

    fun observeAyahsBySurah(surahNumber: Int): Flow<List<AyahEntity>> =
        quranDao.observeAyahsBySurah(surahNumber)

    suspend fun getAyahsBySurahSync(surahNumber: Int): List<AyahEntity> =
        withContext(Dispatchers.IO) { quranDao.getAyahsBySurahSync(surahNumber) }

    suspend fun getSurahByNumber(surahNumber: Int): SurahEntity? =
        withContext(Dispatchers.IO) { quranDao.getSurahByNumber(surahNumber) }

    suspend fun getAyahByGlobalNumber(globalNumber: Int): AyahEntity? =
        withContext(Dispatchers.IO) { quranDao.getAyahByGlobalNumber(globalNumber) }

    suspend fun getAyahByRef(surahNumber: Int, ayahNumber: Int): AyahEntity? =
        withContext(Dispatchers.IO) { quranDao.getAyahByRef(surahNumber, ayahNumber) }

    fun observeQuranicDuas(): Flow<List<AyahEntity>> = quranDao.observeQuranicDuas()

    fun observeJuzEntries(): Flow<List<JuzIndexEntry>> = quranDao.observeJuzEntries()

    fun observeHizbEntries(): Flow<List<HizbIndexEntry>> = quranDao.observeHizbEntries()

    fun observeBookmarkedGlobalNumbers(): Flow<List<Int>> = studyDao.observeBookmarkedGlobalNumbers()

    fun observeBookmarksWithAyah(): Flow<List<BookmarkWithAyah>> = studyDao.observeBookmarksWithAyah()

    fun observeNotesWithAyah(): Flow<List<NoteWithAyah>> = studyDao.observeNotesWithAyah()

    fun observeReadingPlans(): Flow<List<ReadingPlanEntity>> = studyDao.observeReadingPlans()

    fun observeSurahDownloadCounts(reciterId: String): Flow<List<SurahDownloadCount>> =
        audioDao.observeSurahDownloadCounts(reciterId)

    fun observeCachedIbnKathirCount(): Flow<Int> =
        tafsirDao.observeCachedAyahCount(SOURCE_IBN_KATHIR_EN)

    fun observeCachedIbnKathirSurahs(): Flow<List<Int>> =
        tafsirDao.observeCachedSurahNumbers(SOURCE_IBN_KATHIR_EN)

    suspend fun toggleBookmark(ayah: AyahEntity): Boolean = withContext(Dispatchers.IO) {
        val exists = studyDao.isBookmarked(ayah.globalNumber)
        if (exists) {
            studyDao.deleteBookmarkByGlobalAyah(ayah.globalNumber)
            false
        } else {
            studyDao.insertBookmark(
                BookmarkEntity(
                    globalAyahNumber = ayah.globalNumber,
                    surahNumber = ayah.surahNumber,
                    ayahNumber = ayah.numberInSurah
                )
            )
            true
        }
    }

    suspend fun removeBookmarkByGlobalAyah(globalAyahNumber: Int) = withContext(Dispatchers.IO) {
        studyDao.deleteBookmarkByGlobalAyah(globalAyahNumber)
    }

    suspend fun saveNote(ayah: AyahEntity, existingId: Long = 0L, title: String, body: String) {
        saveNoteByRef(
            existingId = existingId,
            globalAyahNumber = ayah.globalNumber,
            surahNumber = ayah.surahNumber,
            ayahNumber = ayah.numberInSurah,
            title = title,
            body = body
        )
    }

    suspend fun saveNoteByRef(
        existingId: Long,
        globalAyahNumber: Int,
        surahNumber: Int,
        ayahNumber: Int,
        title: String,
        body: String
    ) {
        withContext(Dispatchers.IO) {
            studyDao.insertOrUpdateNote(
                NoteEntity(
                    id = existingId,
                    globalAyahNumber = globalAyahNumber,
                    surahNumber = surahNumber,
                    ayahNumber = ayahNumber,
                    title = title.trim(),
                    body = body.trim(),
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun deleteNote(noteId: Long) {
        withContext(Dispatchers.IO) { studyDao.deleteNoteById(noteId) }
    }

    suspend fun createReadingPlan(title: String, targetDays: Int, currentGlobalAyah: Int) {
        withContext(Dispatchers.IO) {
            studyDao.deactivateAllPlans()
            val epochDay = System.currentTimeMillis() / 86_400_000L
            studyDao.insertOrUpdatePlan(
                ReadingPlanEntity(
                    title = title.trim().ifEmpty { "Khatam (${targetDays}d)" },
                    targetDays = targetDays.coerceIn(7, 365),
                    startEpochDay = epochDay,
                    completedAyahsCount = currentGlobalAyah,
                    currentGlobalAyah = currentGlobalAyah,
                    isActive = true
                )
            )
        }
    }

    suspend fun deletePlan(planId: Long) {
        withContext(Dispatchers.IO) { studyDao.deletePlan(planId) }
    }

    suspend fun search(rawQuery: String): SearchResults = withContext(Dispatchers.IO) {
        val q = rawQuery.trim()
        if (q.isEmpty()) return@withContext SearchResults()

        val refMatch = Regex("""^(\d{1,3})\s*[:\-]\s*(\d{1,3})$""").matchEntire(q)
        if (refMatch != null) {
            val s = refMatch.groupValues[1].toIntOrNull()
            val a = refMatch.groupValues[2].toIntOrNull()
            if (s != null && a != null) {
                val surah = quranDao.getSurahByNumber(s)
                val ayah = quranDao.getAyahByRef(s, a)
                return@withContext SearchResults(
                    surahs = listOfNotNull(surah),
                    ayahs = listOfNotNull(ayah)
                )
            }
        }

        val surahs = quranDao.searchSurahs(q)
        val normAr = normalizeArabicForSearch(q)
        val ayahs = if (q.length >= 2) quranDao.searchAyahs(q, normAr) else emptyList()
        SearchResults(surahs = surahs, ayahs = ayahs)
    }

    suspend fun searchTafsir(rawQuery: String): List<TafsirSearchHit> = withContext(Dispatchers.IO) {
        val q = rawQuery.trim()
        if (q.isEmpty()) return@withContext emptyList()

        val surahMap = quranDao.getAllSurahsSync().associateBy { it.number }
        val results = mutableListOf<TafsirSearchHit>()

        // Direct Surah:Ayah reference
        val refMatch = Regex("""^(\d{1,3})\s*[:\-]\s*(\d{1,3})$""").matchEntire(q)
        if (refMatch != null) {
            val s = refMatch.groupValues[1].toIntOrNull()
            val a = refMatch.groupValues[2].toIntOrNull()
            if (s != null && a != null) {
                val ayah = quranDao.getAyahByRef(s, a)
                if (ayah != null) {
                    val sName = surahMap[s]?.englishName ?: "Surah $s"
                    val cachedIk = tafsirDao.getCachedTafsir(s, a, SOURCE_IBN_KATHIR_EN)
                    if (cachedIk != null) {
                        results.add(
                            TafsirSearchHit(
                                sourceId = SOURCE_IBN_KATHIR_EN,
                                sourceName = "Tafsir Ibn Kathir (English)",
                                surahNumber = s,
                                ayahNumber = a,
                                surahName = sName,
                                excerpt = cachedIk.text,
                                arabicSnippet = ayah.textUthmani
                            )
                        )
                    }
                    results.add(
                        TafsirSearchHit(
                            sourceId = SOURCE_MUYASSAR_AR,
                            sourceName = "Tafsir Al-Muyassar (Arabic)",
                            surahNumber = s,
                            ayahNumber = a,
                            surahName = sName,
                            excerpt = ayah.tafsirMuyassar,
                            arabicSnippet = ayah.textUthmani
                        )
                    )
                    return@withContext results
                }
            }
        }

        if (q.length < 2) return@withContext emptyList()

        // Search Cached Ibn Kathir (English)
        val ikHits = tafsirDao.searchCachedTafsir(q, SOURCE_IBN_KATHIR_EN)
        ikHits.forEach { entry ->
            val ayah = quranDao.getAyahByRef(entry.surahNumber, entry.ayahNumber)
            results.add(
                TafsirSearchHit(
                    sourceId = SOURCE_IBN_KATHIR_EN,
                    sourceName = "Tafsir Ibn Kathir (English)",
                    surahNumber = entry.surahNumber,
                    ayahNumber = entry.ayahNumber,
                    surahName = surahMap[entry.surahNumber]?.englishName ?: "Surah ${entry.surahNumber}",
                    excerpt = entry.text,
                    arabicSnippet = ayah?.textUthmani.orEmpty()
                )
            )
        }

        // Search Bundled Al-Muyassar (Arabic)
        val normAr = normalizeArabicForSearch(q)
        val muyassarHits = quranDao.searchMuyassarTafsir(q, normAr)
        muyassarHits.forEach { ayah ->
            results.add(
                TafsirSearchHit(
                    sourceId = SOURCE_MUYASSAR_AR,
                    sourceName = "Tafsir Al-Muyassar (Arabic)",
                    surahNumber = ayah.surahNumber,
                    ayahNumber = ayah.numberInSurah,
                    surahName = surahMap[ayah.surahNumber]?.englishName ?: "Surah ${ayah.surahNumber}",
                    excerpt = ayah.tafsirMuyassar,
                    arabicSnippet = ayah.textUthmani
                )
            )
        }

        results
    }

    /**
     * Fetches Ibn Kathir (Abridged - English) from Quran.com API v4 over HTTPS and caches in Room.
     */
    suspend fun getOrFetchIbnKathirEnglish(surahNumber: Int, ayahNumber: Int): Result<String> =
        withContext(Dispatchers.IO) {
            val cached = tafsirDao.getCachedTafsir(surahNumber, ayahNumber, SOURCE_IBN_KATHIR_EN)
            if (cached != null) {
                return@withContext Result.success(cached.text)
            }

            runCatching {
                val url = "https://api.quran.com/api/v4/tafsirs/169/by_ayah/$surahNumber:$ayahNumber"
                val req = Request.Builder()
                    .url(url)
                    .header("Accept", "application/json")
                    .build()
                httpClient.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) error("HTTP ${resp.code}")
                    val body = resp.body?.string() ?: error("Empty response")
                    val root = JSONObject(body)
                    val rawHtml = root.getJSONObject("tafsir").getString("text")
                    val cleanText = cleanTafsirHtml(rawHtml)
                    tafsirDao.insertTafsir(
                        CachedTafsirEntity(
                            surahNumber = surahNumber,
                            ayahNumber = ayahNumber,
                            sourceId = SOURCE_IBN_KATHIR_EN,
                            sourceName = "Tafsir Ibn Kathir (Abridged) - Quran.com API v4",
                            text = cleanText
                        )
                    )
                    cleanText
                }
            }.recoverCatching { err ->
                when (err) {
                    is UnknownHostException -> throw IllegalStateException("Offline: DNS unavailable", err)
                    is SocketTimeoutException -> throw IllegalStateException("Network timeout", err)
                    else -> throw err
                }
            }
        }

    /**
     * Downloads and caches an entire Surah's Ibn Kathir (Abridged - English) commentary via Quran.com API v4.
     */
    suspend fun downloadSurahIbnKathir(surahNumber: Int): Result<Int> = withContext(Dispatchers.IO) {
        runCatching {
            val entries = mutableListOf<CachedTafsirEntity>()
            var page = 1
            var totalPages = 1
            while (page <= totalPages) {
                val url = "https://api.quran.com/api/v4/tafsirs/169/by_chapter/$surahNumber?page=$page&per_page=100"
                val req = Request.Builder()
                    .url(url)
                    .header("Accept", "application/json")
                    .build()
                httpClient.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) error("HTTP ${resp.code}")
                    val body = resp.body?.string() ?: error("Empty response")
                    val root = JSONObject(body)
                    val arr = root.optJSONArray("tafsirs") ?: error("Missing tafsirs array")
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val verseKey = obj.optString("verse_key", "")
                        val parts = verseKey.split(":")
                        val sNum = parts.getOrNull(0)?.toIntOrNull() ?: surahNumber
                        val aNum = parts.getOrNull(1)?.toIntOrNull() ?: continue
                        val clean = cleanTafsirHtml(obj.optString("text", ""))
                        if (clean.isNotEmpty()) {
                            entries.add(
                                CachedTafsirEntity(
                                    surahNumber = sNum,
                                    ayahNumber = aNum,
                                    sourceId = SOURCE_IBN_KATHIR_EN,
                                    sourceName = "Tafsir Ibn Kathir (Abridged) - Quran.com API v4",
                                    text = clean
                                )
                            )
                        }
                    }
                    val pagination = root.optJSONObject("pagination")
                    totalPages = pagination?.optInt("total_pages", 1) ?: 1
                    page++
                }
            }
            if (entries.isNotEmpty()) {
                tafsirDao.insertAllTafsirs(entries)
            }
            entries.size
        }.recoverCatching { err ->
            when (err) {
                is UnknownHostException -> throw IllegalStateException("Offline: DNS unavailable", err)
                is SocketTimeoutException -> throw IllegalStateException("Network timeout", err)
                else -> throw err
            }
        }
    }

    suspend fun deleteCachedIbnKathirSurah(surahNumber: Int) = withContext(Dispatchers.IO) {
        tafsirDao.deleteCachedSurah(surahNumber, SOURCE_IBN_KATHIR_EN)
    }

    suspend fun deleteAllCachedIbnKathir() = withContext(Dispatchers.IO) {
        tafsirDao.deleteCachedSource(SOURCE_IBN_KATHIR_EN)
    }

    companion object {
        const val SOURCE_IBN_KATHIR_EN = "qurancom.169.ibn_kathir_en"
        const val SOURCE_MUYASSAR_AR = "ar.muyassar"

        internal fun cleanTafsirHtml(rawHtml: String): String {
            return HtmlCompat.fromHtml(rawHtml, HtmlCompat.FROM_HTML_MODE_COMPACT)
                .toString()
                .replace('\u00A0', ' ')
                .replace(Regex("\\s+"), " ")
                .trim()
        }

        fun normalizeArabicForSearch(input: String): String {
            return input
                .replace(Regex("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]"), "")
                .replace('ٱ', 'ا')
                .replace('أ', 'ا')
                .replace('إ', 'ا')
                .replace('آ', 'ا')
                .replace('ى', 'ي')
                .replace('ة', 'ه')
                .trim()
        }
    }
}
