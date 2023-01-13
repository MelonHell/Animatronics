package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.template

import com.fasterxml.jackson.annotation.JsonProperty

class Template {

    @JsonProperty("name")
    val name: String? = null

    @JsonProperty("id")
    val id: String? = null

    @JsonProperty("type")
    val type: String? = null

    @JsonProperty("model")
    val model: TemplateModel? = null

    @JsonProperty("model_tex")
    val modelTex: String? = null
}