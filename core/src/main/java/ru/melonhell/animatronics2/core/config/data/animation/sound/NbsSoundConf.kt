package ru.melonhell.animatronics2.core.config.data.animation.sound

data class NbsSoundConf(
    val file: String,
    val start: Int = 0
) : SoundConf()