package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject

import com.google.gson.annotations.SerializedName
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.project.Project
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.template.Template
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline.Timeline

class MiProject {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    @SerializedName("timelines")
    val timelines: List<Timeline>? = null

    @SerializedName("background")
    val background: Map<String, Any>? = null

    @SerializedName("templates")
    val templates: List<Template>? = null

    @SerializedName("format")
    val format = 0

    @SerializedName("project")
    val project: Project? = null

    @SerializedName("resources")
    val resources: List<Any>? = null

    //</editor-fold>
    @SerializedName("created_in")
    val createdIn: String? = null
}