package ru.melonhell.animatronics.core.config.data.animation.anim

data class BedrockAnimConf(
    val file: String,
    val animName: String,
    val boneBinds: Map<String, String> = mapOf()
) : AnimConf()