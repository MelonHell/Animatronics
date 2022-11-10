package ru.melonhell.animatronics2.parts.types.miniSkullsPart

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.api.AnimatronicsAPI
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.SkinPart
import ru.melonhell.animatronics2.texture.skin.SkinService
import ru.melonhell.animatronics2.texture.skin.skinImage.UrlSkinImage
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.melonhell.animatronics2.utils.data.LocRot
import java.util.stream.Collectors

class MiniSkullsPart(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var offset: Vector,
    override var rotation: QuaternionRotation,
    miniSkullData: List<MiniSkullData>
) : SkinPart {
    private val miniSkulls: Map<MiniSkullModel, MiniSkullData>

    init {
        miniSkulls = miniSkullData.stream().collect(Collectors.toMap({
            val locRot = generateLocRot(it)
            MiniSkullModel(modelStandFactory, locRot.location, locRot.rotation)
        }, { it }))
    }

    override fun remove() {
        miniSkulls.keys.forEach { it.remove() }
    }

    override fun update() {
        miniSkulls.forEach { (skullModel, skullData) ->
            val locRot = generateLocRot(skullData)
            skullModel.teleport(locRot.location, locRot.rotation)
        }
    }

    private fun generateLocRot(miniSkullData: MiniSkullData): LocRot {
        val pos = miniSkullData.offset.clone().subtract(center)
        return LocRot(
            location.clone().add(MathShit.polarRotate3D(pos, this.rotation)),
            rotation
        )
    }

    override fun setSkin(skinUrl: String) {
        val skinService = AnimatronicsAPI.getService(SkinService::class.java)
        val skin = UrlSkinImage(skinUrl)
        miniSkulls.forEach { (skull, data) ->
            skinService.getSkin(skin, data.uvData).whenComplete { skinData, ex ->
                if (skinData != null) skull.texture = skinData.texture
                else if (ex != null) throw ex
            }
        }
    }

    class MiniSkullData(
        val offset: Vector,
        val uvData: UvConverterData
    )
}