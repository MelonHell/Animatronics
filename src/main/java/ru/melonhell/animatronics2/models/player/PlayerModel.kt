package ru.melonhell.animatronics2.models.player

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.Model
import ru.melonhell.animatronics2.models.player.parts.Head
import ru.melonhell.animatronics2.models.player.parts.IBodyPart
import ru.melonhell.animatronics2.models.player.parts.SkullsPart
import ru.melonhell.animatronics2.models.pose.PlayerModelPose
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory

class PlayerModel(
    modelStandFactory: ModelStandFactory,
    var location: Location
) : Model {
    var head = Head(
        modelStandFactory,
        location.clone().add(0.0, 1.5, 0.0),
        Vector(0.0, 0.0, 0.0),
        Vector(0.0, 0.375, 0.0),
    )
    var bodyBottom = SkullsPart(
        modelStandFactory,
        location.clone().add(0.0, 0.75, 0.0),
        Vector(0.0, -0.25, 0.0),
        Vector(0.0, 0.75, 0.0),
        QuaternionRotation.identity(),
        2, 2, 1
    )
    var bodyTop = SkullsPart(
        modelStandFactory,
        location.clone().add(0.0, 0.75, 0.0),
        Vector(0.0, -0.1875, 0.0),
        Vector(0.0, 0.375, 0.0),
        QuaternionRotation.identity(),
        2, 2, 1
    )
    var lLegTop = SkullsPart(
        modelStandFactory,
        location.clone().add(0.125, 0.75, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(0.125, 0.75, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var lLegBottom = SkullsPart(
        modelStandFactory,
        location.clone().add(0.125, 0.75, 0.0),
        Vector(0.0, 0.1875, 0.0),
        Vector(0.0, -0.375, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var rLegTop = SkullsPart(
        modelStandFactory,
        location.clone().add(-0.125, 0.75, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(-0.125, 0.75, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var rLegBottom = SkullsPart(
        modelStandFactory,
        location.clone().add(-0.125, 0.75, 0.0),
        Vector(0.0, 0.1875, 0.0),
        Vector(0.0, -0.375, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var lArmTop = SkullsPart(
        modelStandFactory,
        location.clone().add(0.375, 1.375, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(0.375, 0.25, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var lArmBottom = SkullsPart(
        modelStandFactory,
        location.clone().add(0.375, 1.375, 0.0),
        Vector(0.0, 0.1875, 0.0),
        Vector(0.0, -0.375, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var rArmTop = SkullsPart(
        modelStandFactory,
        location.clone().add(-0.375, 1.375, 0.0),
        Vector(0.0, 0.25, 0.0),
        Vector(-0.375, 0.25, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )
    var rArmBottom = SkullsPart(
        modelStandFactory,
        location.clone().add(-0.375, 1.375, 0.0),
        Vector(0.0, 0.1875, 0.0),
        Vector(0.0, -0.375, 0.0),
        QuaternionRotation.identity(),
        1, 2, 1
    )

    var pose: PlayerModelPose = PlayerModelPose()

    override fun remove() {
        head.remove()
        bodyBottom.remove()
        bodyTop.remove()
        lLegTop.remove()
        lLegBottom.remove()
        rLegTop.remove()
        rLegBottom.remove()
        lArmTop.remove()
        lArmBottom.remove()
        rArmTop.remove()
        rArmBottom.remove()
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
        val resultRotate: Vector2D =
            MathShit.polarRotate2D(pose.charPos.x, pose.charPos.z, Math.toRadians(location.yaw.toDouble()))
        val charLoc = location.clone().add(resultRotate.x, pose.charPos.y, resultRotate.y)

        val charRot = pose.charRot.multiply(
            QuaternionRotation.fromAxisAngle(Vector3D.of(0.0, 1.0, 0.0), Math.toRadians(location.yaw.toDouble()))
        )

        movePart(bodyBottom, pose.bodyPos, pose.bodyRot, charLoc, charRot)

        val bodyBendRot = QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), pose.bodyBend)
        movePart(bodyTop, Vector(), bodyBendRot, bodyBottom)

        movePart(head, pose.headPos, pose.headRot, bodyTop)

        movePart(lArmTop, pose.lArmPos, pose.lArmRot, bodyTop)

        val lArmBendRot = QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), -pose.lArmBend)
        movePart(lArmBottom, Vector(), lArmBendRot, lArmTop)

        movePart(rArmTop, pose.rArmPos, pose.rArmRot, bodyTop)

        val rArmBendRot = QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), -pose.rArmBend)
        movePart(rArmBottom, Vector(), rArmBendRot, rArmTop)

        movePart(lLegTop, pose.lLegPos, pose.lLegRot, charLoc, charRot)

        val lLegBendRot = QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), pose.lLegBend)
        movePart(lLegBottom, Vector(), lLegBendRot, lLegTop)

        movePart(rLegTop, pose.rLegPos, pose.rLegRot, charLoc, charRot)

        val rLegBendRot = QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), pose.rLegBend)
        movePart(rLegBottom, Vector(), rLegBendRot, rLegTop)
    }

    fun movePart(
        part: IBodyPart,
        partPosition: Vector,
        partRotation: QuaternionRotation,
        parent: IBodyPart
    ) {
        movePart(part, partPosition, partRotation, parent.location, parent.rotation)
    }
    fun movePart(
        part: IBodyPart,
        partPosition: Vector,
        partRotation: QuaternionRotation,
        parentLocation: Location,
        parentRotation: QuaternionRotation,
    ) {
        part.location = pr3d(parentLocation, partPosition.add(part.offset), parentRotation)
        part.rotation = partRotation.multiply(parentRotation)
        part.update()
    }

    fun loadPose(pose: PlayerModelPose, location: Location) {
        this.location = location
        this.pose = pose
        updatePose()
    }
}