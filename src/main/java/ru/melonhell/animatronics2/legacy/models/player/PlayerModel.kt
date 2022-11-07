package ru.melonhell.animatronics2.legacy.models.player

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.Location
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.legacy.math.MathShit
import ru.melonhell.animatronics2.legacy.models.Model
import ru.melonhell.animatronics2.legacy.models.player.parts.Body
import ru.melonhell.animatronics2.legacy.models.player.parts.Head
import ru.melonhell.animatronics2.legacy.models.player.parts.Limb
import ru.melonhell.animatronics2.legacy.models.pose.PlayerModelPose
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory

class PlayerModel(//<editor-fold defaultstate="collapsed" desc="delombok">
    var modelStandFactory: ModelStandFactory, var location: Location
) : Model {
    var head: Head
    var body: Body
    var lLeg: Limb
    var rLeg: Limb
    var lArm: Limb
    var rArm: Limb

    var pose: PlayerModelPose = PlayerModelPose()

    init {
        head = Head(modelStandFactory, location.clone().add(0.0, 1.5, 0.0))
        body = Body(modelStandFactory, location.clone().add(0.0, 0.75, 0.0), Vector(0.0, -0.375, 0.0))
        lLeg = Limb(modelStandFactory, location.clone().add(0.125, 0.75, 0.0), Vector(0.0, 0.375, 0.0), false)
        rLeg = Limb(modelStandFactory, location.clone().add(-0.125, 0.75, 0.0), Vector(0.0, 0.375, 0.0), true)
        lArm = Limb(modelStandFactory, location.clone().add(0.375, 1.375, 0.0), Vector(0.0, 0.25, 0.0), false)
        rArm = Limb(modelStandFactory, location.clone().add(-0.375, 1.375, 0.0), Vector(0.0, 0.25, 0.0), true)
    }

    override fun remove() {
        head.remove()
        body.remove()
        lLeg.remove()
        rLeg.remove()
        lArm.remove()
        rArm.remove()
    }

    private fun pr3d(
        location: Location,
        pos: Vector?,
        rotation: EulerAngle,
        x: Double,
        y: Double,
        z: Double
    ): Location {
        var pos = pos
        if (pos == null) pos = Vector(0, 0, 0)
        return location.clone().add(MathShit.polarRotate3D(pos.add(Vector(x, y, z)), rotation))
    }

    fun updatePose() {
        val loc: Location
        loc = if (pose.charPos != null) {
            val result_rotate: Vector2D = MathShit.polarRotate2D(
                pose.charPos.x, pose.charPos.z, Math.toRadians(
                    location.yaw.toDouble()
                )
            )
            Location(location.world, result_rotate.x, pose.charPos.y, result_rotate.y).add(
                location
            )
        } else location.clone()
        val rot = pose.charRot.multiply(
            QuaternionRotation.fromAxisAngle(
                Vector3D.of(0.0, 1.0, 0.0), Math.toRadians(
                    location.yaw.toDouble()
                )
            )
        )
        val rotEuler: EulerAngle = MathShit.toEulerAngle(rot)
        val charCenterLoc: Location = loc.clone().add(MathShit.polarRotate3D(0.0, 0.75, 0.0, rot))
        val bodyCenterRot = pose.bodyRot.multiply(rot)
        val bodyCenterLoc: Location =
            charCenterLoc.clone().add(MathShit.polarRotate3D(0.0, 0.375, 0.0, bodyCenterRot))
        val bodyTopRot = pose.charRot
            .multiply(QuaternionRotation.fromAxisAngle(Vector3D.of(-1.0, 0.0, 0.0), Math.toRadians(pose.bodyBend)))
            .multiply(bodyCenterRot)
        val bodyTopRotEuler: EulerAngle = MathShit.toEulerAngle(bodyTopRot)
        val bodyTopLoc: Location =
            bodyCenterLoc.clone().add(MathShit.polarRotate3D(0.0, 0.375, 0.0, bodyTopRot))
        body.location = charCenterLoc
        body.rotation = bodyCenterRot
        body.bendAngle = pose.bodyBend
        body.update()
            head.location = pr3d(bodyTopLoc, pose.headPos, bodyTopRotEuler, 0.0, 0.0, 0.0)
            head.rotation = pose.headRot.multiply(bodyTopRot)
            head.update()

            lArm.location = pr3d(bodyTopLoc, pose.lArmPos, bodyTopRotEuler, 0.375, -0.125, 0.0)
            lArm.rotation = pose.lArmRot.multiply(bodyTopRot)
            lArm.bendAngle = -pose.lArmBend.coerceAtLeast(0.0)
            lArm.update()

            rArm.location = pr3d(bodyTopLoc, pose.rArmPos, bodyTopRotEuler, -0.375, -0.125, 0.0)
            rArm.rotation = pose.rArmRot.multiply(bodyTopRot)
            rArm.bendAngle = -pose.rArmBend.coerceAtLeast(0.0)
            rArm.update()


            lLeg.location = pr3d(loc, pose.lLegPos, rotEuler, 0.125, 0.75, 0.0)
            lLeg.rotation = pose.lLegRot.multiply(rot)
            lLeg.bendAngle = pose.lLegBend.coerceAtLeast(0.0)
            lLeg.update()


            rLeg.location = pr3d(loc, pose.rLegPos, rotEuler, -0.125, 0.75, 0.0)
            rLeg.rotation = pose.rLegRot.multiply(rot)
            rLeg.bendAngle = pose.rLegBend.coerceAtLeast(0.0)
            rLeg.update()

    }

    fun loadPose(pose: PlayerModelPose, location: Location) {
        this.location = location
        this.pose = pose
        updatePose()
    }
}