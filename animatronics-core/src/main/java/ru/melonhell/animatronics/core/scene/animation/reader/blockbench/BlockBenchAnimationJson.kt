package ru.melonhell.animatronics.core.scene.animation.reader.blockbench

import java.util.UUID

data class BlockBenchAnimationJson(
    val animations: List<Animation> = listOf()
) {
    data class Animation(
        val name: String,
        val loop: String = "false",
        val length: Double,
        val animators: Map<UUID, Animator>
    )

    data class Animator(
        val name: String,
        val type: String,
        val keyframes: List<Keyframe> = listOf()
    )

    data class Keyframe(
        val channel: String,
        val data_points: List<DataPoint> = listOf(),
        val time: Double,
        val interpolation: String
    )

    data class DataPoint(
        val x: Double = 0.0,
        val y: Double = 0.0,
        val z: Double = 0.0
    )
}
