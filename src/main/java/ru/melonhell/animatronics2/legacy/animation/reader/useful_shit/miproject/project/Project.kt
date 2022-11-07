package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.project

import com.google.gson.annotations.SerializedName

class Project {
    //<editor-fold defaultstate="collapsed" desc="delombok">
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

    //</editor-fold>
    @SerializedName("work_camera")
    val workCamera: Map<String, Any>? = null
}