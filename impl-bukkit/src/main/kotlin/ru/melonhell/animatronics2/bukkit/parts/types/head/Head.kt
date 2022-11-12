package ru.melonhell.animatronics2.bukkit.parts.types.head

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.bukkit.app.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.skull.HeadSkullModel
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.SkinPart
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

class Head(
    modelStandFactory: ModelStandFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot
) : SkinPart {
    private val skullModel = HeadSkullModel(modelStandFactory, absoluteLocation)

    override var skin: Skin? = null
        set(value) {
            field = value
            if (value != null) {
                val skinService = AnimatronicsAPI.getService(SkinService::class.java)
                skinService.getTexture(value).whenComplete { texture, ex ->
                    if (ex != null) ex.printStackTrace()
                    else skullModel.texture = texture
                }
            } else {
                skullModel.texture = null
            }
        }

    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        absoluteLocation = AbsolutePosRot(
            parent.world,
            position.add(rotation.apply(center.multiply(-1.0))),
            rotation
        )
        skullModel.teleport(absoluteLocation)
    }

    override fun remove() {
        skullModel.remove()
    }
}