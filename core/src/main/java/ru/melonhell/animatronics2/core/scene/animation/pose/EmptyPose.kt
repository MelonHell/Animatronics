package ru.melonhell.animatronics2.core.scene.animation.pose

import ru.melonhell.animatronics2.core.minecraft.data.Transform

object EmptyPose : ImmutablePose(Transform.ZERO, mapOf()) {

    override val parts: Set<String> = emptySet()
    override fun get(partName: String) = Transform.ZERO
    override fun immutable() = this
    override fun mutableCopy() = MutablePose()
}