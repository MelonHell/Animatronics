package ru.melonhell.animatronics2.bukkit.legacy.sounds

import org.bukkit.Location

interface ISoundPlayer {
    fun play(location: Location, maxDuration: Int)
    fun stop()
    val isPlaying: Boolean
}