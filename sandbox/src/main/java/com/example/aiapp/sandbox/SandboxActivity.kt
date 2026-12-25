package com.example.aiapp.sandbox

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiapp.MainActivity
import com.example.aiapp.settings.*

private const val TEST_ID = "com.example.aiapp.sandbox"
private data class Demo(val tag: String, val name: String, val values: AppCustomization)
private val first = Demo("A", "तारा", AppCustomization(
    selectedLanguage = "hi", selectedTheme = AppTheme.GALAXY, themeMode = ThemeMode.LIGHT,
    kittuVoice = VoiceSettings("किट्टू A", 0.75f, 1.125f, 0.375f, false),
    kittyVoice = VoiceSettings("કિટી B", 1.25f, 0.875f, 0.625f, true),
    soundEnabled = true, musicEnabled = false, customBackground = "test://fixture/night"
))
private val second = Demo("B", "नील", AppCustomization(
    selectedLanguage = "gu", selectedTheme = AppTheme.NATURE, themeMode = ThemeMode.DARK,
    kittuVoice = VoiceSettings("કિટ્ટુ C", 1.125f, 0.75f, 0.625f, true),
    kittyVoice = VoiceSettings("किटी D", 0.875f, 1.25f, 0.375f, false),
    soundEnabled = false, musicEnabled = true, customBackground = "test://fixture/leaf"
))

private data class Screen(val demo: Demo? = null, val locked: Boolean = false)
private class TestStorage(context: Context) {
    init { check(context.packageName == TEST_ID) }
    private val store = AppSettingsStore(context)
    private val prefs = context.getSharedPreferences("ai_assistant_settings", Context.MODE_PRIVATE)
    private val marker = context.getSharedPreferences("sandbox_demo", Context.MODE_PRIVATE)

    private val expectedKeys = setOf(
        "language", "theme", "theme_mode", "sound_enabled", "music_enabled", "custom_background",
        "kittu_voice_name", "kittu_speed", "kittu_pitch", "kittu_volume", "kittu_enabled",
        "kitty_voice_name", "kitty_speed", "kitty_pitch", "kitty_volume", "kitty_enabled"
    )

    fun read(): Screen {
        return try {
            val values = store.load()
            val name = marker.getString("sample", null)
            if (prefs.all.isEmpty() && marker.all.isEmpty()) {
                Screen(locked = values != AppCustomization())
            } else {
                val sample = listOf(first, second).singleOrNull { it.name == name && it.values == values }
                val full = prefs.all.keys == expectedKeys && marker.all.keys == setOf("sample")
                Screen(sample, sample == null || !full)
            }
        } catch (_: RuntimeException) {
            Screen(locked = true)
        }
    }

    fun save(demo: Demo): Screen {
        if (read().locked) return Screen(locked = true)
        return try {
            store.save(demo.values)
            marker.edit().putString("sample", demo.name).apply()
            val result = read()
            if (result.demo == demo && !result.locked) result else Screen(locked = true)
        } catch (_: RuntimeException) {
            Screen(locked = true)
        }
    }
}

class SandboxActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (packageName != TEST_ID) {
            finish()
            return
        }
        val storage = TestStorage(applicationContext)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Color(0xFF88E8CF), onPrimary = Color(0xFF082D29),
                background = Color(0xFF0E1C29), surface = Color(0xFF193043),
                onBackground = Color(0xFFF3F6F7), onSurface = Color(0xFFF3F6F7)
            )) {
                TestPage(storage) { startActivity(Intent(this@SandboxActivity, MainActivity::class.java)) }
            }
        }
    }
}

@Composable
private fun TestPage(storage: TestStorage, open3d: () -> Unit) {
    var screen by remember { mutableStateOf(storage.read()) }
    val palette = MaterialTheme.colorScheme
    val selected = screen.demo
    Column(
        Modifier.fillMaxSize().background(palette.background).safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("AI ASSISTANT   /   TEST", color = palette.primary,
            fontSize = 13.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Text("Kittu & Kitty", color = palette.onBackground,
            fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Surface(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                when {
                    screen.locked -> {
                        Text("जाँच रुकी", color = Color(0xFFFFBC8B))
                        Text("अधूरे या अनजान मान मिले। दोबारा लिखना बंद है।")
                    }
                    selected == null -> {
                        Text("पहला टेस्ट", fontWeight = FontWeight.Bold)
                        Text("नीचे एक काल्पनिक नाम चुनें। आपकी पुरानी ऐप अलग रहेगी।")
                    }
                    else -> {
                        Text("TEST ${selected.tag} · ${selected.name} · 16/16", color = palette.primary,
                            fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        val s = selected.values
                        val language = if (s.selectedLanguage == "hi") "हिन्दी" else "ગુજરાતી"
                        Text("$language  ·  ${s.selectedTheme}  ·  ${s.themeMode}")
                        Text("ध्वनि ${flag(s.soundEnabled)}   /   संगीत ${flag(s.musicEnabled)}")
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            for (sample in listOf(first, second)) {
                Button(onClick = { screen = storage.save(sample) },
                    enabled = !screen.locked, modifier = Modifier.weight(1f).heightIn(min = 52.dp)) {
                    Text("${sample.tag} · ${sample.name}")
                }
            }
        }
        OutlinedButton(onClick = { screen = storage.read() }, modifier = Modifier.fillMaxWidth()) {
            Text("फिर से पढ़ें")
        }
        Text("TEST ऐप बंद करके दोबारा खोलें और नाम मिलाएँ। ये नमूने हैं। आवाज़ की रिकॉर्डिंग या निजी जानकारी की ज़रूरत नहीं है।",
            color = Color(0xFFBCD0DF), fontSize = 14.sp)
        if (!screen.locked && selected != null) {
            VoiceRow("Kittu", selected.values.kittuVoice, Color(0xFFFFBE84))
            VoiceRow("Kitty", selected.values.kittyVoice, Color(0xFFC4C1FF))
        }
        HorizontalDivider(color = Color(0xFF314756))
        TextButton(onClick = open3d, modifier = Modifier.fillMaxWidth()) {
            Text("Kittu का 3D कमरा खोलें  →")
        }
    }
}
private fun flag(value: Boolean) = if (value) "चालू" else "बंद"

@Composable
private fun VoiceRow(cat: String, v: VoiceSettings, accent: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text("$cat  ·  ${v.voiceName}  ·  ${flag(v.enabled)}", color = accent, fontWeight = FontWeight.Bold)
        Text("गति ${v.speed}   पिच ${v.pitch}   वॉल्यूम ${v.volume}",
            fontSize = 14.sp, color = Color(0xFFD4DFE9))
    }
}
