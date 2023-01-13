package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.template

import com.fasterxml.jackson.annotation.JsonProperty

class TemplateModel {
    @JsonProperty("model_version")
    val modelVersion = 0

    @JsonProperty("name")
    val name: String? = null

    @JsonProperty("state")
    val state: TemplateModelState? = null
}