package com.nuur.muslim.localization

import androidx.compose.runtime.Immutable

enum class AppLanguage(val code: String, val nativeName: String) {
    SOMALI("so", "Soomaali"),
    ARABIC("ar", "العربية"),
    ENGLISH("en", "English");

    companion object {
        fun fromCode(code: String): AppLanguage = entries.firstOrNull { it.code == code } ?: SOMALI
    }
}

@Immutable
interface AppStrings {
    val appTitle: String
    val navHome: String
    val navQuran: String
    val navSearch: String
    val navStudy: String
    val navTools: String
    val navSettings: String
    val greetingMorning: String
    val greetingAfternoon: String
    val greetingEvening: String
    val continueReading: String
    val startReading: String
    val surahCountSummary: String
    val khatamProgress: String
    val readingPlanTitle: String
    val ayahsReadLabel: String
    val dailyGoalTitle: String
    val dailyGoalLabel: String
    val streakDaysLabel: String
    val worshipOverviewTitle: String
    val nextPrayerLabel: String
    val nextPrayerIn: String
    val quickAccess: String
    val openAdhkar: String
    val openTasbih: String
    val openDuas: String
    val openQibla: String
    val openPrayerTimes: String
    val openLibrary: String
    val browseAllSurahs: String
    val surahsTitle: String
    val meccan: String
    val medinan: String
    val ayahsWord: String
    val juzLabel: String
    val pageLabel: String
    val hizbLabel: String
    val sajdahLabel: String
    val filterAll: String
    val filterOffline: String
    val favoritesLabel: String
    val downloadSurahAudio: String
    val downloadedOffline: String
    val downloading: String
    val deleteOfflineAudio: String
    val tajweedColors: String
    val tajweedGuideTitle: String
    val somaliTranslation: String
    val englishTranslation: String
    val tafsirTitle: String
    val tafsirMuyassarLabel: String
    val tafsirIbnKathirLabel: String
    val loadOnlineTafsir: String
    val onlineTafsirError: String
    val copyTafsir: String
    val copyAyah: String
    val shareAyah: String
    val copiedToClipboard: String
    val jumpToAyah: String
    val prevSurah: String
    val nextSurah: String
    val readingThemeLabel: String
    val readingThemeDefault: String
    val readingThemeEmerald: String
    val readingThemeSepia: String
    val readingThemeAmoled: String
    val readingThemeParchment: String
    val playSurah: String
    val playAyah: String
    val pause: String
    val repeatOff: String
    val repeatAyah: String
    val repeatSurah: String
    val playbackSpeedLabel: String
    val openFullPlayer: String
    val nowPlayingLabel: String
    val reciterLabel: String
    val bookmarkAdded: String
    val bookmarkRemoved: String
    val addNote: String
    val editNote: String
    val noteTitleHint: String
    val noteBodyHint: String
    val save: String
    val cancel: String
    val delete: String
    val markAsLastRead: String
    val searchPlaceholder: String
    val searchHint: String
    val searchEmpty: String
    val searchNoResults: String
    val searchJumpTip: String
    val bookmarksTab: String
    val notesTab: String
    val plansTab: String
    val offlineTab: String
    val noBookmarksYet: String
    val noNotesYet: String
    val noOfflineAudioYet: String
    val createReadingPlan: String
    val planDaysLabel: String
    val dailyTargetLabel: String
    val resetKhatam: String
    val prayerTimesTitle: String
    val qiblaTitle: String
    val hijriCalendarTitle: String
    val adhkarTitle: String
    val tasbihTitle: String
    val quranicDuasTitle: String
    val morningAdhkar: String
    val eveningAdhkar: String
    val bothAdhkar: String
    val completedLabel: String
    val prayerVerificationNotice: String
    val selectCity: String
    val worldCitiesSubtitle: String
    val searchCityPlaceholder: String
    val allRegionsLabel: String
    val regionSomaliaHorn: String
    val regionAfrica: String
    val regionMiddleEast: String
    val regionEurope: String
    val regionAmericas: String
    val regionAsiaOceania: String
    val noCitiesFound: String
    val searchingWorldCities: String
    val locationSectionTitle: String
    val currentLocationLabel: String
    val gpsLocationBadge: String
    val manualCityBadge: String
    val useDeviceLocation: String
    val locatingProgress: String
    val locationUpdatedMsg: String
    val locationProviderDisabledMsg: String
    val locationFixFailedMsg: String
    val openLocationSettings: String
    val locationPurposeNote: String
    val locationPermissionDenied: String
    val calculationMethod: String
    val asrMadhhabLabel: String
    val asrShafiLabel: String
    val asrHanafiLabel: String
    val prayerRemindersLabel: String
    val prayerRemindersDesc: String
    val adhanAudioLabel: String
    val adhanAudioDefault: String
    val adhanAudioBundled: String
    val adhanPickAudio: String
    val adhanStopPlay: String
    val adhanPlayingText: String
    val adhanSavedMsg: String
    val adhanRemovedMsg: String
    val adhanLoadErrorMsg: String
    val exactAlarmHint: String
    val exactAlarmButton: String
    val timezoneLabel: String
    val qiblaBearingLabel: String
    val qiblaAligned: String
    val sensorUnavailableNote: String
    val compassAccuracyLow: String
    val compassAccuracyGood: String
    val compassCalibrationHint: String
    val adhkarSomaliNotice: String
    val tasbihTapPrompt: String
    val tasbihTargetLabel: String
    val tasbihUnlimitedLabel: String
    val tasbihTodayTotalLabel: String
    val tasbihCustomDhikr: String
    val tasbihCustomHint: String
    val tasbihHapticLabel: String
    val resetLabel: String
    val settingsTitle: String
    val settingsSubtitle: String
    val appearanceSectionTitle: String
    val readingDisplaySectionTitle: String
    val audioGoalsSectionTitle: String
    val livePreviewLabel: String
    val expandDetails: String
    val languageLabel: String
    val themeLabel: String
    val themeDark: String
    val themeLight: String
    val themeSystem: String
    val arabicTextSize: String
    val translationTextSize: String
    val backupSectionTitle: String
    val backupSectionDesc: String
    val exportBackup: String
    val importBackup: String
    val backupExportSuccess: String
    val backupImportSuccess: String
    val backupError: String
    val dataSourcesTitle: String
    val privacyPolicyTitle: String
    val privacyPolicyCommitment: String
    val privacyPolicyBody: String
    val loadingData: String
    val dataVerifiedBadge: String
    val retry: String
    val close: String
    val fajrLabel: String
    val sunriseLabel: String
    val dhuhrLabel: String
    val asrLabel: String
    val maghribLabel: String
    val ishaLabel: String
    val surahLabel: String
    val cancelDownload: String
    val daysWord: String
    val brandName: String
    val brandTagline: String
    val navTafsir: String
    val navMore: String
    val navProfile: String
    val heroQuote: String
    val heroQuoteRef: String
    val readQuranCta: String
    val keyFeaturesTitle: String
    val seeAll: String
    val tafsirLibraryTitle: String
    val tafsirLibrarySubtitle: String
    val audioQuranTitle: String
    val audioQuranSubtitle: String
    val prayerTimesTileSubtitle: String
    val qiblaDirectionTitle: String
    val qiblaDirectionSubtitle: String
    val adhkarAndDuaTitle: String
    val adhkarAndDuaSubtitle: String
    val readingPlanTileSubtitle: String
    val popularBadge: String
    val tafsirPromoTitle: String
    val tafsirPromoDesc: String
    val readTafsirCta: String
    val yourActivityTitle: String
    val lastReadPrefix: String
    val continueLabel: String
    val ayahDetailsTitle: String
    val manzilLabel: String
    val rukuLabel: String
    val openFullTafsir: String
    val tafsirSearchTitle: String
    val tafsirSearchHint: String
    val tafsirDetailsTitle: String
    val tafsirAuthorLabel: String
    val tafsirLicenseNotice: String
    val downloadSurahTafsir: String
    val tafsirCachedBadge: String
    val tafsirProgressLabel: String
    val moreHubTitle: String
    val profileTitle: String
    val authSignInTitle: String
    val authSubtitle: String
    val fullNameLabel: String
    val emailLabel: String
    val signInCta: String
    val signOutCta: String
    val downloadManagerTitle: String
    val notificationsTitle: String
    val dailyReminderLabel: String
    val dailyReminderDesc: String
    val languageSelectionTitle: String
    val aboutTitle: String
    val aboutMission: String
    val prevAyahLabel: String
    val nextAyahLabel: String
}

