package com.example.aiapp.character

enum class CharacterPersonality {
    PROTECTIVE,
    CUTE
}

enum class CompanionId {
    KITTU,
    KITTY
}

data class CharacterAppearance(
    val furDescription: String,
    val accessoryDescription: String,
    val eyeDescription: String
)

data class CompanionCharacter(
    val id: CompanionId,
    val displayName: String,
    val personality: CharacterPersonality,
    val appearance: CharacterAppearance
)

object CompanionCharacters {

    val kittu = CompanionCharacter(
        id = CompanionId.KITTU,
        displayName = "Kittu",
        personality = CharacterPersonality.PROTECTIVE,
        appearance = CharacterAppearance(
            furDescription = "Fluffy brown tabby fur with dark stripes",
            accessoryDescription = "Teal scarf",
            eyeDescription = "Warm brown eyes"
        )
    )

    val kitty = CompanionCharacter(
        id = CompanionId.KITTY,
        displayName = "Kitty",
        personality = CharacterPersonality.CUTE,
        appearance = CharacterAppearance(
            furDescription = "Fluffy white fur",
            accessoryDescription = "Pink bow",
            eyeDescription = "Blue eyes"
        )
    )
}
