package ru.melonhell.animatronics2.bukkit.legacy.data.config.animation

import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.AnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.SoundData
import java.io.File

interface IAnimationData {
    val name: String
    val directory: File
    val animations: Map<String, AnimationData>
    val sounds: Map<String, SoundData>
    val duration: Int
}