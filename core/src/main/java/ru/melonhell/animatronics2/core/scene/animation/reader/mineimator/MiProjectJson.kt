package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import com.fasterxml.jackson.annotation.JsonProperty

data class MiProjectJson (
    val timelines: List<Timeline>,
    val project: Project,
) {
    data class Timeline(
        @JsonProperty("model_part_name")
        val modelPartName: String?,
        val keyframes: Map<String, Keyframe>,
        val type: String,
        val id: String,
        @JsonProperty("part_of")
        val partOf: String?,
    )
    data class Project (
        val tempo: Int
    )

    data class Keyframe(
        @JsonProperty("TRANSITION")
        val transition: String? = null,
        @JsonProperty("ROT_X")
        val rotX: Double = 0.0,
        @JsonProperty("ROT_Y")
        val rotY: Double = 0.0,
        @JsonProperty("ROT_Z")
        val rotZ: Double = 0.0,
        @JsonProperty("BEND_ANGLE_X")
        val bendAngleX: Double = 0.0,
        @JsonProperty("BEND_ANGLE_Y")
        val bendAngleY: Double = 0.0,
        @JsonProperty("BEND_ANGLE_Z")
        val bendAngleZ: Double = 0.0,
        @JsonProperty("POS_X")
        val posX: Double = 0.0,
        @JsonProperty("POS_Y")
        val posY: Double = 0.0,
        @JsonProperty("POS_Z")
        val posZ: Double = 0.0,
    )
}