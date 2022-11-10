package ru.melonhell.animatronics2.parts.types.head

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.api.AnimatronicsAPI
import ru.melonhell.animatronics2.models.simple.SkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.SkinPart
import ru.melonhell.animatronics2.texture.skin.SkinDataConverter
import ru.melonhell.animatronics2.texture.skin.SkinService
import ru.melonhell.animatronics2.texture.skin.skinImage.Skin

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

    override fun setSkin(skin: Skin) {
        val skinService = AnimatronicsAPI.getService(SkinService::class.java)
        skinService.getTexture(skin).whenComplete { texture, ex ->
            if (ex != null) ex.printStackTrace()
            else skullModel.texture = texture
        }
    }

    override fun remove() {
        skullModel.remove()
    }
}