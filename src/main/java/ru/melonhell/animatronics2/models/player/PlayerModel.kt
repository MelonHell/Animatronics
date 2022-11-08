package ru.melonhell.animatronics2.models.player

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.Location
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.Model
import ru.melonhell.animatronics2.models.player.parts.Body
import ru.melonhell.animatronics2.models.player.parts.Head
import ru.melonhell.animatronics2.models.player.parts.Limb
import ru.melonhell.animatronics2.models.pose.PlayerModelPose
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory

class PlayerModel(
    var modelStandFactory: ModelStandFactory,
    var location: Location
) : Model {
    var head = Head(
        modelStandFactory,
        location.clone().add(0.0, 1.5, 0.0),
        Vector(0.0, 0.0, 0.0),
        Vector(0.0, 0.0, 0.0),
    )
    var body = Body(
        modelStandFactory,
        location.clone().add(0.0, 0.75, 0.0),
        Vector(0.0, -0.375, 0.0),
        Vector(0.0, 0.375, 0.0)
    )
    var lLeg = Limb(
        modelStandFactory,
        location.clone().add(0.125, 0.75, 0.0),
        Vector(0.0, 0.375, 0.0),
        Vector(0.125, 0.75, 0.0),
        isRight = false
    )
    var rLeg = Limb(
        modelStandFactory,
        location.clone().add(-0.125, 0.75, 0.0),
        Vector(0.0, 0.375, 0.0),
        Vector(-0.125, 0.75, 0.0),
        isRight = true
    )
    var lArm = Limb(
        modelStandFactory,
        location.clone().add(0.375, 1.375, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(0.375, -0.125, 0.0),
        isRight = false
    )
    var rArm = Limb(
        modelStandFactory,
        location.clone().add(-0.375, 1.375, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(-0.375, -0.125, 0.0),
        isRight = true
    )

    var pose: PlayerModelPose = PlayerModelPose()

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
        pos: Vector,
        rotation: EulerAngle,
        vector: Vector = Vector(),
    ): Location {
        return location.clone().add(MathShit.polarRotate3D(pos.add(vector), rotation))
    }

    private fun updatePose() {
        val resultRotate: Vector2D = MathShit.polarRotate2D(
            pose.charPos.x, pose.charPos.z, Math.toRadians(location.yaw.toDouble())
        )
        val loc = Location(location.world, resultRotate.x, pose.charPos.y, resultRotate.y).add(location)

        val rot = pose.charRot.multiply(
            QuaternionRotation.fromAxisAngle(Vector3D.of(0.0, 1.0, 0.0), Math.toRadians(location.yaw.toDouble()))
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
        val bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0.0, 0.375, 0.0, bodyTopRot))

        body.location = charCenterLoc
        body.rotation = bodyCenterRot
        body.bendAngle = pose.bodyBend
        body.update()

        head.location = pr3d(bodyTopLoc, pose.headPos.add(head.clip), bodyTopRotEuler)
        head.rotation = pose.headRot.multiply(bodyTopRot)
        head.update()

        lArm.location = pr3d(bodyTopLoc, pose.lArmPos.add(lArm.clip), bodyTopRotEuler)
        lArm.rotation = pose.lArmRot.multiply(bodyTopRot)
        lArm.bendAngle = -pose.lArmBend.coerceAtLeast(0.0)
        lArm.update()

        rArm.location = pr3d(bodyTopLoc, pose.rArmPos.add(rArm.clip), bodyTopRotEuler)
        rArm.rotation = pose.rArmRot.multiply(bodyTopRot)
        rArm.bendAngle = -pose.rArmBend.coerceAtLeast(0.0)
        rArm.update()


        lLeg.location = pr3d(loc, pose.lLegPos.add(lLeg.clip), rotEuler)
        lLeg.rotation = pose.lLegRot.multiply(rot)
        lLeg.bendAngle = pose.lLegBend.coerceAtLeast(0.0)
        lLeg.update()


        rLeg.location = pr3d(loc, pose.rLegPos.add(rLeg.clip), rotEuler)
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