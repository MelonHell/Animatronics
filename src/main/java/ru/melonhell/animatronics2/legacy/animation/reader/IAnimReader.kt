package ru.melonhell.animatronics2.legacy.animation.reader

import ru.melonhell.animatronics2.legacy.models.pose.Pose

interface IAnimReader {
    fun getPose(frame: Int): Pose
    val frames: Int
    val isCycle: Boolean
    val tempo: Int
}