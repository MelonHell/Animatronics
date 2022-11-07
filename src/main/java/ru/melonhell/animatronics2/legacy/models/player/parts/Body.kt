package ru.melonhell.animatronics2.legacy.models.player.parts

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.legacy.math.MathShit
import ru.melonhell.animatronics2.legacy.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory
import kotlin.math.cos
import kotlin.math.sin

class Body @JvmOverloads constructor(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var   axis: Vector,
    override var   rotation: QuaternionRotation = QuaternionRotation.identity()
) : IBodyPartWithBend {
    private val miniSkulls: Array<Array<MiniSkullModel?>> = Array(2) { arrayOfNulls(4) }

    override var bendAngle = 0.0

    init {
        this.location = location
        this.rotation = rotation
        this.axis = axis
        var pos_x: Double
        var pos_y: Double
        var pos_z: Double
        var skull_loc: Location?
        for (w in 0..1) {
            pos_x = w / 4.0f - 0.125f - axis.x
            for (h in 0..3) {
                if (h == 3) {
                    pos_y = cos(bendAngle) / 4.0f + 1 / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = sin(bendAngle) / 4.0f - axis.z
                } else if (h == 2) {
                    pos_y = 1 / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = -axis.z + 0.001
                } else {
                    pos_y = h / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = -axis.z
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, this.rotation))
                val angle: Double = if (h > 1) bendAngle else 0.0
                miniSkulls[w][h] = MiniSkullModel(
                    modelStandFactory,
                    skull_loc,
                    QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
                )
            }
        }
    }

    override fun remove() {
        for (w in 0..1) {
            for (h in 0..3) {
                miniSkulls[w][h]!!.remove()
            }
        }
    }

    override fun update() {
        var pos_x: Double
        var pos_y: Double
        var pos_z: Double
        var skull_loc: Location?
        for (w in 0..1) {
            pos_x = w / 4.0f - 0.125f - axis.x
            for (h in 0..3) {
                if (h == 3) {
                    pos_y = cos(bendAngle) / 4.0f + 1 / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = sin(bendAngle) / 4.0f - axis.z
                } else if (h == 2) {
                    pos_y = 1 / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = -axis.z + 0.001
                } else {
                    pos_y = h / 4.0f - 3 / 8.0f + 0.125f - axis.y
                    pos_z = -axis.z
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation))
                val angle: Double = if (h > 1) bendAngle else 0.0
                miniSkulls[w][h]!!
                    .teleport(
                        skull_loc,
                        QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
                    )
            }
        }
    }

    fun setMiniSkullTexture(w: Int, h: Int, texture: String?) {
        if (h == 0) miniSkulls[w][0]!!.texture = texture
        if (h == 1) {
            miniSkulls[w][1]!!.texture = texture
            miniSkulls[w][2]!!.texture = texture
        }
        if (h == 2) miniSkulls[w][3]!!.texture = texture
    }
}