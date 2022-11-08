package ru.melonhell.animatronics2.models.player.partsRp

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.player.parts.IBodyPartWithBend
import ru.melonhell.animatronics2.models.simple.SkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import kotlin.math.cos
import kotlin.math.sin

class RpBody @JvmOverloads constructor(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var clip: Vector,
    override var rotation: QuaternionRotation = QuaternionRotation.identity()
) : IBodyPartWithBend {
    private val miniSkulls: Array<SkullModel?> = arrayOfNulls(2)

    override var bendAngle = 0.0

    init {
        var posX: Double
        var posY: Double
        var posZ: Double
        posX = 0.0
        for (h in 0..1) {
            if (h == 1) {
                posY = cos(bendAngle) / 4.0f + 1 / 4.0f - 3 / 8.0f + 0.125f - center.y
                posZ = sin(bendAngle) / 4.0f - center.z
            } else {
                posY = h / 4.0f - 3 / 8.0f + 0.125f - center.y
                posZ = -center.z
            }
            val skullLoc = location.clone().add(MathShit.polarRotate3D(posX, posY, posZ, this.rotation))
            val angle: Double = if (h == 1) bendAngle else 0.0
            miniSkulls[h] = SkullModel(
                modelStandFactory,
                skullLoc,
                QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
            )
        }

    }

    override fun remove() {
        for (h in 0..1) {
            miniSkulls[h]!!.remove()
        }
    }

    override fun update() {
        var posX: Double
        var posY: Double
        var posZ: Double
        posX = 0.0
        for (h in 0..1) {
            if (h == 1) {
                posY = cos(bendAngle) / 4.0f + 1 / 4.0f - 3 / 8.0f + 0.125f - center.y
                posZ = sin(bendAngle) / 4.0f - center.z
            } else {
                posY = h / 4.0f - 3 / 8.0f + 0.125f - center.y
                posZ = -center.z
            }
            val skullLoc = location.clone().add(MathShit.polarRotate3D(posX, posY, posZ, this.rotation))
            val angle: Double = if (h == 1) bendAngle else 0.0
            miniSkulls[h]!!.teleport(
                skullLoc,
                QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
            )
        }
    }

    fun setMiniSkullTexture(w: Int, h: Int, texture: String?) {

    }
}