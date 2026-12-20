
package com.example.aiapp.settings

import android.content.Context

class AppSettingsStore(context: Context) {

    private val preferences = context.getSharedPreferences(
        "ai_assistant_settings",
        Context.MODE_PRIVATE
    )

    fun save(settings: AppCustomization) {
        preferences.edit().apply {

            putString("language", settings.selectedLanguage)
            putString("theme", settings.selectedTheme.name)
            putString("theme_mode", settings.themeMode.name)

            putString("kittu_voice_name", settings.kittuVoice.voiceName)
            putFloat("kittu_speed", settings.kittuVoice.speed)
            putFloat("kittu_pitch", settings.kittuVoice.pitch)
            putFloat("kittu_volume", settings.kittuVoice.volume)
            putBoolean("kittu_enabled", settings.kittuVoice.enabled)

            putString("kitty_voice_name", settings.kittyVoice.voiceName)
            putFloat("kitty_speed", settings.kittyVoice.speed)
            putFloat("kitty_pitch", settings.kittyVoice.pitch)
            putFloat("kitty_volume", settings.kittyVoice.volume)
            putBoolean("kitty_enabled", settings.kittyVoice.enabled)

            putBoolean("sound_enabled", settings.soundEnabled)
            putBoolean("music_enabled", settings.musicEnabled)
            putString("custom_background", settings.customBackground)

            apply()
        }
    }

    fun load(): AppCustomization {

        val defaults = AppCustomization()

        return AppCustomization(
            selectedLanguage = preferences.getString(
                "language",
                defaults.selectedLanguage
            ) ?: defaults.selectedLanguage,

            selectedTheme = getEnum(
                "theme",
                defaults.selectedTheme
            ),

            themeMode = getEnum(
                "theme_mode",
                defaults.themeMode
            ),

            kittuVoice = VoiceSettings(
                voiceName = preferences.getString(
                    "kittu_voice_name", ""
                ) ?: "",
                speed = preferences.getFloat("kittu_speed", 1f),
                pitch = preferences.getFloat("kittu_pitch", 1f),
                volume = preferences.getFloat("kittu_volume", 1f),
                enabled = preferences.getBoolean("kittu_enabled", true)
            ),

            kittyVoice = VoiceSettings(
                voiceName = preferences.getString(
                    "kitty_voice_name", ""
                ) ?: "",
                speed = preferences.getFloat("kitty_speed", 1f),
                pitch = preferences.getFloat("kitty_pitch", 1f),
                volume = preferences.getFloat("kitty_volume", 1f),
                enabled = preferences.getBoolean("kitty_enabled", true)
            ),

            soundEnabled = preferences.getBoolean("sound_enabled", true),
            musicEnabled = preferences.getBoolean("music_enabled", true),
            customBackground = preferences.getString("custom_background", null)
        )
    }

    private inline fun <reified T : Enum<T>> getEnum(
        key: String,
        default: T
    ): T {
        val savedValue = preferences.getString(key, default.name)
        return enumValues<T>().firstOrNull {
            it.name == savedValue
        } ?: default
    }
}

