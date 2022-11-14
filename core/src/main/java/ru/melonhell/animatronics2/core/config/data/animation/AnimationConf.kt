package ru.melonhell.animatronics2.core.config.data.animation

import ru.melonhell.animatronics2.core.config.data.animation.anim.AnimConf
import ru.melonhell.animatronics2.core.config.data.animation.sound.SoundConf
import java.io.File

data class AnimationConf(
    val animations: List<AnimConf>,
    val sounds: List<SoundConf> = listOf(),
    val duration: Int,
) {
    lateinit var directory: File
}