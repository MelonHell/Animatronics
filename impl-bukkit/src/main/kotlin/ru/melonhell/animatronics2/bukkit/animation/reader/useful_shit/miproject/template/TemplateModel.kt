package ru.melonhell.animatronics2.bukkit.animation.reader.useful_shit.miproject.template

import com.google.gson.annotations.SerializedName

class TemplateModel {

    @SerializedName("model_version")
    val modelVersion = 0

    @SerializedName("name")
    val name: String? = null


    @SerializedName("state")
    val state: TemplateModelState? = null
}