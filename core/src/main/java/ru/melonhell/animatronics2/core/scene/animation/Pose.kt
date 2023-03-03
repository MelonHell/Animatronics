package ru.melonhell.animatronics2.core.scene.animation

import ru.melonhell.animatronics2.core.minecraft.data.Transform

class Pose(
    var charTransform: Transform = Transform()
) {
    private val poseMap = HashMap<String, Transform>()

    operator fun get(partName: String): Transform {
        return poseMap[partName] ?: Transform()
    }

    operator fun set(partName: String, value: Transform?) {
        if (value == null) poseMap.remove(partName)
        else poseMap[partName] = value
    }
}