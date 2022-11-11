package ru.melonhell.animatronics2.bukkit.models.player

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.api.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.Model
import ru.melonhell.animatronics2.bukkit.parts.Part
import ru.melonhell.animatronics2.bukkit.parts.PartService
import ru.melonhell.animatronics2.bukkit.parts.SkinPart
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.apache
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.bukkit.utils.MathUtils
import ru.melonhell.animatronics2.bukkit.utils.data.LocRot
import ru.melonhell.animatronics2.core.utils.data.PosRot

class PlayerModel(
    var location: Location
) : Model {
    private val parts: MutableMap<String, Part> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    init {
        val partService = AnimatronicsAPI.getService(PartService::class.java)

        parts["head"] = partService.createPart("head", location.clone())
        parents["head"] = "bodyTop"

        parts["bodyBottom"] = partService.createPart("bodyBottom", location.clone())
        parents["bodyBottom"] = "char"

        parts["bodyTop"] = partService.createPart("bodyTop", location.clone())
        parents["bodyTop"] = "bodyBottom"

        parts["leftLegTop"] = partService.createPart("leftLegTop", location.clone())
        parents["leftLegTop"] = "char"

        parts["leftLegBottom"] = partService.createPart("leftLegBottom", location.clone())
        parents["leftLegBottom"] = "leftLegTop"

        parts["rightLegTop"] = partService.createPart("rightLegTop", location.clone())
        parents["rightLegTop"] = "char"

        parts["rightLegBottom"] = partService.createPart("rightLegBottom", location.clone())
        parents["rightLegBottom"] = "rightLegTop"

        parts["leftArmTop"] = partService.createPart("leftArmTop", location.clone())
        parents["leftArmTop"] = "bodyTop"

        parts["leftArmBottom"] = partService.createPart("leftArmBottom", location.clone())
        parents["leftArmBottom"] = "leftArmTop"

        parts["rightArmTop"] = partService.createPart("rightArmTop", location.clone())
        parents["rightArmTop"] = "bodyTop"

        parts["rightArmBottom"] = partService.createPart("rightArmBottom", location.clone())
        parents["rightArmBottom"] = "rightArmTop"
    }


    var pose: Map<String, PosRot> = HashMap()

    override fun remove() {
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    private fun pr3d(
        location: Location,
        pos: Vector3D,
        rotation: QuaternionRotation,
        vector: Vector3D = Vector3D.ZERO,
    ): Location {
        return location.clone().add(MathUtils.polarRotate3D(pos.add(vector), rotation).bukkit())
    }

    private fun updatePose() {
        val charPosePosRot = (pose["char"] ?: PosRot())
        val resultRotate = MathUtils.polarRotate2D(
            charPosePosRot.position.x,
            charPosePosRot.position.z,
            Math.toRadians(location.yaw.toDouble())
        )
        val charLocRot = LocRot(
            location.clone().add(resultRotate.x, charPosePosRot.position.y, resultRotate.y),
            charPosePosRot.rotation.multiply(
                QuaternionRotation.fromAxisAngle(
                    Vector3D.of(0.0, 1.0, 0.0),
                    Math.toRadians(location.yaw.toDouble())
                )
            )
        )

        val updated = mutableListOf<String>()
        parts.keys.forEach {
            updatePart(it, charLocRot, updated)
        }
    }

    private fun updatePart(name: String, charLocRot: LocRot, updated: MutableList<String>) {
        if (name in updated) return
        val part = parts[name] ?: return
        val partPose = pose[name] ?: PosRot()
        val parentName = parents[name] ?: "char"
        val parent = parts[parentName]
        if (parent != null) {
            updatePart(parentName, charLocRot, updated)
            movePart(part, partPose, LocRot(parent.location, parent.rotation))
        } else {
            movePart(part, partPose, charLocRot)
        }
        updated.add(name)
    }

    private fun movePart(
        part: Part,
        partPosRot: PosRot,
        parentLocRot: LocRot
    ) {
        part.location = pr3d(parentLocRot.location, partPosRot.position.add(part.offset.apache()), parentLocRot.rotation)
        part.rotation = partPosRot.rotation.multiply(parentLocRot.rotation)
        part.update()
    }

    fun loadPose(pose: Map<String, PosRot>, location: Location) {
        this.location = location
        this.pose = pose
        updatePose()
    }

    fun getPart(name: String): Part? = parts[name]
    fun setSkin(skin: Skin) {
        parts.values.forEach {
            if (it is SkinPart) it.setSkin(skin)
        }
    }
}