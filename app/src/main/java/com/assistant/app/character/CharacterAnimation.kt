package com.example.aiapp.character

enum class CharacterAnimation {
    IDLE,
    HAPPY,
    TALKING,
    LISTENING,
    SLEEPING,
    JEALOUS,
    PLAYFUL_FIGHT,
    WALKING,
    DANCING,
    GREETING,
    HUGGING,
    LAUGHING,
    MAGIC
}

data class CharacterAnimationState(
    val currentAnimation: CharacterAnimation = CharacterAnimation.IDLE,
    val isLooping: Boolean = true
)

object CharacterAnimationDefaults {

    val kittu = CharacterAnimationState(
        currentAnimation = CharacterAnimation.IDLE
    )

    val kitty = CharacterAnimationState(
        currentAnimation = CharacterAnimation.IDLE
    )
}
