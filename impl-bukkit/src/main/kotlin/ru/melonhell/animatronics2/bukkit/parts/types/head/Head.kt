package ru.melonhell.animatronics2.bukkit.parts.types.head

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.api.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.simple.SkullModel
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.parts.SkinPart
import ru.melonhell.animatronics2.bukkit.texture.skin.SkinService
import ru.melonhell.animatronics2.bukkit.texture.skin.skinImage.Skin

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