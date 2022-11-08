package ru.melonhell.animatronics2.models.player.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.models.simple.SkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory

class Head(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var offset: Vector,
    override var rotation: QuaternionRotation = QuaternionRotation.identity()
) : IBodyPart {
    private val skullModel = SkullModel(modelStandFactory, location, rotation)

    override fun update() {
        skullModel.teleport(location, rotation)
    }

    override fun remove() {
        skullModel.remove()
    }

    fun setTexture(texture: String?) {
        skullModel.texture = texture
    }
}