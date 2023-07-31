package ru.melonhell.animatronics.core.scene.animation.pose

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform

class MutablePose(
    override var charTransform: Transform = Transform(),
    private val poseMap: MutableMap<String, Transform> = HashMap()
) : Pose {

    override val parts: Set<String>
        get() = poseMap.keys

    override operator fun get(partName: String): Transform {
        return poseMap[partName] ?: Transform()
    }

    operator fun set(partName: String, value: Transform?) {
        if (value == null) poseMap.remove(partName)
        else poseMap[partName] = value
    }

   override fun immutable() = ImmutablePose(charTransform, HashMap(poseMap))
    override fun mutableCopy() = MutablePose(charTransform, HashMap(poseMap))
}