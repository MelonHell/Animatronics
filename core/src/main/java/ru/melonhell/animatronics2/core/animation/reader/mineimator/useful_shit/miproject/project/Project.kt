package ru.melonhell.animatronics2.core.animation.reader.mineimator.useful_shit.miproject.project

import com.google.gson.annotations.SerializedName

class Project {

    @SerializedName("video_height")
    val videoHeight = 0

    @SerializedName("author")
    val author: String? = null

    @SerializedName("video_keep_aspect_ratio")
    val isVideoKeepAspectRatio = false

    @SerializedName("name")
    val name: String? = null

    @SerializedName("video_width")
    val videoWidth = 0

    @SerializedName("description")
    val description: String? = null

    @SerializedName("tempo")
    val tempo = 0

    @SerializedName("timeline")
    val timeline: ProjectTimeline? = null


    @SerializedName("work_camera")
    val workCamera: Map<String, Any>? = null
}