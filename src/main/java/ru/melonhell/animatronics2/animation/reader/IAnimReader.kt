package ru.melonhell.animatronics2.animation.reader

import ru.melonhell.animatronics2.utils.data.PosRot

interface IAnimReader {
    val frames: Int
    val isCycle: Boolean
    val tempo: Int
    fun getPose(frame: Int): Map<String, PosRot>
}