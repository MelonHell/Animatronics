package ru.melonhell.animatronics2.core.scene.animation.pose

import ru.melonhell.animatronics2.core.minecraft.data.Transform

interface Pose {
    val charTransform: Transform
    operator fun get(partName: String): Transform
    fun immutable(): ImmutablePose
    fun mutableCopy(): MutablePose
    val parts: Set<String>
}