package ru.melonhell.animatronics.core.models.char

import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.SkinModel
import ru.melonhell.animatronics.core.scene.animation.controller.Animation
import ru.melonhell.animatronics.core.scene.animation.pose.EmptyPose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.animatronics.core.utils.apacheGeometry.plus
import ru.melonhell.animatronics.core.utils.apacheGeometry.times
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.survival.api.SWorld

class CharModel(
    private val world: SWorld,
    spawnLocation: Transform,
    private val charModelService: CharModelService,
) {
    private var removed = false
    private val parts: MutableMap<String, Model> = hashMapOf()
    private val parents: MutableMap<String, String> = hashMapOf()

    var animation: Animation? = null
    var location: Transform = spawnLocation
        set(value) {
            field = value
            updateInNextTick = true
        }

    private var pose: Pose = EmptyPose
        set(value) {
            field = value
            updateInNextTick = true
        }

    private var updateInNextTick = true

    fun tick() {
        animation?.next()?.let { pose = it }

        if (updateInNextTick) {
            updateInNextTick = false

            val charLocRot = Transform(
                location.position + location.rotation.apply(pose.charTransform.position),
                location.rotation * pose.charTransform.rotation
            )

            val updated = mutableListOf<String>()
            synchronized(parts) {
                parts.keys.forEach { recursivePartPoseUpdate(it, charLocRot, updated) }
            }
        }
    }

    fun resetPose() {
        animation = null
        pose = EmptyPose
    }

    private fun recursivePartPoseUpdate(name: String, charLocRot: Transform, updated: MutableList<String>) {
        if (name in updated) return
        val part = parts[name] ?: return
        val partPose = pose[name]
        val parentName = parents[name]
        val parent: Model? = if (parentName != null) parts[parentName] else null
        if (parent != null && parentName != null) recursivePartPoseUpdate(parentName, charLocRot, updated)
        part.teleport(partPose, parent?.position ?: charLocRot)
        updated.add(name)
    }

    fun addPart(name: String, partModel: Model, parent: String? = null) {
        synchronized(parts) {
            parts[name] = partModel
            if (parent != null) parents[name] = parent
        }
    }

    fun remove() {
        if (removed) return
        removed = true
        charModelService.remove(this)
        synchronized(parts) {
            parts.values.forEach { it.remove() }
            parts.clear()
        }
    }

    var skin: SkinImage? = null
        set(value) {
            field = value
            synchronized(parts) {
                parts.values.forEach { if (it is SkinModel) it.skin = value }
            }
        }
}