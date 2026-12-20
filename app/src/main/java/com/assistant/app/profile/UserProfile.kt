package com.example.aiapp.profile

import com.example.aiapp.character.CompanionId

enum class UserGender {
    MALE,
    FEMALE,
    OTHER,
    NOT_SPECIFIED
}

data class UserProfile(
    val name: String = "",
    val dateOfBirth: String? = null,
    val phoneNumber: String? = null,
    val bio: String = "",
    val profileImageUri: String? = null,
    val gender: UserGender = UserGender.NOT_SPECIFIED,
    val defaultCompanion: CompanionId = CompanionId.KITTU
)

object UserProfileDefaults {
    val profile = UserProfile(
        name = "",
        defaultCompanion = CompanionId.KITTU
    )
}
