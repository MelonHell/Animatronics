package ru.melonhell.animatronics2.parts.types.miniSkull

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.api.AnimatronicsAPI
import ru.melonhell.animatronics2.math.MathShit
import ru.melonhell.animatronics2.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.IBodyPart
import ru.melonhell.animatronics2.skins.DataConverter
import ru.melonhell.animatronics2.texture.cache.SkinCacheImpl
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.melonhell.animatronics2.utils.LocRot
import java.util.stream.Collectors

class MiniSkullsPart2(
    modelStandFactory: ModelStandFactory,
    override var location: Location,
    override var center: Vector,
    override var offset: Vector,
    override var rotation: QuaternionRotation,
    miniSkullData: List<MiniSkullData>
) : IBodyPart {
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

    fun setSkin(skinUrl: String) {
        val skinCache = AnimatronicsAPI.getService(SkinCacheImpl::class.java)
        val dataConverter = AnimatronicsAPI.getService(DataConverter::class.java)
        miniSkulls.forEach { (skull, data) ->
            skinCache.getSkin(skinUrl, data.uvData).whenComplete { skullSkinUrl, ex ->
                if (skullSkinUrl != null) skull.texture = dataConverter.urlToTexture(skullSkinUrl)
                else if (ex != null) throw ex
            }
        }
    }

    class MiniSkullData(
        val offset: Vector,
        val uvData: UvConverterData
    )
}