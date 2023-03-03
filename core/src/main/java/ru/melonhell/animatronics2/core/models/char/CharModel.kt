package ru.melonhell.animatronics2.core.models.char

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.scene.animation.Animation
import ru.melonhell.animatronics2.core.scene.animation.Pose
import ru.melonhell.skinlib.skinImage.SkinImage

class CharModel(
    spawnLocation: AbsolutePosRot,
    private val charModelService: CharModelService,
) {
    private var removed = false
    private val parts: MutableMap<String, Model> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    var poseIterator: Iterator<Pose>? = null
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

            val charLocRot = AbsolutePosRot(
                location.world,
                location.position.add(location.rotation.apply(pose.charTransform.position)),
                location.rotation.multiply(pose.charTransform.rotation)
            )

            val updated = mutableListOf<String>()
            parts.keys.forEach { recursivePartPoseUpdate(it, charLocRot, updated) }
        }
    }

    fun setAnimation(animation: Animation) {
        poseIterator = animation.iterator()
    }


    fun resetPose() {
        poseIterator = null
        pose = Pose()
    }

    private fun recursivePartPoseUpdate(name: String, charLocRot: AbsolutePosRot, updated: MutableList<String>) {
        if (name in updated) return
        val part = parts[name] ?: return
        val partPose = pose[name]
        val parentName = parents[name]
        val parent: Model? = if (parentName != null) parts[parentName] else null
        if (parent != null && parentName != null) recursivePartPoseUpdate(parentName, charLocRot, updated)
        part.teleport(partPose, parent?.absoluteLocation ?: charLocRot)
        updated.add(name)
    }

    fun addPart(name: String, partModel: Model, parent: String? = null) {
        parts[name] = partModel
        if (parent != null) parents[name] = parent
    }

    fun remove() {
        if (removed) return
        removed = true
        charModelService.remove(this)
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    var skin: SkinImage? = null
        set(value) {
            field = value
            parts.values.forEach { if (it is SkinModel) it.skin = value }
        }
}