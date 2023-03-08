package ru.melonhell.animatronics2.core.scene.animation.pose

import ru.melonhell.animatronics2.core.minecraft.data.Transform

open class ImmutablePose(
    override val charTransform: Transform = Transform(),
    private val poseMap: Map<String, Transform>
) : Pose {
    override val parts: Set<String>
        get() = poseMap.keys

    override operator fun get(partName: String): Transform {
        return poseMap[partName] ?: Transform()
    }

    override fun immutable() = this

    override fun mutableCopy() = MutablePose(charTransform, HashMap(poseMap))
}