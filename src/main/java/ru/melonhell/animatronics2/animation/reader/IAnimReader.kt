package ru.melonhell.animatronics2.animation.reader

import ru.melonhell.animatronics2.models.pose.Pose

interface IAnimReader {
    fun getPose(frame: Int): Pose
    val frames: Int
    val isCycle: Boolean
    val tempo: Int
}