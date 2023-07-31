package ru.melonhell.animatronics.core.scene.animation.pose

import ru.melonhell.animatronics.core.utils.data.Transform

object EmptyPose : ImmutablePose(Transform.ZERO, mapOf()) {

    override val parts: Set<String> = emptySet()
    override fun get(partName: String) = Transform.ZERO
    override fun immutable() = this
    override fun mutableCopy() = MutablePose()
}