package ru.melonhell.animatronics.core.scene.animation.pose

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform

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