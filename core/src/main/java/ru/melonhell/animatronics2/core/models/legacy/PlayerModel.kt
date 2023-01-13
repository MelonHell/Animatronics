package ru.melonhell.animatronics2.core.models.legacy

import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

class PlayerModel(
    var location: AbsolutePosRot,
    modelService: ModelService,
    mainConfigService: MainConfigService,
) : MemberModel {
    private val parts: MutableMap<String, Model> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    init {
        val typeDir = mainConfigService.data.test.playerModel

        parts["head"] = modelService.createPart("head", location)
        parents["head"] = "bodyTop"

        parts["bodyBottom"] = modelService.createPart("$typeDir.bodyBottom", location)
        parents["bodyBottom"] = "char"

        parts["bodyTop"] = modelService.createPart("$typeDir.bodyTop", location)
        parents["bodyTop"] = "bodyBottom"

        parts["leftLegTop"] = modelService.createPart("$typeDir.leftLegTop", location)
        parents["leftLegTop"] = "char"

        parts["leftLegBottom"] = modelService.createPart("$typeDir.leftLegBottom", location)
        parents["leftLegBottom"] = "leftLegTop"

        parts["rightLegTop"] = modelService.createPart("$typeDir.rightLegTop", location)
        parents["rightLegTop"] = "char"

        parts["rightLegBottom"] = modelService.createPart("$typeDir.rightLegBottom", location)
        parents["rightLegBottom"] = "rightLegTop"

        parts["leftArmTop"] = modelService.createPart("$typeDir.leftArmTop", location)
        parents["leftArmTop"] = "bodyTop"

        parts["leftArmBottom"] = modelService.createPart("$typeDir.leftArmBottom", location)
        parents["leftArmBottom"] = "leftArmTop"

        parts["rightArmTop"] = modelService.createPart("$typeDir.rightArmTop", location)
        parents["rightArmTop"] = "bodyTop"

        parts["rightArmBottom"] = modelService.createPart("$typeDir.rightArmBottom", location)
        parents["rightArmBottom"] = "rightArmTop"

        if (mainConfigService.data.test.siski) {
            parts["testSiski"] = modelService.createPart("$typeDir.test.siski", location)
            parents["testSiski"] = "bodyTop"
        }
    }


    private var pose: Map<String, PosRot> = HashMap()

    fun remove() {
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    private fun updatePose() {
        val charPosePosRot = (pose["char"] ?: PosRot())

        val charLocRot = AbsolutePosRot(
            location.world,
            location.position.add(location.rotation.apply(charPosePosRot.position)),
            location.rotation.multiply(charPosePosRot.rotation)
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
        if (parent != null) updatePart(parentName, charLocRot, updated)
        part.teleport(partPose, parent?.absoluteLocation ?: charLocRot)
        updated.add(name)
    }

    override fun loadPose(pose: Map<String, PosRot>, location: AbsolutePosRot) {
        this.location = location
        this.pose = pose
        updatePose()
    }

    fun getPart(name: String): Model? = parts[name]

    var skin: Skin? = null
        set(value) {
            field = value
            parts.values.forEach {
                if (it is SkinModel) it.skin = skin
            }
        }
}