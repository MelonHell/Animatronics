package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject

import com.fasterxml.jackson.annotation.JsonProperty
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.project.Project
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.template.Template
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.timeline.Timeline

class MiProject {
    @JsonProperty("timelines")
    val timelines: List<Timeline>? = null

    @JsonProperty("background")
    val background: Map<String, Any>? = null

    @JsonProperty("templates")
    val templates: List<Template>? = null

    @JsonProperty("format")
    val format = 0

    @JsonProperty("project")
    val project: Project? = null

    @JsonProperty("resources")
    val resources: List<Any>? = null

    @JsonProperty("created_in")
    val createdIn: String? = null
}