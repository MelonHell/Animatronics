package ru.melonhell.animatronics2.models.player.parts

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import kotlin.math.cos
import kotlin.math.sin

class Limb(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var clip: Vector,
    override var rotation: QuaternionRotation = QuaternionRotation.identity(),
    isRight: Boolean,
) : IBodyPartWithBend {
    private val miniSkulls: Array<MiniSkullModel?>

    var isRight: Boolean

    override var bendAngle = 0.0

    init {
        miniSkulls = arrayOfNulls(4)
        this.isRight = isRight
        var pos_x: Double
        var pos_y: Double
        var pos_z: Double
        var skull_loc: Location
        for (h in 0..3) {
            if (h < 2) {
                pos_x = -center.x + if (isRight) 0.001 else -0.001
                pos_y = (1 - h) * (-cos(bendAngle) / 4.0f) - center.y
                pos_z = (1 - h) * (-sin(bendAngle) / 4.0f) - center.z + 0.001
            } else {
                pos_x = -center.x
                pos_y = h / 4.0f - 0.5f - center.y
                pos_z = -center.z
            }
            skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation))
            val angle: Double = if (h < 2) bendAngle else 0.0
            miniSkulls[h] = MiniSkullModel(
                modelStandFactory,
                skull_loc,
                QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
            )
        }
    }

    override fun remove() {
        for (h in 0..3) {
            miniSkulls[h]!!.remove()
        }
    }

    override fun update() {
        var pos_x: Double
        var pos_y: Double
        var pos_z: Double
        var skull_loc: Location?
        for (h in 0..3) {
            if (h < 2) {
                pos_x = -center.x + if (isRight) 0.001 else -0.001
                pos_y = (1 - h) * (-cos(bendAngle) / 4.0f) - center.y
                pos_z = (1 - h) * (-sin(bendAngle) / 4.0f) - center.z + 0.001
            } else {
                pos_x = -center.x
                pos_y = h / 4.0f - 0.5f - center.y
                pos_z = -center.z
            }
            skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation))
            val angle: Double = if (h < 2) bendAngle else 0.0
            miniSkulls[h]!!.teleport(
                skull_loc,
                QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
            )
        }
    }

    fun setMiniSkullTexture(h: Int, texture: String?) {
        if (h == 0) miniSkulls[0]!!.texture = texture
        if (h == 1) {
            miniSkulls[1]!!.texture = texture
            miniSkulls[2]!!.texture = texture
        }
        if (h == 2) miniSkulls[3]!!.texture = texture
    }
}