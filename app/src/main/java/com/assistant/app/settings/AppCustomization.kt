
package com.example.aiapp.settings

enum class AppTheme {
    LIGHT,
    DARK,
    NEON,
    GALAXY,
    NATURE,
    PINK,
    CUSTOM
}

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

data class LanguageOption(
    val code: String,
    val name: String,
    val nativeName: String,
    val region: String
)

object AppLanguageCatalog {

    val indianLanguages = listOf(
        LanguageOption("hi", "Hindi", "हिन्दी", "India"),
        LanguageOption("gu", "Gujarati", "ગુજરાતી", "India"),
        LanguageOption("mr", "Marathi", "मराठी", "India"),
        LanguageOption("bn", "Bengali", "বাংলা", "India"),
        LanguageOption("pa", "Punjabi", "ਪੰਜਾਬੀ", "India"),
        LanguageOption("ta", "Tamil", "தமிழ்", "India"),
        LanguageOption("te", "Telugu", "తెలుగు", "India"),
        LanguageOption("kn", "Kannada", "ಕನ್ನಡ", "India"),
        LanguageOption("ml", "Malayalam", "മലയാളം", "India"),
        LanguageOption("or", "Odia", "ଓଡ଼ିଆ", "India"),
        LanguageOption("as", "Assamese", "অসমীয়া", "India"),
        LanguageOption("ur", "Urdu", "اردو", "India"),
        LanguageOption("sa", "Sanskrit", "संस्कृतम्", "India"),
        LanguageOption("kok", "Konkani", "कोंकणी", "India"),
        LanguageOption("mni", "Manipuri", "মৈতৈলোন্", "India"),
        LanguageOption("ne", "Nepali", "नेपाली", "India"),
        LanguageOption("brx", "Bodo", "बड़ो", "India"),
        LanguageOption("doi", "Dogri", "डोगरी", "India"),
        LanguageOption("sat", "Santali", "ᱥᱟᱱᱛᱟᱲᱤ", "India"),
        LanguageOption("ks", "Kashmiri", "कॉशुर", "India"),
        LanguageOption("mai", "Maithili", "मैथिली", "India"),
        LanguageOption("sd", "Sindhi", "سنڌي", "India")
    )

    val internationalLanguages = listOf(
        LanguageOption("en", "English", "English", "International"),
        LanguageOption("es", "Spanish", "Español", "International"),
        LanguageOption("fr", "French", "Français", "International"),
        LanguageOption("de", "German", "Deutsch", "International"),
        LanguageOption("pt", "Portuguese", "Português", "International"),
        LanguageOption("ar", "Arabic", "العربية", "International"),
        LanguageOption("zh", "Chinese", "中文", "International"),
        LanguageOption("ja", "Japanese", "日本語", "International"),
        LanguageOption("ko", "Korean", "한국어", "International"),
        LanguageOption("ru", "Russian", "Русский", "International"),
        LanguageOption("it", "Italian", "Italiano", "International"),
        LanguageOption("tr", "Turkish", "Türkçe", "International"),
        LanguageOption("id", "Indonesian", "Bahasa Indonesia", "International"),
        LanguageOption("th", "Thai", "ไทย", "International"),
        LanguageOption("vi", "Vietnamese", "Tiếng Việt", "International"),
        LanguageOption("nl", "Dutch", "Nederlands", "International"),
        LanguageOption("pl", "Polish", "Polski", "International")
    )

    val allLanguages =
        indianLanguages + internationalLanguages
}

data class VoiceSettings(
    val voiceName: String = "",
    val speed: Float = 1.0f,
    val pitch: Float = 1.0f,
    val volume: Float = 1.0f,
    val enabled: Boolean = true
)

data class AppCustomization(
    val selectedLanguage: String = "en",
    val selectedTheme: AppTheme = AppTheme.DARK,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val kittuVoice: VoiceSettings = VoiceSettings(),
    val kittyVoice: VoiceSettings = VoiceSettings(),
    val soundEnabled: Boolean = true,
    val musicEnabled: Boolean = true,
    val customBackground: String? = null
)

object AppCustomizationDefaults {

    val settings = AppCustomization()
}

