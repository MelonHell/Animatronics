package ru.melonhell.animatronics2.core.models.char

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.scene.animation.Animation
import ru.melonhell.animatronics2.core.scene.animation.Pose
import ru.melonhell.skinlib.skinImage.SkinImage

class CharModel(
    spawnLocation: AbsolutePosRot,
) {
    private val parts: MutableMap<String, Model> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    private var poseIterator: Iterator<Pose>? = null
    var location: AbsolutePosRot = spawnLocation
        set(value) {
            field = value
            updateInNextTick = true
        }

    private var pose: Pose = Pose()
        set(value) {
            field = value
            updateInNextTick = true
        }

    private var updateInNextTick = true

    fun tick() {
        val poseIter = poseIterator
        if (poseIter?.hasNext() == true) {
            pose = poseIter.next()
        }

        if (updateInNextTick) {
            updateInNextTick = false

            val charPosePosRot = (pose["char"] ?: PosRot())

            val charLocRot = AbsolutePosRot(
                location.world,
                location.position.add(location.rotation.apply(charPosePosRot.position)),
                location.rotation.multiply(charPosePosRot.rotation)
            )

            val updated = mutableListOf<String>()
            parts.keys.forEach { recursivePartPoseUpdate(it, charLocRot, updated) }
        }
    }

    fun setAnimation(animation: Animation) {
        poseIterator = animation.iterator()
    }

    private fun recursivePartPoseUpdate(name: String, charLocRot: AbsolutePosRot, updated: MutableList<String>) {
        if (name in updated) return
        val part = parts[name] ?: return
        val partPose = pose[name] ?: PosRot()
        val parentName = parents[name] ?: "char"
        val parent = parts[parentName]
        if (parent != null) recursivePartPoseUpdate(parentName, charLocRot, updated)
        part.teleport(partPose, parent?.absoluteLocation ?: charLocRot)
        updated.add(name)
    }

    fun addPart(name: String, partModel: Model, parent: String? = null) {
        parts[name] = partModel
        if (parent != null) parents[name] = parent
    }

    fun remove() {
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    var skin: SkinImage? = null
        set(value) {
            field = value
            parts.values.forEach { if (it is SkinModel) it.skin = value }
        }
}