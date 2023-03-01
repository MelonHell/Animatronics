package ru.melonhell.animatronics2.core.scene.animation.reader

import ru.melonhell.animatronics2.core.minecraft.data.PosRot

interface AnimationReader {
    val duration: Int
    val isCycle: Boolean

    fun getPoseAt(millis: Int): Map<String, PosRot>
}