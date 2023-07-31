package ru.melonhell.animatronics.core.scene.animation.pose

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform

object EmptyPose : ImmutablePose(Transform.ZERO, mapOf()) {

    override val parts: Set<String> = emptySet()
    override fun get(partName: String) = Transform.ZERO
    override fun immutable() = this
    override fun mutableCopy() = MutablePose()
}