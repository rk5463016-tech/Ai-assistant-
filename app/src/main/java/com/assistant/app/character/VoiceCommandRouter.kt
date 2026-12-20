
package com.example.aiapp.character

import java.util.Locale

enum class VoiceCommandTarget {
    KITTU,
    KITTY,
    BOTH,
    NONE
}

object VoiceCommandRouter {

    fun detectCommand(spokenText: String): VoiceCommandTarget {

        val text = spokenText
            .lowercase(Locale.ROOT)
            .replace(Regex("[^a-z0-9 ]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        val kittuCalled = text.contains("kittu")
        val kittyCalled = text.contains("kitty")

        return when {
            kittuCalled && kittyCalled ->
                VoiceCommandTarget.BOTH

            kittuCalled ->
                VoiceCommandTarget.KITTU

            kittyCalled ->
                VoiceCommandTarget.KITTY

            else ->
                VoiceCommandTarget.NONE
        }
    }
}
