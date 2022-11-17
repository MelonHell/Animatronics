package ru.melonhell.animatronics2.core.animation.reader

import ru.melonhell.animatronics2.core.minecraft.data.PosRot

interface IAnimReader {
    val frames: Int
    val isCycle: Boolean
    val tempo: Int
    fun getPose(frame: Int): Map<String, PosRot>
}