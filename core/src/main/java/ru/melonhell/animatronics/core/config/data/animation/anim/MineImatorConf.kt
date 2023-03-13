package ru.melonhell.animatronics.core.config.data.animation.anim

data class MineImatorConf(
    val file: String,
    val charId: String,
    val frames: Int,
    val cycle: Boolean
) : AnimConf()