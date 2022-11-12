package ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.bukkit.models.skull.MiniSkullModel
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.SkinPart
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
            MiniSkullModel(modelStandFactory, absoluteLocation, Vector3D.ZERO, it.offset, it.uvData)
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
        miniSkulls.keys.forEach { skullModel ->
            skullModel.teleport(PosRot(center.negate()), absoluteLocation)
        }
    }

    override var skin: Skin? = null
        set(value) {
            field = value
            miniSkulls.keys.forEach {
                it.skin = value
            }
        }

    class MiniSkullData(
        val offset: PosRot,
        val uvData: UvConverterData
    )
}