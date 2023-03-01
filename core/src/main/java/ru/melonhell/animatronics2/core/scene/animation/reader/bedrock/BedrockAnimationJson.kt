@file:Suppress("PropertyName")

package ru.melonhell.animatronics2.core.scene.animation.reader.bedrock

data class BedrockAnimationJson(
    val animations: Map<String, AnimationSection>
) {
    data class AnimationSection(
        val animation_length: Double,
        val bones: Map<String, BoneSection>,
        val loop: String = "false"
    )

    data class BoneSection(
        val rotation: Map<String, List<Double>> = mapOf(),
        val position: Map<String, List<Double>> = mapOf()
    )
}