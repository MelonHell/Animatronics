package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.timeline

import com.fasterxml.jackson.annotation.JsonProperty

class TimelineKeyframe {
    @JsonProperty("TRANSITION")
    val transition: String? = null

    @JsonProperty("ROT_X")
    val rotX = 0.0

    @JsonProperty("ROT_Y")
    val rotY = 0.0

    @JsonProperty("ROT_Z")
    val rotZ = 0.0

    @JsonProperty("BEND_ANGLE_X")
    val bendAngleX = 0.0

    @JsonProperty("BEND_ANGLE_Y")
    val bendAngleY = 0.0

    @JsonProperty("BEND_ANGLE_Z")
    val bendAngleZ = 0.0

    @JsonProperty("POS_X")
    val posX = 0.0

    @JsonProperty("POS_Y")
    val posY = 0.0

    @JsonProperty("POS_Z")
    val posZ = 0.0
}