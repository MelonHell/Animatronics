package ru.melonhell.animatronics.core.scene.animation.reader

import ru.melonhell.animatronics.core.scene.animation.pose.Pose

interface AnimationReader {
    val duration: Int
    val isCycle: Boolean

    fun getPoseAt(frameMillis: Long): Pose
}