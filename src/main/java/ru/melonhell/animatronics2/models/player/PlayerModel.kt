package ru.melonhell.animatronics2.models.player

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.Model
import ru.melonhell.animatronics2.models.player.parts.Head
import ru.melonhell.animatronics2.models.player.parts.IBodyPart
import ru.melonhell.animatronics2.models.player.parts.MiniSkullsPart
import ru.melonhell.animatronics2.models.player.parts.MiniSkullsPart2
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.texture.uv.UvConverterAction
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.melonhell.animatronics2.utils.LocRot
import ru.melonhell.animatronics2.utils.PosRot

class PlayerModel(
    modelStandFactory: ModelStandFactory,
    var location: Location
) : Model {
    private val parts: MutableMap<String, IBodyPart> = mutableMapOf()
    private val parents: MutableMap<String, String> = mutableMapOf()

    init {
        parts["head"] = Head(
            modelStandFactory,
            location.clone().add(0.0, 1.5, 0.0),
            Vector(0.0, 0.0, 0.0),
            Vector(0.0, 0.375, 0.0),
        )
        parents["head"] = "bodyTop"

        parts["bodyBottom"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(0.0, 0.75, 0.0),
            Vector(0.0, -0.25, 0.0),
            Vector(0.0, 0.75, 0.0),
            QuaternionRotation.identity(),
            2, 2, 1
        )
        parents["bodyBottom"] = "char"

        parts["bodyTop"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(0.0, 0.75, 0.0),
            Vector(0.0, -0.1875, 0.0),
            Vector(0.0, 0.375, 0.0),
            QuaternionRotation.identity(),
            2, 2, 1
        )
        parents["bodyTop"] = "bodyBottom"

        parts["leftLegTop"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(0.125, 0.75, 0.0),
            Vector(0.0, 0.25, 0.0),
            Vector(0.125, 0.75, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["leftLegTop"] = "char"

        parts["leftLegBottom"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(0.125, 0.75, 0.0),
            Vector(0.0, 0.1875, 0.0),
            Vector(0.0, -0.375, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["leftLegBottom"] = "leftLegTop"

        parts["rightLegTop"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(-0.125, 0.75, 0.0),
            Vector(0.0, 0.25, 0.0),
            Vector(-0.125, 0.75, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["rightLegTop"] = "char"

        parts["rightLegBottom"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(-0.125, 0.75, 0.0),
            Vector(0.0, 0.1875, 0.0),
            Vector(0.0, -0.375, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["rightLegBottom"] = "rightLegTop"

        parts["leftArmTop"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(0.375, 1.375, 0.0),
            Vector(0.0, 0.125, 0.0),
            Vector(0.375, 0.25, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["leftArmTop"] = "bodyTop"

//        parts["leftArmBottom"] = MiniSkullsPart(
//            modelStandFactory,
//            location.clone().add(0.375, 1.375, 0.0),
//            Vector(0.0, 0.125, 0.0),
//            Vector(0.0, -0.25, 0.0),
//            QuaternionRotation.identity(),
//            1, 2, 1
//        )
        parts["leftArmBottom"] = MiniSkullsPart2(
            modelStandFactory,
            location.clone().add(0.375, 1.375, 0.0),
            Vector(0.0, 0.125, 0.0),
            Vector(0.0, -0.25, 0.0),
            QuaternionRotation.identity(),
            listOf(
                MiniSkullsPart2.MiniSkullData(Vector(0.0, 0.125, 0.0), UvConverterData(actions = listOf(
                    UvConverterAction(0, 0, 64, 64, 0, 0, 64, 64)
                ))),
                MiniSkullsPart2.MiniSkullData(Vector(0.0, -0.125, 0.0), UvConverterData(actions = listOf(
                    UvConverterAction(0, 0, 64, 64, 0, 0, 64, 64)
                )))
            )
        )
        parents["leftArmBottom"] = "leftArmTop"

        parts["rightArmTop"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(-0.375, 1.375, 0.0),
            Vector(0.0, 0.125, 0.0),
            Vector(-0.375, 0.25, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["rightArmTop"] = "bodyTop"

        parts["rightArmBottom"] = MiniSkullsPart(
            modelStandFactory,
            location.clone().add(-0.375, 1.375, 0.0),
            Vector(0.0, 0.125, 0.0),
            Vector(0.0, -0.25, 0.0),
            QuaternionRotation.identity(),
            1, 2, 1
        )
        parents["rightArmBottom"] = "rightArmTop"
    }


    var pose: Map<String, PosRot> = HashMap()

    override fun remove() {
        parts.values.forEach { it.remove() }
        parts.clear()
    }

    private fun pr3d(
        location: Location,
        pos: Vector,
        rotation: QuaternionRotation,
        vector: Vector = Vector(),
    ): Location {
        return location.clone().add(MathShit.polarRotate3D(pos.add(vector), rotation))
    }

    private fun updatePose() {
        val charPosePosRot = (pose["char"] ?: PosRot())
        val resultRotate = MathShit.polarRotate2D(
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
        part: IBodyPart,
        partPosRot: PosRot,
        parentLocRot: LocRot
    ) {
        part.location = pr3d(parentLocRot.location, partPosRot.position.add(part.offset), parentLocRot.rotation)
        part.rotation = partPosRot.rotation.multiply(parentLocRot.rotation)
        part.update()
    }

    fun loadPose(pose: Map<String, PosRot>, location: Location) {
        this.location = location
        this.pose = pose
        updatePose()
    }

    fun getPart(name: String): IBodyPart? = parts[name]
    fun setSkin(skinUrl: String) {
        parts.values.forEach {
            if (it is MiniSkullsPart2) it.setSkin(skinUrl)
        }
    }
}