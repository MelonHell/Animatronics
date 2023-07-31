package ru.melonhell.animatronics.core.scene.animation.pose

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform

interface Pose {
    val charTransform: Transform
    operator fun get(partName: String): Transform
    fun immutable(): ImmutablePose
    fun mutableCopy(): MutablePose
    val parts: Set<String>
}