
package com.example.aiapp.character

enum class InteractionType {
    KITTU_CALLED,
    KITTY_CALLED,
    BOTH_CALLED,
    PLAYFUL_TEASING,
    JEALOUS_REACTION,
    PLAYFUL_FIGHT,
    MAKE_UP_HUG
}

data class CharacterInteraction(
    val type: InteractionType,
    val kittuAnimation: CharacterAnimation,
    val kittyAnimation: CharacterAnimation,
    val description: String
)

object CharacterInteractionManager {

    fun getInteraction(type: InteractionType): CharacterInteraction {

        return when (type) {

            InteractionType.KITTU_CALLED ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.HAPPY,
                    CharacterAnimation.JEALOUS,
                    "Kittu happily responds while Kitty gets playfully jealous."
                )

            InteractionType.KITTY_CALLED ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.JEALOUS,
                    CharacterAnimation.HAPPY,
                    "Kitty responds cutely while Kittu playfully gets jealous."
                )

            InteractionType.BOTH_CALLED ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.HAPPY,
                    CharacterAnimation.HAPPY,
                    "Both Kittu and Kitty respond together."
                )

            InteractionType.PLAYFUL_TEASING ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.LAUGHING,
                    CharacterAnimation.LAUGHING,
                    "Kittu and Kitty lovingly tease each other."
                )

            InteractionType.JEALOUS_REACTION ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.JEALOUS,
                    CharacterAnimation.JEALOUS,
                    "Both cats playfully compete for attention."
                )

            InteractionType.PLAYFUL_FIGHT ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.PLAYFUL_FIGHT,
                    CharacterAnimation.PLAYFUL_FIGHT,
                    "Kittu and Kitty have a harmless playful fight."
                )

            InteractionType.MAKE_UP_HUG ->
                CharacterInteraction(
                    type,
                    CharacterAnimation.HUGGING,
                    CharacterAnimation.HUGGING,
                    "Kittu and Kitty make up with a sweet hug."
                )
        }
    }
}
