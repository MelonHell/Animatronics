package ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.bukkit.app.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.simple.MiniSkullModel
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.SkinPart
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import java.util.stream.Collectors

class MiniSkullsPart(
    modelStandFactory: ModelStandFactory,
    spawnLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    miniSkullData: List<MiniSkullData>,
) : SkinPart {
    private val miniSkulls: Map<MiniSkullModel, MiniSkullData>
    override var absoluteLocation = spawnLocation
        private set

    init {
        miniSkulls = miniSkullData.stream().collect(Collectors.toMap({
            val locRot = generateLocRot(it)
            MiniSkullModel(modelStandFactory, locRot)
        }, { it }))
    }

    override fun remove() {
        miniSkulls.keys.forEach { it.remove() }
    }

    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        absoluteLocation = AbsolutePosRot(
            parent.world,
            parent.position.add(parent.rotation.apply(pose.position.add(offset.position))),
            parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        )
        miniSkulls.forEach { (skullModel, skullData) ->
            val locRot = generateLocRot(skullData)
            skullModel.teleport(locRot)
        }
    }

    private fun generateLocRot(miniSkullData: MiniSkullData): AbsolutePosRot {
        val pos = miniSkullData.offset.position.subtract(center)
        return AbsolutePosRot(
            absoluteLocation.world,
            absoluteLocation.position.add(absoluteLocation.rotation.apply(pos)),
            absoluteLocation.rotation.multiply(miniSkullData.offset.rotation)
        )
    }

    override fun setSkin(skin: Skin) {
        val skinService = AnimatronicsAPI.getService(SkinService::class.java)
        miniSkulls.forEach { (skull, data) ->
            skinService.getTexture(skin, data.uvData).whenComplete { texture, ex ->
                if (ex != null) ex.printStackTrace()
                else skull.texture = texture
            }
        }
    }

    class MiniSkullData(
        val offset: PosRot,
        val uvData: UvConverterData
    )
}