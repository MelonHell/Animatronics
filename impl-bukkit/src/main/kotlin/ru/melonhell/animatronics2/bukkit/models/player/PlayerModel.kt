package ru.melonhell.animatronics2.bukkit.models.player

import ru.melonhell.animatronics2.bukkit.app.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.Model
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.Part
import ru.melonhell.animatronics2.core.parts.PartService
import ru.melonhell.animatronics2.core.parts.SkinPart
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

class PlayerModel(
    var location: AbsolutePosRot
) : Model {
    private val parts: MutableMap<String, Part> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    init {
        val partService = AnimatronicsAPI.getService(PartService::class.java)

        parts["head"] = partService.createPart("head", location)
        parents["head"] = "bodyTop"

        parts["bodyBottom"] = partService.createPart("bodyBottom", location)
        parents["bodyBottom"] = "char"

        parts["bodyTop"] = partService.createPart("bodyTop", location)
        parents["bodyTop"] = "bodyBottom"

        parts["leftLegTop"] = partService.createPart("leftLegTop", location)
        parents["leftLegTop"] = "char"

        parts["leftLegBottom"] = partService.createPart("leftLegBottom", location)
        parents["leftLegBottom"] = "leftLegTop"

        parts["rightLegTop"] = partService.createPart("rightLegTop", location)
        parents["rightLegTop"] = "char"

        parts["rightLegBottom"] = partService.createPart("rightLegBottom", location)
        parents["rightLegBottom"] = "rightLegTop"

        parts["leftArmTop"] = partService.createPart("leftArmTop", location)
        parents["leftArmTop"] = "bodyTop"

        parts["leftArmBottom"] = partService.createPart("leftArmBottom", location)
        parents["leftArmBottom"] = "leftArmTop"

        parts["rightArmTop"] = partService.createPart("rightArmTop", location)
        parents["rightArmTop"] = "bodyTop"

        parts["rightArmBottom"] = partService.createPart("rightArmBottom", location)
        parents["rightArmBottom"] = "rightArmTop"

        parts["testSiski"] = partService.createPart("testSiski", location)
        parents["testSiski"] = "bodyTop"
    }


    var pose: Map<String, PosRot> = HashMap()

    override fun remove() {
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    private fun updatePose() {
        val charPosePosRot = (pose["char"] ?: PosRot())

        val charLocRot = AbsolutePosRot(
            location.world,
            location.position.add(location.rotation.apply(charPosePosRot.position)),
            charPosePosRot.rotation.multiply(location.rotation)
        )

        val updated = mutableListOf<String>()
        parts.keys.forEach {
            updatePart(it, charLocRot, updated)
        }
    }

    private fun updatePart(name: String, charLocRot: AbsolutePosRot, updated: MutableList<String>) {
        if (name in updated) return
        val part = parts[name] ?: return
        val partPose = pose[name] ?: PosRot()
        val parentName = parents[name] ?: "char"
        val parent = parts[parentName]
        if (parent != null) {
            updatePart(parentName, charLocRot, updated)
            part.teleport(partPose, parent.absoluteLocation)
        } else {
            part.teleport(partPose, charLocRot)
        }
        updated.add(name)
    }

    fun loadPose(pose: Map<String, PosRot>, location: AbsolutePosRot) {
        this.location = location
        this.pose = pose
        updatePose()
    }

    fun getPart(name: String): Part? = parts[name]

    var skin: Skin? = null
        set(value) {
            field = value
            parts.values.forEach {
                if (it is SkinPart) it.skin = skin
            }
        }
}