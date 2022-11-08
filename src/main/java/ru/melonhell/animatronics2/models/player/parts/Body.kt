package ru.melonhell.animatronics2.models.player.parts

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.utils.LocRot
import kotlin.math.cos
import kotlin.math.sin

class Body @JvmOverloads constructor(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var clip: Vector,
    override var rotation: QuaternionRotation = QuaternionRotation.identity(),
) : IBodyPartWithBend {
    private val miniSkulls: Array<Array<MiniSkullModel>>

    override var bendAngle = 0.0

    init {
        miniSkulls = Array(2) { w ->
            Array(4) { h ->
                val locRot = generateLocRot(w, h)
                MiniSkullModel(modelStandFactory, locRot.location, locRot.rotation)
            }
        }
    }

    override fun remove() {
        for (w in 0..1) {
            for (h in 0..3) {
                miniSkulls[w][h].remove()
            }
        }
    }

    override fun update() {
        for (w in 0..1) {
            for (h in 0..3) {
                val locRot = generateLocRot(w, h)
                miniSkulls[w][h].teleport(locRot.location, locRot.rotation)
            }
        }
    }

    private fun generateLocRot(w: Int, h: Int): LocRot {
        val SKULL_SIZE = 0.25
        val HALF_SKULL_SIZE = SKULL_SIZE / 2.0

        val posX: Double = w * SKULL_SIZE - HALF_SKULL_SIZE - center.x
        val posY: Double
        val posZ: Double
        if (h == 3) {
            posY = ((cos(bendAngle) + 1) * SKULL_SIZE) - (3 / 8.0f) + HALF_SKULL_SIZE - center.y
            posZ = sin(bendAngle) * SKULL_SIZE - center.z
        } else if (h == 2) {
            posY = SKULL_SIZE - (3 / 8.0f) + HALF_SKULL_SIZE - center.y
            posZ = -center.z + 0.001
        } else {
            posY = h * SKULL_SIZE - (3 / 8.0f) + HALF_SKULL_SIZE - center.y
            posZ = -center.z
        }
        val angle: Double = if (h > 1) bendAngle else 0.0
        return LocRot(
            location.clone().add(MathShit.polarRotate3D(posX, posY, posZ, this.rotation)),
            QuaternionRotation.fromAxisAngle(Vector3D.of(1.0, 0.0, 0.0), angle).multiply(rotation)
        )
    }

    fun setMiniSkullTexture(w: Int, h: Int, texture: String?) {
        if (h == 0) miniSkulls[w][0].texture = texture
        if (h == 1) {
            miniSkulls[w][1].texture = texture
            miniSkulls[w][2].texture = texture
        }
        if (h == 2) miniSkulls[w][3].texture = texture
    }
}