private object SomaliStrings : AppStrings {
    override val appTitle = "Nuur Qur’an"
    override val navHome = "Hoyga"
    override val navQuran = "Qur’aan"
    override val navSearch = "Raadi"
    override val navStudy = "Kaydka"
    override val navTools = "Cibaado"
    override val navSettings = "Dejinta"
    override val greetingMorning = "Subax Wanaagsan • Assalamu Calaykum"
    override val greetingAfternoon = "Maalin Wanaagsan • Assalamu Calaykum"
    override val greetingEvening = "Fiid Wanaagsan • Assalamu Calaykum"
    override val continueReading = "Sii wad Akhriska"
    override val startReading = "Bilow Akhriska"
    override val surahCountSummary = "114 Suuradood • 6,236 Aayadood"
    override val khatamProgress = "Horumarka Khatamka"
    override val readingPlanTitle = "Qorshaha Akhriska"
    override val ayahsReadLabel = "aayadood la akhriyay"
    override val dailyGoalTitle = "Hadafka Maalinlaha ah"
    override val dailyGoalLabel = "Aayado maalintii"
    override val streakDaysLabel = "maalmood oo xiriir ah"
    override val worshipOverviewTitle = "Guudmarka Cibaadada Maanta"
    override val nextPrayerLabel = "Salaadda Xigta"
    override val nextPrayerIn = "Waxaa ka haray"
    override val quickAccess = "Marin Degdeg ah"
    override val openAdhkar = "Adkaar"
    override val openTasbih = "Tasbiix"
    override val openDuas = "Ducooyin"
    override val openQibla = "Qiblada"
    override val openPrayerTimes = "Salaadda"
    override val openLibrary = "Kaydka"
    override val browseAllSurahs = "Dhammaan Suuradaha"
    override val surahsTitle = "Suuradaha Qur’aanka"
    override val meccan = "Makki"
    override val medinan = "Madani"
    override val ayahsWord = "Aayadood"
    override val juzLabel = "Juz"
    override val pageLabel = "Bogga"
    override val hizbLabel = "Xisbi"
    override val sajdahLabel = "Sajdah"
    override val filterAll = "Dhammaan"
    override val filterOffline = "Offline"
    override val favoritesLabel = "La Jecel Yahay"
    override val downloadSurahAudio = "Soo deji Codka Suuradda"
    override val downloadedOffline = "Offline diyaar ah"
    override val downloading = "Waa la soo dejinayaa..."
    override val deleteOfflineAudio = "Tirtir Codka Offline"
    override val tajweedColors = "Midabada Tajwiidka"
    override val tajweedGuideTitle = "Hagaha Xeerarka Tajwiidka"
    override val somaliTranslation = "Tarjumaadda Soomaaliga (Cabduh)"
    override val englishTranslation = "Tarjumaadda Ingiriisiga (Saheeh)"
    override val tafsirTitle = "Tafsiirka Aayadda"
    override val tafsirMuyassarLabel = "Tafsiir Al-Muyassar (Carabi - Offline)"
    override val tafsirIbnKathirLabel = "Tafsiir Ibn Kathiir (Ingiriisi - Online)"
    override val loadOnlineTafsir = "Soo deji Tafsiirka Ibn Kathiir"
    override val onlineTafsirError = "Lama soo dejin karin tafsiirka online-ka. Hubi internet-ka."
    override val copyTafsir = "Koobiyeey Tafsiirka"
    override val copyAyah = "Koobiyeey Aayadda"
    override val shareAyah = "La wadaag Aayadda"
    override val copiedToClipboard = "Waa la koobiyeeyay"
    override val jumpToAyah = "U bood Aayad"
    override val prevSurah = "Suuraddii Hore"
    override val nextSurah = "Suuradda Xigta"
    override val readingThemeLabel = "Muuqaalka Akhriska"
    override val readingThemeDefault = "Caadi"
    override val readingThemeEmerald = "Emerald Habeen"
    override val readingThemeSepia = "Sepia Diirran"
    override val readingThemeAmoled = "AMOLED Madow"
    override val readingThemeParchment = "Warqad Cad"
    override val playSurah = "Daar Suuradda"
    override val playAyah = "Daar Aayadda"
    override val pause = "Haki"
    override val repeatOff = "Ku celis: Dami"
    override val repeatAyah = "Ku celi Aayadda"
    override val repeatSurah = "Ku celi Suuradda"
    override val playbackSpeedLabel = "Xawaaraha Codka"
    override val openFullPlayer = "Fur Cod-daaraha Weyn"
    override val nowPlayingLabel = "Hadda la daarayo"
    override val reciterLabel = "Qaariga"
    override val bookmarkAdded = "Astaanta waa la kaydiyay"
    override val bookmarkRemoved = "Astaanta waa laga saaray"
    override val addNote = "Ku dar Xusuus-qor"
    override val editNote = "Wax ka beddel Xusuus-qorka"
    override val noteTitleHint = "Cinwaanka xusuus-qorka"
    override val noteBodyHint = "Qor faahfaahinta ama fikirkaaga..."
    override val save = "Kaydi"
    override val cancel = "Jooji"
    override val delete = "Tirtir"
    override val markAsLastRead = "U calaamadee meeshii u dambeysay"
    override val searchPlaceholder = "Raadi suurad, 2:255, ama erey..."
    override val searchHint = "Geli lambarka suuradda, tixraac sida 2:255, ama erey Carabi, Soomaali ama Ingiriisi ah."
    override val searchEmpty = "Billow raadinta si aad u hesho aayado ama suuraddo."
    override val searchNoResults = "Wax natiijo ah lagama helin raadintaada."
    override val searchJumpTip = "Tusaale: 2:255 • Al-Kahf • Naxariis • Mercy"
    override val bookmarksTab = "Astaamaha"
    override val notesTab = "Xusuus-qorka"
    override val plansTab = "Khatamka"
    override val offlineTab = "Offline"
    override val noBookmarksYet = "Weli ma jirto aayad la calaamadeeyay."
    override val noNotesYet = "Weli ma jiro xusuus-qor shakhsi ah."
    override val noOfflineAudioYet = "Weli ma jirto suurad codkeeda offline loo soo dejiyay."
    override val createReadingPlan = "Samee Qorshe Cusub"
    override val planDaysLabel = "Muddada Khatamka (maalmood)"
    override val dailyTargetLabel = "Hadafka maalinlaha ah"
    override val resetKhatam = "Dib u bilow Khatamka"
    override val prayerTimesTitle = "Waqtiyada Salaadda"
    override val qiblaTitle = "Jiho-tusaha Qiblada"
    override val hijriCalendarTitle = "Taariikhda Hijriga"
    override val adhkarTitle = "Adkaarta Subaxda & Galabta"
    override val tasbihTitle = "Tasbiixda & Dikriga"
    override val quranicDuasTitle = "Ducooyinka Qur’aanka (Rabbana)"
    override val morningAdhkar = "Subax"
    override val eveningAdhkar = "Galab"
    override val bothAdhkar = "Subax & Galab"
    override val completedLabel = "La dhammeeyay"
    override val prayerVerificationNotice = "Fiiro gaar ah: Waqtiyadan waxaa lagu xisaabiyay qaab xiddigis ah. Fadlan ku xaqiiji waqtiyada masjidkaaga ama jadwalada rasmiga ah ee deegaankaaga."
    override val selectCity = "Magaalooyinka Dunida"
    override val worldCitiesSubtitle = "Dooro magaalo kasta oo adduunka ku taal"
    override val searchCityPlaceholder = "Raadi magaalo ama dal (Dunida oo dhan)..."
    override val allRegionsLabel = "Dhammaan"
    override val regionSomaliaHorn = "Soomaaliya & Geeska"
    override val regionAfrica = "Afrika"
    override val regionMiddleEast = "Bariga Dhexe"
    override val regionEurope = "Yurub"
    override val regionAmericas = "Ameerika"
    override val regionAsiaOceania = "Aasiya & Australia"
    override val noCitiesFound = "Magaalo lagama helin. Qor magaca magaalada si loo baaro."
    override val searchingWorldCities = "Waxaa laga baarayaa dunida..."
    override val locationSectionTitle = "Goobta & Habka Xisaabinta"
    override val currentLocationLabel = "Goobta Hadda Shaqaynaysa"
    override val gpsLocationBadge = "Si Toos ah (Auto)"
    override val manualCityBadge = "Magaalo la doortay"
    override val useDeviceLocation = "Ogaaw Goobta (Auto)"
    override val locatingProgress = "Waxaa si toos ah loo ogaanayaa goobtaada..."
    override val locationUpdatedMsg = "Goobta waa la cusboonaysiiyay"
    override val locationProviderDisabledMsg = "Adeegga Goobta (Location) waa dansan yahay. Daar si toos loogu ogaado ama dooro magaalo."
    override val locationFixFailedMsg = "Lama heli karin goobta hadda. Fadlan dooro magaalo ama isku day mar kale."
    override val openLocationSettings = "Fur Dejinta Goobta"
    override val locationPurposeNote = "Markaad oggolaato goobta (Location), app-ku si toos ah ayuu u ogaanayaa magaaladaada si uu u xisaabiyo Qiblada iyo waqtiyada salaadda."
    override val locationPermissionDenied = "Ogolaanshaha goobta waa la diiday. Waad ka dooran kartaa magaalooyinka dunida."
    override val calculationMethod = "Habka Xisaabinta"
    override val asrMadhhabLabel = "Mad-habka Casarka"
    override val asrShafiLabel = "Shaafici / Jumhuur (1x)"
    override val asrHanafiLabel = "Xanafi (2x)"
    override val prayerRemindersLabel = "Ogeysiisyada & Adaanka Salaadda"
    override val prayerRemindersDesc = "Si toos ah ayay u shiddaa Adaanka marka salaad kasta soo gasho (waxaa la joojin karaa mar kasta)."
    override val adhanAudioLabel = "Codka Adaanka"
    override val adhanAudioDefault = "Codka caadiga ah (Dooro MP3 Adaan ah)"
    override val adhanAudioBundled = "Codka Adaanka ee app-ka (offline)"
    override val adhanPickAudio = "Dooro Fayl Adaan (MP3)"
    override val adhanStopPlay = "Jooji Adaanka"
    override val adhanPlayingText = "Adaanka ayaa socda"
    override val adhanSavedMsg = "Codka Adaanka waa la kaydiyay"
    override val adhanRemovedMsg = "Codkii gaarka ahaa waa la tirtiray"
    override val adhanLoadErrorMsg = "Lama soo gelin karin faylka codka"
    override val exactAlarmHint = "Si Adaanku ugu dhaco daqiiqadda saxda ah, fadlan oggolow 'Alarms & reminders'."
    override val exactAlarmButton = "Oggolow Waqtiga Saxda ah"
    override val timezoneLabel = "Aagga Waqtiga (Timezone)"
    override val qiblaBearingLabel = "Jihada Kacbada"
    override val qiblaAligned = "Waxaad u jeeddaa Qiblada"
    override val sensorUnavailableNote = "Dareemaha kombaaska (Magnetometer) lama helin aaladdan. Isticmaal xagasha jihada Qiblada ee kor ku qoran."
    override val compassAccuracyLow = "Saxnaanta Kombaaska: Hooseysa — fadlan hagaaji"
    override val compassAccuracyGood = "Saxnaanta Kombaaska: Wanaagsan"
    override val compassCalibrationHint = "Si aad u saxdo kombaaska, taleefanka u dhaqaaji qaabka lambarka 8 oo ka fogee biraha ama daboolka birlabta leh."
    override val adhkarSomaliNotice = "Xusuusin: Adkaarta hoose waxaa laga soo xigtay xogta rasmiga ah ee Seen-Arabic (Carabi iyo Ingiriisi). Tarjumaad Soomaali oo la xaqiijiyay laguma darin si aan loo alifin nuxur diini ah."
    override val tasbihTapPrompt = "Taabo si aad u tiriso"
    override val tasbihTargetLabel = "Hadafka"
    override val tasbihUnlimitedLabel = "Aan xad lahayn"
    override val tasbihTodayTotalLabel = "Wadarta Maanta"
    override val tasbihCustomDhikr = "Dikri Gaar ah"
    override val tasbihCustomHint = "Qor dikrigaaga..."
    override val tasbihHapticLabel = "Gariirka Taabashada"
    override val resetLabel = "Dib u bilow"
    override val settingsTitle = "Dejinta & Xogta"
    override val settingsSubtitle = "Habee muuqaalka, akhriska, codka & kaydka"
    override val appearanceSectionTitle = "Muuqaalka & Luuqadda"
    override val readingDisplaySectionTitle = "Qaabka Akhriska & Farta"
    override val audioGoalsSectionTitle = "Codka & Hadafka Maalinlaha"
    override val livePreviewLabel = "Horudhac Toos ah"
    override val expandDetails = "Faahfaahin"
    override val languageLabel = "Luuqadda Barnaamijka"
    override val themeLabel = "Muuqaalka (Theme)"
    override val themeDark = "Madow Emerald"
    override val themeLight = "Iftiin Parchment"
    override val themeSystem = "Nidaamka Aaladda"
    override val arabicTextSize = "Cabbirka Qoraalka Carabiga"
    override val translationTextSize = "Cabbirka Tarjumaadda"
    override val backupSectionTitle = "Kaydinta & Soo Celinta (JSON Gudaha)"
    override val backupSectionDesc = "Dhoofi ama soo celi astaamahaaga, xusuus-qorka, qorshaha Khatamka, iyo dejimaha iyadoon wax daruur ah loo dirin."
    override val exportBackup = "Dhoofi Kaydka (JSON)"
    override val importBackup = "Soo Celi Kaydka (JSON)"
    override val backupExportSuccess = "Kaydka JSON si guul leh ayaa loo dhoofiyay"
    override val backupImportSuccess = "Kaydka waa la soo celiyay"
    override val backupError = "Faylka kaydku ma shaqaynayo ama waa khaldan yahay"
    override val dataSourcesTitle = "Ilaha Xogta, Shatiyada & Noocyada"
    override val privacyPolicyTitle = "Siyaasadda Asturnaanta (Gudaha-Koowaad)"
    override val privacyPolicyCommitment = "Balanta Asturnaanta: Nuur Qur’an ma ururiyo xogtaada, ma laha akoonno qasab ah, xayeysiis, ama raadraacayaal saddexaad."
    override val privacyPolicyBody = "1. Xogta Gudaha: Dhammaan astaamahaaga, xusuus-qorkaaga, qorshaha Khatamka, tirinta Tasbiixda, iyo dejimahaagu waxay ku kaydsan yihiin taleefankaaga keliya (Room & DataStore).\n2. Goobta (Ikhtiyaari): Ogolaanshaha goobta qallafsan waxaa loo isticmaalaa keliya gudaha aaladda si loogu xisaabiyo Qiblada iyo waqtiyada salaadda.\n3. Ogeysiisyada (Ikhtiyaari): Haddii aad furto xusuusiyaha salaadda, aaladda ayaa gudaha ka dirta adigoo damin kara mar kasta.\n4. Kaydinta & Soo Celinta: Dhoofinta JSON waxay adeegsataa nidaamka faylasha Android (SAF) mana dirto wax xog ah internet-ka.\n5. Shabakadda (HTTPS keliya): Waxaa loo isticmaalaa keliya marka aad doorato codadka Quraanka (cdn.islamic.network) ama Tafsiirka Ibn Kathiir (api.quran.com)."
    override val loadingData = "Waa la diyaarinayaa 6,236 aayadood ee Qur’aanka..."
    override val dataVerifiedBadge = "La xaqiijiyay: 114 Suuradood • 6,236 Aayadood"
    override val retry = "Isku day mar kale"
    override val close = "Xir"
    override val fajrLabel = "Subax (Fajr)"
    override val sunriseLabel = "Qorrax-soo-bax"
    override val dhuhrLabel = "Duhur (Dhuhr)"
    override val asrLabel = "Casar (Asr)"
    override val maghribLabel = "Maqrib (Maghrib)"
    override val ishaLabel = "Cishe (Isha)"
    override val surahLabel = "Suuradda"
    override val cancelDownload = "Jooji Soo-dejinta"
    override val daysWord = "maalmood"
    override val brandName = "Muslim1"
    override val brandTagline = "Qur’aan • Tafsiir • Duco"
    override val navTafsir = "Tafsiir"
    override val navMore = "Dheeraad"
    override val navProfile = "Akoon"
    override val heroQuote = "“Hanunka dadka…”"
    override val heroQuoteRef = "(2:185)"
    override val readQuranCta = "Akhri Qur’aanka"
    override val keyFeaturesTitle = "Astaamaha Muhiimka ah"
    override val seeAll = "Arag Dhammaan"
    override val tafsirLibraryTitle = "Maktabadda Tafsiirka"
    override val tafsirLibrarySubtitle = "Ibn Kathiir, Al-Muyassar"
    override val audioQuranTitle = "Codka Qur’aanka"
    override val audioQuranSubtitle = "Dhagayso & Soo deji"
    override val prayerTimesTileSubtitle = "Waqtiyo Sax ah"
    override val qiblaDirectionTitle = "Jihada Qiblada"
    override val qiblaDirectionSubtitle = "Hel Qiblada"
    override val adhkarAndDuaTitle = "Adkaar & Duco"
    override val adhkarAndDuaSubtitle = "Xuska Maalinlaha"
    override val readingPlanTileSubtitle = "La soco Horumarka"
    override val popularBadge = "Caanka"
    override val tafsirPromoTitle = "Tafsiir Ibn Kathiir"
    override val tafsirPromoDesc = "Sharaxaad dhammaystiran oo Qur’aanka Kariimka ah."
    override val readTafsirCta = "Akhri Tafsiirka"
    override val yourActivityTitle = "Dhaqdhaqaaqaaga"
    override val lastReadPrefix = "Ugu Dambayntii:"
    override val continueLabel = "Sii Wad"
    override val ayahDetailsTitle = "Faahfaahinta Aayadda"
    override val manzilLabel = "Manzil"
    override val rukuLabel = "Rukuuc"
    override val openFullTafsir = "Fur Tafsiirka Buuxa"
    override val tafsirSearchTitle = "Raadi Tafsiirka"
    override val tafsirSearchHint = "Raadi Al-Muyassar (Carabi), Ibn Kathiir la kaydiyay, ama tixraac sida 2:255"
    override val tafsirDetailsTitle = "Faahfaahinta Tafsiirka"
    override val tafsirAuthorLabel = "Qoraaga & Isha"
    override val tafsirLicenseNotice = "Xogta Tafsiirka waxaa laga soo qaatay ilo la xaqiijiyay keliya; tarjumaad aan jirin lama abuurin."
    override val downloadSurahTafsir = "Soo deji Tafsiirka Suuradda"
    override val tafsirCachedBadge = "Offline La Kaydiyay"
    override val tafsirProgressLabel = "Horumarka Tafsiirka"
    override val moreHubTitle = "Adeegyada & Dejinta"
    override val profileTitle = "Akoonka & Xogta"
    override val authSignInTitle = "Gal ama Samee Akoon Gudaha ah"
    override val authSubtitle = "Xogtaadu waxay ku kaydsan tahay taleefankaaga keliya; waxaa la socda kayd JSON ah."
    override val fullNameLabel = "Magaca oo buuxa"
    override val emailLabel = "Iimaylka (Ikhtiyaari)"
    override val signInCta = "Kaydi & Gal"
    override val signOutCta = "Ka Bax Akoonka"
    override val downloadManagerTitle = "Maamulka Soo-dejinta"
    override val notificationsTitle = "Ogeysiisyada & Xusuusinta"
    override val dailyReminderLabel = "Xusuusinta Akhriska Maalinlaha"
    override val dailyReminderDesc = "Xusuusin maalinle ah oo ku dhiirrigelinaysa hadafkaaga Qur’aanka"
    override val languageSelectionTitle = "Doorashada Luuqadda"
    override val aboutTitle = "Ku saabsan Muslim1"
    override val aboutMission = "Muslim1 (Nuur Qur’an) waa barnaamij Islaami ah oo asturan, degdeg ah, iskuna xira Qur’aanka Kariimka, Tafsiirka la xaqiijiyay, Codadka Qaariyada, Waqtiyada Salaadda, Qiblada, iyo Adkaarta."
    override val prevAyahLabel = "Aayaddii Hore"
    override val nextAyahLabel = "Aayadda Xigta"
}

