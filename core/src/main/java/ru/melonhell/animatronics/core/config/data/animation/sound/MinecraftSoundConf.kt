package ru.melonhell.animatronics.core.config.data.animation.sound

data class MinecraftSoundConf(
    val sound: String,
    val volume: Float = 1f,
    val pitch: Float = 1f,
    val maxDistance: Double = 16.0
) : SoundConf