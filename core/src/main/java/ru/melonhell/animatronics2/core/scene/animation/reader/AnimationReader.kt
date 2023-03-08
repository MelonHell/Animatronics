package ru.melonhell.animatronics2.core.scene.animation.reader

import ru.melonhell.animatronics2.core.scene.animation.pose.Pose

interface AnimationReader {
    val duration: Int
    val isCycle: Boolean

    fun getPoseAt(frameMillis: Long): Pose
}