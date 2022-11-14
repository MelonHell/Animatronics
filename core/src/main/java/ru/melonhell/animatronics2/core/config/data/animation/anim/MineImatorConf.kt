package ru.melonhell.animatronics2.core.config.data.animation.anim

data class MineImatorConf(
    val file: String,
    val charId: String,
    val frames: Int,
    val cycle: Boolean
) : AnimConf()