private object ArabicStrings : AppStrings {
    override val appTitle = "نور القرآن"
    override val navHome = "الرئيسية"
    override val navQuran = "القرآن"
    override val navSearch = "البحث"
    override val navStudy = "المحفوظات"
    override val navTools = "العبادات"
    override val navSettings = "الإعدادات"
    override val greetingMorning = "صباح الخير • السلام عليكم"
    override val greetingAfternoon = "طاب يومكم • السلام عليكم"
    override val greetingEvening = "مساء الخير • السلام عليكم"
    override val continueReading = "متابعة القراءة"
    override val startReading = "ابدأ القراءة"
    override val surahCountSummary = "١١٤ سورة • ٦٬٢٣٦ آية"
    override val khatamProgress = "تقدم الختمة"
    override val readingPlanTitle = "خطة القراءة"
    override val ayahsReadLabel = "آية مقروءة"
    override val dailyGoalTitle = "الهدف اليومي للقراءة"
    override val dailyGoalLabel = "آيات يومياً"
    override val streakDaysLabel = "أيام متواصلة"
    override val worshipOverviewTitle = "ملخص عبادة اليوم"
    override val nextPrayerLabel = "الصلاة القادمة"
    override val nextPrayerIn = "المتبقي"
    override val quickAccess = "وصول سريع"
    override val openAdhkar = "الأذكار"
    override val openTasbih = "المسبحة"
    override val openDuas = "الأدعية"
    override val openQibla = "القبلة"
    override val openPrayerTimes = "الصلاة"
    override val openLibrary = "المكتبة"
    override val browseAllSurahs = "جميع السور"
    override val surahsTitle = "سور القرآن الكريم"
    override val meccan = "مكية"
    override val medinan = "مدنية"
    override val ayahsWord = "آيات"
    override val juzLabel = "الجزء"
    override val pageLabel = "صفحة"
    override val hizbLabel = "الحزب"
    override val sajdahLabel = "سجدة"
    override val filterAll = "الكل"
    override val filterOffline = "محفوظة"
    override val favoritesLabel = "المفضلة"
    override val downloadSurahAudio = "تحميل صوت السورة"
    override val downloadedOffline = "متاح بدون إنترنت"
    override val downloading = "جاري التحميل..."
    override val deleteOfflineAudio = "حذف الصوت المحفوظ"
    override val tajweedColors = "ألوان التجويد"
    override val tajweedGuideTitle = "دليل أحكام التجويد"
    override val somaliTranslation = "الترجمة الصومالية (محمود عبده)"
    override val englishTranslation = "الترجمة الإنجليزية (صحيح إنترناشونال)"
    override val tafsirTitle = "تفسير الآية"
    override val tafsirMuyassarLabel = "التفسير الميسر (مجمع الملك فهد - محلي)"
    override val tafsirIbnKathirLabel = "تفسير ابن كثير (إنجليزي - عبر الإنترنت)"
    override val loadOnlineTafsir = "تحميل تفسير ابن كثير"
    override val onlineTafsirError = "تعذر تحميل التفسير. تحقق من الاتصال بالإنترنت."
    override val copyTafsir = "نسخ التفسير"
    override val copyAyah = "نسخ الآية"
    override val shareAyah = "مشاركة الآية"
    override val copiedToClipboard = "تم النسخ إلى الحافظة"
    override val jumpToAyah = "انتقال لآية"
    override val prevSurah = "السورة السابقة"
    override val nextSurah = "السورة التالية"
    override val readingThemeLabel = "سمة القراءة"
    override val readingThemeDefault = "افتراضي"
    override val readingThemeEmerald = "الزمرد الليلي"
    override val readingThemeSepia = "ورق دافئ (Sepia)"
    override val readingThemeAmoled = "أسود AMOLED"
    override val readingThemeParchment = "رقّ نهاراً"
    override val playSurah = "تشغيل السورة"
    override val playAyah = "تشغيل الآية"
    override val pause = "إيقاف مؤقت"
    override val repeatOff = "التكرار: إيقاف"
    override val repeatAyah = "تكرار الآية"
    override val repeatSurah = "تكرار السورة"
    override val playbackSpeedLabel = "سرعة التلاوة"
    override val openFullPlayer = "فتح المشغل الكامل"
    override val nowPlayingLabel = "يُتلى الآن"
    override val reciterLabel = "القارئ"
    override val bookmarkAdded = "تم حفظ العلامة المرجعية"
    override val bookmarkRemoved = "تمت إزالة العلامة المرجعية"
    override val addNote = "إضافة ملاحظة"
    override val editNote = "تعديل الملاحظة"
    override val noteTitleHint = "عنوان الملاحظة"
    override val noteBodyHint = "اكتب تأملاتك أو ملاحظاتك..."
    override val save = "حفظ"
    override val cancel = "إلغاء"
    override val delete = "حذف"
    override val markAsLastRead = "تعيين كآخر موضع قراءة"
    override val searchPlaceholder = "ابحث عن سورة أو 2:255 أو كلمة..."
    override val searchHint = "أدخل رقم السورة، أو رقم الآية مثل 2:255، أو كلمة عربية أو صومالية أو إنجليزية."
    override val searchEmpty = "ابدأ البحث للوصول إلى السور والآيات."
    override val searchNoResults = "لم يتم العثور على نتائج مطابقة."
    override val searchJumpTip = "أمثلة: 2:255 • الكهف • رحمة • Mercy"
    override val bookmarksTab = "العلامات"
    override val notesTab = "الملاحظات"
    override val plansTab = "الختمة"
    override val offlineTab = "المحفوظات"
    override val noBookmarksYet = "لا توجد آيات محفوظة بعد."
    override val noNotesYet = "لا توجد ملاحظات شخصية بعد."
    override val noOfflineAudioYet = "لم يتم تحميل أي تلاوة للاستماع دون إنترنت."
    override val createReadingPlan = "إنشاء خطة جديدة"
    override val planDaysLabel = "مدة الختمة (أيام)"
    override val dailyTargetLabel = "الورد اليومي"
    override val resetKhatam = "إعادة ضبط الختمة"
    override val prayerTimesTitle = "مواقيت الصلاة"
    override val qiblaTitle = "اتجاه القبلة"
    override val hijriCalendarTitle = "التقويم الهجري"
    override val adhkarTitle = "أذكار الصباح والمساء"
    override val tasbihTitle = "المسبحة والذكر"
    override val quranicDuasTitle = "الأدعية القرآنية (ربنا)"
    override val morningAdhkar = "الصباح"
    override val eveningAdhkar = "المساء"
    override val bothAdhkar = "الصباح والمساء"
    override val completedLabel = "مكتمل"
    override val prayerVerificationNotice = "تنبيه: هذه المواقيت محسوبة فلكياً. يُرجى التحقق من مواقيت المسجد المحلي أو التقويم الرسمي لمدينتك."
    override val selectCity = "مدن العالم"
    override val worldCitiesSubtitle = "اختر أي مدينة في العالم"
    override val searchCityPlaceholder = "ابحث عن أي مدينة أو دولة في العالم..."
    override val allRegionsLabel = "الكل"
    override val regionSomaliaHorn = "الصومال والقرن"
    override val regionAfrica = "أفريقيا"
    override val regionMiddleEast = "الشرق الأوسط"
    override val regionEurope = "أوروبا"
    override val regionAmericas = "الأمريكتان"
    override val regionAsiaOceania = "آسيا وأوقيانوسيا"
    override val noCitiesFound = "لم يتم العثور على مدينة. جرّب كتابة اسم آخر."
    override val searchingWorldCities = "جاري البحث في مدن العالم..."
    override val locationSectionTitle = "الموقع وطريقة الحساب"
    override val currentLocationLabel = "الموقع النشط حالياً"
    override val gpsLocationBadge = "تحديد تلقائي"
    override val manualCityBadge = "مدينة محددة"
    override val useDeviceLocation = "تحديد الموقع تلقائياً"
    override val locatingProgress = "جاري تحديد موقعك تلقائياً..."
    override val locationUpdatedMsg = "تم تحديث الموقع بنجاح"
    override val locationProviderDisabledMsg = "خدمة الموقع معطلة على الجهاز. فعّل الموقع للتحديد التلقائي أو اختر مدينة."
    override val locationFixFailedMsg = "تعذر الحصول على الموقع حالياً. يرجى اختيار مدينة من القائمة."
    override val openLocationSettings = "فتح إعدادات الموقع"
    override val locationPurposeNote = "عند السماح بإذن الموقع، يتعرف التطبيق تلقائياً على مدينتك لحساب القبلة ومواقيت الصلاة محلياً."
    override val locationPermissionDenied = "تم رفض إذن الموقع. يمكنك اختيار أي مدينة من مدن العالم."
    override val calculationMethod = "طريقة الحساب"
    override val asrMadhhabLabel = "مذهب صلاة العصر"
    override val asrShafiLabel = "الشافعي / الجمهور (1x)"
    override val asrHanafiLabel = "الحنفي (2x)"
    override val prayerRemindersLabel = "تنبيهات الأذان والصلاة (محلية)"
    override val prayerRemindersDesc = "تشغّل الأذان تلقائياً عند دخول كل صلاة ويمكنك إيقافها في أي وقت."
    override val adhanAudioLabel = "صوت الأذان"
    override val adhanAudioDefault = "النغمة الافتراضية (اختر ملف أذان MP3)"
    override val adhanAudioBundled = "صوت الأذان داخل التطبيق (دون اتصال)"
    override val adhanPickAudio = "اختر ملف أذان (MP3)"
    override val adhanStopPlay = "إيقاف الأذان"
    override val adhanPlayingText = "الأذان قيد التشغيل"
    override val adhanSavedMsg = "تم حفظ صوت الأذان بنجاح"
    override val adhanRemovedMsg = "تمت إزالة ملف الأذان المخصص"
    override val adhanLoadErrorMsg = "تعذر قراءة الملف الصوتي"
    override val exactAlarmHint = "لضمان انطلاق الأذان في الوقت الدقيق، فعّل إذن التنبيهات الدقيقة."
    override val exactAlarmButton = "تفعيل الوقت الدقيق"
    override val timezoneLabel = "المنطقة الزمنية"
    override val qiblaBearingLabel = "زاوية الكعبة المشرفة"
    override val qiblaAligned = "أنت متجه نحو القبلة"
    override val sensorUnavailableNote = "مستشعر البوصلة غير متوفر على هذا الجهاز. استخدم زاوية القبلة الموضحة أعلاه."
    override val compassAccuracyLow = "دقة البوصلة منخفضة — يُنصح بالمعايرة"
    override val compassAccuracyGood = "دقة البوصلة: جيدة"
    override val compassCalibrationHint = "لمعايرة البوصلة، حرّك الهاتف على شكل رقم 8 وأبعده عن المعادن والأغطية المغناطيسية."
    override val adhkarSomaliNotice = "ملاحظة: الأذكار متوفرة باللغتين العربية والإنجليزية من مصدر موثق (Seen-Arabic)."
    override val tasbihTapPrompt = "اضغط للتسبيح"
    override val tasbihTargetLabel = "الهدف"
    override val tasbihUnlimitedLabel = "بلا حد"
    override val tasbihTodayTotalLabel = "مجموع اليوم"
    override val tasbihCustomDhikr = "ذكر مخصص"
    override val tasbihCustomHint = "اكتب الذكر..."
    override val tasbihHapticLabel = "اهتزاز اللمس"
    override val resetLabel = "تصفير"
    override val settingsTitle = "الإعدادات والمصادر"
    override val settingsSubtitle = "تخصيص المظهر والقراءة والتلاوة والنسخ الاحتياطي"
    override val appearanceSectionTitle = "المظهر واللغة"
    override val readingDisplaySectionTitle = "عرض المصحف والخطوط"
    override val audioGoalsSectionTitle = "التلاوة والهدف اليومي"
    override val livePreviewLabel = "معاينة مباشرة"
    override val expandDetails = "التفاصيل"
    override val languageLabel = "لغة التطبيق"
    override val themeLabel = "المظهر"
    override val themeDark = "الزمردي الداكن"
    override val themeLight = "المضيء الدافئ"
    override val themeSystem = "نظام الجهاز"
    override val arabicTextSize = "حجم الخط العربي"
    override val translationTextSize = "حجم خط الترجمة"
    override val backupSectionTitle = "النسخ الاحتياطي والاستعادة (JSON محلي)"
    override val backupSectionDesc = "صدّر علاماتك وملاحظاتك وخطط الختمة وإعداداتك محلياً أو استعدها دون أي خوادم خارجية."
    override val exportBackup = "تصدير نسخة احتياطية (JSON)"
    override val importBackup = "استيراد نسخة احتياطية (JSON)"
    override val backupExportSuccess = "تم تصدير النسخة الاحتياطية بنجاح"
    override val backupImportSuccess = "تمت استعادة البيانات بنجاح"
    override val backupError = "تعذر قراءة ملف النسخة الاحتياطية"
    override val dataSourcesTitle = "مصادر البيانات والتراخيص"
    override val privacyPolicyTitle = "سياسة الخصوصية (محلي أولاً)"
    override val privacyPolicyCommitment = "التزام الخصوصية: لا يجمع تطبيق نور القرآن بيانات شخصية ولا يحتوي على إعلانات أو متتبعات."
    override val privacyPolicyBody = "١. التخزين المحلي: تبقى العلامات والملاحظات وخطط الختمة وعدّاد التسبيح والإعدادات محفوظة محلياً على جهازك فقط (Room وDataStore).\n٢. الموقع الاختياري: يُستخدم داخل الجهاز فقط لحساب القبلة ومواقيت الصلاة عند السماح بذلك.\n٣. التنبيهات الاختيارية: تُجدول محلياً على الجهاز ويمكن تعطيلها في أي وقت.\n٤. النسخ الاحتياطي: يتم التصدير والاستيراد عبر منتقي الملفات الآمن في أندرويد دون رفع أي بيانات.\n٥. الشبكة (HTTPS فقط): تُستخدم فقط عند بث أو تحميل التلاوات (cdn.islamic.network) أو تفسير ابن كثير (api.quran.com)."
    override val loadingData = "جاري تحضير ٦٬٢٣٦ آية من المصحف الشريف..."
    override val dataVerifiedBadge = "تم التحقق: ١١٤ سورة • ٦٬٢٣٦ آية"
    override val retry = "إعادة المحاولة"
    override val close = "إغلاق"
    override val fajrLabel = "الفجر"
    override val sunriseLabel = "الشروق"
    override val dhuhrLabel = "الظهر"
    override val asrLabel = "العصر"
    override val maghribLabel = "المغرب"
    override val ishaLabel = "العشاء"
    override val surahLabel = "سورة"
    override val cancelDownload = "إلغاء التحميل"
    override val daysWord = "أيام"
    override val brandName = "Muslim1"
    override val brandTagline = "قرآن • تفسير • دعاء"
    override val navTafsir = "التفسير"
    override val navMore = "المزيد"
    override val navProfile = "الملف"
    override val heroQuote = "«هُدًى لِّلنَّاسِ...»"
    override val heroQuoteRef = "(٢:١٨٥)"
    override val readQuranCta = "اقرأ القرآن"
    override val keyFeaturesTitle = "المزايا الرئيسية"
    override val seeAll = "عرض الكل"
    override val tafsirLibraryTitle = "مكتبة التفسير"
    override val tafsirLibrarySubtitle = "ابن كثير والميسر"
    override val audioQuranTitle = "تلاوة القرآن"
    override val audioQuranSubtitle = "استماع وتحميل"
    override val prayerTimesTileSubtitle = "مواقيت دقيقة"
    override val qiblaDirectionTitle = "اتجاه القبلة"
    override val qiblaDirectionSubtitle = "تحديد القبلة"
    override val adhkarAndDuaTitle = "الأذكار والدعاء"
    override val adhkarAndDuaSubtitle = "أذكار اليوم"
    override val readingPlanTileSubtitle = "تتبع تقدمك"
    override val popularBadge = "الأكثر قراءة"
    override val tafsirPromoTitle = "تفسير ابن كثير"
    override val tafsirPromoDesc = "تفسير شامل وميسر لمعاني القرآن الكريم."
    override val readTafsirCta = "اقرأ التفسير"
    override val yourActivityTitle = "نشاطك"
    override val lastReadPrefix = "آخر قراءة:"
    override val continueLabel = "متابعة"
    override val ayahDetailsTitle = "تفاصيل الآية"
    override val manzilLabel = "المنزل"
    override val rukuLabel = "الركوع"
    override val openFullTafsir = "فتح التفسير الكامل"
    override val tafsirSearchTitle = "البحث في التفسير"
    override val tafsirSearchHint = "ابحث في التفسير الميسر أو ابن كثير المحفوظ أو برقم الآية مثل 2:255"
    override val tafsirDetailsTitle = "معلومات التفسير والمصدر"
    override val tafsirAuthorLabel = "المؤلف والمصدر"
    override val tafsirLicenseNotice = "نصوص التفسير من مصادر موثقة فقط، ولا يتم اختراع تراجم غير متوفرة."
    override val downloadSurahTafsir = "تحميل تفسير السورة"
    override val tafsirCachedBadge = "محفوظ دون إنترنت"
    override val tafsirProgressLabel = "تقدم قراءة التفسير"
    override val moreHubTitle = "المزيد والأدوات"
    override val profileTitle = "الملف الشخصي"
    override val authSignInTitle = "تسجيل الدخول أو إنشاء ملف محلي"
    override val authSubtitle = "تُحفظ بياناتك محلياً على جهازك أولاً مع إمكانية التصدير والاستيراد عبر JSON."
    override val fullNameLabel = "الاسم الكامل"
    override val emailLabel = "البريد الإلكتروني (اختياري)"
    override val signInCta = "حفظ وتسجيل الدخول"
    override val signOutCta = "تسجيل الخروج"
    override val downloadManagerTitle = "مدير التحميلات"
    override val notificationsTitle = "الإشعارات والتنبيهات"
    override val dailyReminderLabel = "تذكير الورد اليومي"
    override val dailyReminderDesc = "تذكير محلي لمتابعة هدفك اليومي من القرآن"
    override val languageSelectionTitle = "اختيار اللغة"
    override val aboutTitle = "حول Muslim1"
    override val aboutMission = "Muslim1 (نور القرآن) تطبيق إسلامي متكامل يركز على الخصوصية وسهولة القراءة والتفسير الموثوق والتلاوات ومواقيت الصلاة والقبلة والأذكار."
    override val prevAyahLabel = "الآية السابقة"
    override val nextAyahLabel = "الآية التالية"
}

