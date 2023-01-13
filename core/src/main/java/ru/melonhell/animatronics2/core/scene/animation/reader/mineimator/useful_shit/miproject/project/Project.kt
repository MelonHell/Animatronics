package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.project

import com.fasterxml.jackson.annotation.JsonProperty

class Project {
    @JsonProperty("video_height")
    val videoHeight = 0

    @JsonProperty("author")
    val author: String? = null

    @JsonProperty("video_keep_aspect_ratio")
    val isVideoKeepAspectRatio = false

    @JsonProperty("name")
    val name: String? = null

    @JsonProperty("video_width")
    val videoWidth = 0

    @JsonProperty("description")
    val description: String? = null

    @JsonProperty("tempo")
    val tempo = 0

    @JsonProperty("timeline")
    val timeline: ProjectTimeline? = null

    @JsonProperty("work_camera")
    val workCamera: Map<String, Any>? = null
}