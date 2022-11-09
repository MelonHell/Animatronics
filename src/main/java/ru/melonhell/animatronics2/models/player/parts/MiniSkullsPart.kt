package ru.melonhell.animatronics2.models.player.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.IBodyPart
import ru.melonhell.animatronics2.utils.LocRot
import java.awt.image.BufferedImage

class MiniSkullsPart(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var offset: Vector,
    override var rotation: QuaternionRotation,
    val sizeX: Int,
    val sizeY: Int,
    val sizeZ: Int
) : IBodyPart {
    private val SKULL_SIZE = 0.25
    private val HALF_SKULL_SIZE = SKULL_SIZE / 2.0
    private val miniSkulls: Array<Array<Array<MiniSkullModel>>>

    init {
        miniSkulls = Array(sizeX) { ix ->
            Array(sizeY) { iy ->
                Array(sizeZ) { iz ->
                    val locRot = generateLocRot(ix, iy, iz)
                    MiniSkullModel(modelStandFactory, locRot.location, locRot.rotation)
                }
            }
        }
    }

    override fun remove() {
        for (ix in 0 until sizeX) {
            for (iy in 0 until sizeY) {
                for (iz in 0 until sizeZ) {
                    miniSkulls[ix][iy][iz].remove()
                }
            }
        }
    }

    override fun update() {
        for (ix in 0 until sizeX) {
            for (iy in 0 until sizeY) {
                for (iz in 0 until sizeZ) {
                    val locRot = generateLocRot(ix, iy, iz)
                    miniSkulls[ix][iy][iz].teleport(locRot.location, locRot.rotation)
                }
            }
        }
    }

    private fun generateLocRot(ix: Int, iy: Int, iz: Int): LocRot {
        val posX = (ix * SKULL_SIZE) - ((sizeX - 1) * HALF_SKULL_SIZE) - center.x
        val posY = (iy * SKULL_SIZE) - ((sizeY - 1) * HALF_SKULL_SIZE) - center.y
        val posZ = (iz * SKULL_SIZE) - ((sizeZ - 1) * HALF_SKULL_SIZE) - center.z
        return LocRot(
            location.clone().add(MathShit.polarRotate3D(posX, posY, posZ, this.rotation)),
            rotation
        )
    }

    fun setSkin(skin: BufferedImage) {

    }

    fun setMiniSkullTexture(ix: Int, iy: Int, iz: Int, texture: String?) {
        if (ix in 0 until sizeX && iy in 0 until sizeY && iz in 0 until sizeZ) {
            miniSkulls[ix][iy][iz].texture = texture
        }
    }
}