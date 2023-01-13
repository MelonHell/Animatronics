package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.timeline

import com.fasterxml.jackson.annotation.JsonProperty

class TimelineInherit {
    @JsonProperty("rot_point")
    val isRotPoint = false

    @JsonProperty("select")
    val isSelect = false

    @JsonProperty("color")
    val isColor = false

    @JsonProperty("visibility")
    val isVisibility = false

    @JsonProperty("texture")
    val isTexture = false

    @JsonProperty("rotation")
    val isRotation = false

    @JsonProperty("alpha")
    val isAlpha = false

    @JsonProperty("bend")
    val isBend = false

    @JsonProperty("glow_color")
    val isGlowColor = false

    @JsonProperty("scale")
    val isScale = false

    @JsonProperty("position")
    val isPosition = false
}