private object EnglishStrings : AppStrings {
    override val appTitle = "Nuur Qur’an"
    override val navHome = "Home"
    override val navQuran = "Qur’an"
    override val navSearch = "Search"
    override val navStudy = "Library"
    override val navTools = "Worship"
    override val navSettings = "Settings"
    override val greetingMorning = "Good Morning • Assalamu Alaikum"
    override val greetingAfternoon = "Peace Be Upon You • Assalamu Alaikum"
    override val greetingEvening = "Good Evening • Assalamu Alaikum"
    override val continueReading = "Continue Reading"
    override val startReading = "Start Reading"
    override val surahCountSummary = "114 Surahs • 6,236 Ayahs"
    override val khatamProgress = "Khatam Progress"
    override val readingPlanTitle = "Reading Plan"
    override val ayahsReadLabel = "ayahs read"
    override val dailyGoalTitle = "Daily Qur’an Goal"
    override val dailyGoalLabel = "Daily Ayahs"
    override val streakDaysLabel = "day streak"
    override val worshipOverviewTitle = "Today’s Worship Overview"
    override val nextPrayerLabel = "Next Prayer"
    override val nextPrayerIn = "Starts in"
    override val quickAccess = "Quick Access"
    override val openAdhkar = "Adhkar"
    override val openTasbih = "Tasbih"
    override val openDuas = "Duas"
    override val openQibla = "Qibla"
    override val openPrayerTimes = "Prayers"
    override val openLibrary = "Library"
    override val browseAllSurahs = "All Surahs"
    override val surahsTitle = "Surahs of the Qur’an"
    override val meccan = "Makki"
    override val medinan = "Madani"
    override val ayahsWord = "Ayahs"
    override val juzLabel = "Juz"
    override val pageLabel = "Page"
    override val hizbLabel = "Hizb"
    override val sajdahLabel = "Sajdah"
    override val filterAll = "All"
    override val filterOffline = "Offline"
    override val favoritesLabel = "Favorites"
    override val downloadSurahAudio = "Download Surah Audio"
    override val downloadedOffline = "Available offline"
    override val downloading = "Downloading..."
    override val deleteOfflineAudio = "Delete Offline Audio"
    override val tajweedColors = "Tajweed Colors"
    override val tajweedGuideTitle = "Tajweed Rules Guide"
    override val somaliTranslation = "Somali Translation (Abduh)"
    override val englishTranslation = "English Translation (Saheeh Int.)"
    override val tafsirTitle = "Ayah Tafsir"
    override val tafsirMuyassarLabel = "Tafsir Al-Muyassar (Arabic - Offline)"
    override val tafsirIbnKathirLabel = "Tafsir Ibn Kathir (English - Online)"
    override val loadOnlineTafsir = "Load Ibn Kathir Tafsir"
    override val onlineTafsirError = "Could not load online tafsir. Check HTTPS connectivity."
    override val copyTafsir = "Copy Tafsir"
    override val copyAyah = "Copy Ayah"
    override val shareAyah = "Share Ayah"
    override val copiedToClipboard = "Copied to clipboard"
    override val jumpToAyah = "Jump to Ayah"
    override val prevSurah = "Prev Surah"
    override val nextSurah = "Next Surah"
    override val readingThemeLabel = "Reading Theme"
    override val readingThemeDefault = "Default"
    override val readingThemeEmerald = "Emerald Night"
    override val readingThemeSepia = "Warm Sepia"
    override val readingThemeAmoled = "AMOLED Black"
    override val readingThemeParchment = "Classic Parchment"
    override val playSurah = "Play Surah"
    override val playAyah = "Play Ayah"
    override val pause = "Pause"
    override val repeatOff = "Repeat: Off"
    override val repeatAyah = "Repeat Ayah"
    override val repeatSurah = "Repeat Surah"
    override val playbackSpeedLabel = "Playback Speed"
    override val openFullPlayer = "Expand Audio Player"
    override val nowPlayingLabel = "Now Playing"
    override val reciterLabel = "Reciter"
    override val bookmarkAdded = "Bookmark saved"
    override val bookmarkRemoved = "Bookmark removed"
    override val addNote = "Add Note"
    override val editNote = "Edit Note"
    override val noteTitleHint = "Note title"
    override val noteBodyHint = "Write your reflection or study note..."
    override val save = "Save"
    override val cancel = "Cancel"
    override val delete = "Delete"
    override val markAsLastRead = "Set as Last Read"
    override val searchPlaceholder = "Search surah, 2:255, or keyword..."
    override val searchHint = "Enter a surah number, ayah reference like 2:255, or an Arabic, Somali, or English keyword."
    override val searchEmpty = "Start typing to search surahs and ayahs."
    override val searchNoResults = "No matching verses or surahs found."
    override val searchJumpTip = "Examples: 2:255 • Al-Kahf • Naxariis • Mercy"
    override val bookmarksTab = "Bookmarks"
    override val notesTab = "Notes"
    override val plansTab = "Khatam"
    override val offlineTab = "Offline"
    override val noBookmarksYet = "No bookmarked ayahs yet."
    override val noNotesYet = "No personal notes yet."
    override val noOfflineAudioYet = "No surah audio downloaded for offline playback yet."
    override val createReadingPlan = "Create Reading Plan"
    override val planDaysLabel = "Khatam duration (days)"
    override val dailyTargetLabel = "Daily target"
    override val resetKhatam = "Reset Khatam Progress"
    override val prayerTimesTitle = "Prayer Times"
    override val qiblaTitle = "Qibla Compass"
    override val hijriCalendarTitle = "Hijri Calendar"
    override val adhkarTitle = "Morning & Evening Adhkar"
    override val tasbihTitle = "Digital Tasbih"
    override val quranicDuasTitle = "Qur’anic Duas (Rabbana)"
    override val morningAdhkar = "Morning"
    override val eveningAdhkar = "Evening"
    override val bothAdhkar = "Morning & Evening"
    override val completedLabel = "Completed"
    override val prayerVerificationNotice = "Notice: Prayer times are astronomically calculated. Always verify against your local masjid or community timetable."
    override val selectCity = "World Cities"
    override val worldCitiesSubtitle = "Choose any city across the globe"
    override val searchCityPlaceholder = "Search any city or country worldwide..."
    override val allRegionsLabel = "All"
    override val regionSomaliaHorn = "Somalia & Horn"
    override val regionAfrica = "Africa"
    override val regionMiddleEast = "Middle East"
    override val regionEurope = "Europe"
    override val regionAmericas = "Americas"
    override val regionAsiaOceania = "Asia & Oceania"
    override val noCitiesFound = "No matching city found. Try another name."
    override val searchingWorldCities = "Searching world cities..."
    override val locationSectionTitle = "Location & Calculation Settings"
    override val currentLocationLabel = "Active Location"
    override val gpsLocationBadge = "Auto-Detected"
    override val manualCityBadge = "Selected City"
    override val useDeviceLocation = "Detect My Location"
    override val locatingProgress = "Automatically detecting your location..."
    override val locationUpdatedMsg = "Location updated"
    override val locationProviderDisabledMsg = "Device Location Services are turned off. Turn on Location for automatic detection or pick a city."
    override val locationFixFailedMsg = "Could not detect location right now. Please select a city or retry."
    override val openLocationSettings = "Location Settings"
    override val locationPurposeNote = "When location permission is granted, the app automatically detects your city on-device to compute Qibla direction and prayer times."
    override val locationPermissionDenied = "Location permission denied. You can choose any city worldwide."
    override val calculationMethod = "Calculation Method"
    override val asrMadhhabLabel = "Asr Madhhab"
    override val asrShafiLabel = "Shafi'i / Standard (1x)"
    override val asrHanafiLabel = "Hanafi (2x)"
    override val prayerRemindersLabel = "Prayer Reminders & Adhan"
    override val prayerRemindersDesc = "Automatically plays Adhan with a Stop control for each daily prayer."
    override val adhanAudioLabel = "Adhan Audio"
    override val adhanAudioDefault = "Default chime (Pick an Adhan MP3)"
    override val adhanAudioBundled = "In-app Adhan audio (offline)"
    override val adhanPickAudio = "Pick Adhan MP3"
    override val adhanStopPlay = "Stop Adhan"
    override val adhanPlayingText = "Adhan is playing"
    override val adhanSavedMsg = "Custom Adhan audio saved"
    override val adhanRemovedMsg = "Custom Adhan audio cleared"
    override val adhanLoadErrorMsg = "Could not load selected audio file"
    override val exactAlarmHint = "For exact-minute Adhan timing, allow 'Alarms & reminders' permission."
    override val exactAlarmButton = "Allow Exact Timing"
    override val timezoneLabel = "Timezone"
    override val qiblaBearingLabel = "Qibla Bearing"
    override val qiblaAligned = "Facing Qibla"
    override val sensorUnavailableNote = "Compass magnetometer sensor unavailable on this device. Use the calculated Qibla bearing above."
    override val compassAccuracyLow = "Compass accuracy is low — calibration recommended"
    override val compassAccuracyGood = "Compass accuracy: Good"
    override val compassCalibrationHint = "Move your phone in a figure-8 motion and keep away from metal cases or magnets to calibrate."
    override val adhkarSomaliNotice = "Note: Adhkar entries come from the verified MIT-licensed Seen-Arabic dataset (Arabic & English). Somali translation is omitted rather than fabricated."
    override val tasbihTapPrompt = "Tap to count"
    override val tasbihTargetLabel = "Target"
    override val tasbihUnlimitedLabel = "Unlimited"
    override val tasbihTodayTotalLabel = "Today’s Total"
    override val tasbihCustomDhikr = "Custom Dhikr"
    override val tasbihCustomHint = "Enter Dhikr text..."
    override val tasbihHapticLabel = "Haptic Vibration"
    override val resetLabel = "Reset"
    override val settingsTitle = "Settings & Data"
    override val settingsSubtitle = "Customize appearance, reading, audio & backup"
    override val appearanceSectionTitle = "Appearance & Language"
    override val readingDisplaySectionTitle = "Reading & Typography"
    override val audioGoalsSectionTitle = "Recitation & Daily Goal"
    override val livePreviewLabel = "Live Preview"
    override val expandDetails = "Details"
    override val languageLabel = "App Language"
    override val themeLabel = "Appearance"
    override val themeDark = "Emerald Dark"
    override val themeLight = "Parchment Light"
    override val themeSystem = "System Default"
    override val arabicTextSize = "Arabic Text Size"
    override val translationTextSize = "Translation Text Size"
    override val backupSectionTitle = "Local Backup & Restore (JSON)"
    override val backupSectionDesc = "Export or restore bookmarks, personal notes, Khatam plans, and reading settings locally using Android's file picker."
    override val exportBackup = "Export Backup (JSON)"
    override val importBackup = "Import Backup (JSON)"
    override val backupExportSuccess = "Local backup exported successfully"
    override val backupImportSuccess = "Backup restored successfully"
    override val backupError = "Invalid or unreadable backup JSON file"
    override val dataSourcesTitle = "Data Sources, Licenses & Versions"
    override val privacyPolicyTitle = "Privacy Policy (Local-First)"
    override val privacyPolicyCommitment = "Privacy Commitment: Nuur Qur’an collects zero personal analytics and includes no ads, trackers, or forced accounts."
    override val privacyPolicyBody = "1. Local-First Data: Bookmarks, personal notes, Khatam plans, Tasbih counts, and preferences stay exclusively on your device (Room & DataStore).\n2. Optional Location: Coarse location is processed strictly on-device for Qibla bearing and prayer calculations if you choose to grant it.\n3. Optional Prayer Reminders: Scheduled locally via Android AlarmManager only when enabled by you.\n4. Local Backups: JSON export and import use Android's zero-permission file picker (SAF) with zero cloud transmission.\n5. Network (HTTPS Only): Used solely on demand to stream/download audio recitations (cdn.islamic.network) and optional Ibn Kathir tafsir (api.quran.com)."
    override val loadingData = "Preparing 6,236 verified Qur’an ayahs..."
    override val dataVerifiedBadge = "Verified: 114 Surahs • 6,236 Ayahs"
    override val retry = "Retry"
    override val close = "Close"
    override val fajrLabel = "Fajr"
    override val sunriseLabel = "Sunrise"
    override val dhuhrLabel = "Dhuhr"
    override val asrLabel = "Asr"
    override val maghribLabel = "Maghrib"
    override val ishaLabel = "Isha"
    override val surahLabel = "Surah"
    override val cancelDownload = "Cancel Download"
    override val daysWord = "days"
    override val brandName = "Muslim1"
    override val brandTagline = "Qur’an • Tafsir • Du'a"
    override val navTafsir = "Tafsir"
    override val navMore = "More"
    override val navProfile = "Profile"
    override val heroQuote = "“A guidance for mankind…”"
    override val heroQuoteRef = "(2:185)"
    override val readQuranCta = "Read Qur’an"
    override val keyFeaturesTitle = "Key Features"
    override val seeAll = "See All"
    override val tafsirLibraryTitle = "Tafsir Library"
    override val tafsirLibrarySubtitle = "Ibn Kathir, Al-Muyassar & more"
    override val audioQuranTitle = "Audio Qur’an"
    override val audioQuranSubtitle = "Listen & Download"
    override val prayerTimesTileSubtitle = "Accurate Times"
    override val qiblaDirectionTitle = "Qibla Direction"
    override val qiblaDirectionSubtitle = "Find Qibla"
    override val adhkarAndDuaTitle = "Adhkar & Du'a"
    override val adhkarAndDuaSubtitle = "Daily Remembrance"
    override val readingPlanTileSubtitle = "Track Your Progress"
    override val popularBadge = "Popular"
    override val tafsirPromoTitle = "Tafsir Ibn Kathir"
    override val tafsirPromoDesc = "A comprehensive explanation of the Qur’an."
    override val readTafsirCta = "Read Tafsir"
    override val yourActivityTitle = "Your Activity"
    override val lastReadPrefix = "Last Read:"
    override val continueLabel = "Continue"
    override val ayahDetailsTitle = "Ayah Details"
    override val manzilLabel = "Manzil"
    override val rukuLabel = "Ruku"
    override val openFullTafsir = "Open Full Tafsir"
    override val tafsirSearchTitle = "Tafsir Search"
    override val tafsirSearchHint = "Search Al-Muyassar (Arabic), cached Ibn Kathir (English), or 2:255"
    override val tafsirDetailsTitle = "Tafsir Details & Source"
    override val tafsirAuthorLabel = "Author & Source"
    override val tafsirLicenseNotice = "Tafsir texts come strictly from verified sources; unavailable translations are never fabricated."
    override val downloadSurahTafsir = "Download Surah Tafsir"
    override val tafsirCachedBadge = "Cached Offline"
    override val tafsirProgressLabel = "Tafsir Reading Progress"
    override val moreHubTitle = "More & Utilities"
    override val profileTitle = "User Profile"
    override val authSignInTitle = "Sign In & Local Registration"
    override val authSubtitle = "Local-first profile stored privately on your device, with optional JSON backup & restore."
    override val fullNameLabel = "Full Name"
    override val emailLabel = "Email (Optional)"
    override val signInCta = "Save & Sign In"
    override val signOutCta = "Sign Out"
    override val downloadManagerTitle = "Download Manager"
    override val notificationsTitle = "Notifications"
    override val dailyReminderLabel = "Daily Reading Reminder"
    override val dailyReminderDesc = "Local encouragement reminder for your daily Qur’an reading goal"
    override val languageSelectionTitle = "Language Selection"
    override val aboutTitle = "About Muslim1"
    override val aboutMission = "Muslim1 (Nuur Qur’an) is a local-first, privacy-respecting Islamic companion uniting the verified Holy Qur’an, authentic Tafsir, audio recitations, prayer times, Qibla, and daily Adhkar."
    override val prevAyahLabel = "Prev Ayah"
    override val nextAyahLabel = "Next Ayah"
}

fun stringsFor(lang: AppLanguage): AppStrings = when (lang) {
    AppLanguage.SOMALI -> SomaliStrings
    AppLanguage.ARABIC -> ArabicStrings
    AppLanguage.ENGLISH -> EnglishStrings
}
