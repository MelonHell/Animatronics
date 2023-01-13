package ru.melonhell.animatronics2.core.scene.animation.reader

import ru.melonhell.animatronics2.core.minecraft.data.PosRot

interface AnimationReader {
    val frames: Int
    val isCycle: Boolean
    val tempo: Int
    fun getPose(frame: Int): Map<String, PosRot>
}