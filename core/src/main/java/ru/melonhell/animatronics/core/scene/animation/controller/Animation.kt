package ru.melonhell.animatronics.core.scene.animation.controller

import ru.melonhell.animatronics.core.scene.animation.pose.Pose

interface Animation : Iterator<Pose> {
    override fun hasNext() = true
}