package ru.melonhell.animatronics2.core.scene.animation.controller

import ru.melonhell.animatronics2.core.scene.animation.pose.Pose

interface Animation : Iterator<Pose> {
    override fun hasNext() = true
}