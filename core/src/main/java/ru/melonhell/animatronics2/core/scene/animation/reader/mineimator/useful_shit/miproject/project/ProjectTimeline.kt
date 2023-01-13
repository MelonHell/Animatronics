package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.project

import com.fasterxml.jackson.annotation.JsonProperty

class ProjectTimeline {
    @JsonProperty("region_end")
    val regionEnd: String? = null

    @JsonProperty("seamless_repeat")
    val isSeamlessRepeat = false

    @JsonProperty("list_width")
    val listWidth = 0

    @JsonProperty("marker")
    val marker = 0.0

    @JsonProperty("repeat")
    val isRepeat = false

    @JsonProperty("show_seconds")
    val isShowSeconds = false

    @JsonProperty("zoom")
    val zoom = 0.0

    @JsonProperty("hor_scroll")
    val horScroll = 0

    @JsonProperty("region_start")
    val regionStart: String? = null
}