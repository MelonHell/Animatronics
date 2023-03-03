@file:Suppress("PropertyName")

package ru.melonhell.animatronics2.core.scene.animation.reader.bedrock

data class BedrockAnimationJson(
    val animations: Map<String, Animation>
) {
    data class Animation(
        val animation_length: Double,
        val bones: Map<String, Bone>,
        val loop: String = "false"
    )

    data class Bone(
        val rotation: Map<String, List<Double>> = mapOf(),
        val position: Map<String, List<Double>> = mapOf()
    )
}