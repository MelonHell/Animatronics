package ru.melonhell.animatronics2.parts.types.head

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.models.simple.SkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.SkinPart
import ru.melonhell.animatronics2.texture.skin.SkinDataConverter

class Head(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var offset: Vector,
    override var rotation: QuaternionRotation = QuaternionRotation.identity()
) : SkinPart {
    private val skullModel = SkullModel(modelStandFactory, location, rotation)

    override fun update() {
        skullModel.teleport(location, rotation)
    }

    override fun setSkin(skinUrl: String) {
        skullModel.texture = SkinDataConverter.urlToTexture(skinUrl)
    }

    override fun remove() {
        skullModel.remove()
    }
}