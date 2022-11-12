package ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.config.data.parts.MiniSkullsPartConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.Part
import ru.melonhell.animatronics2.core.parts.factory.AbstractPartFactory

@Component
class MiniSkullsPartFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractPartFactory<MiniSkullsPartConf>() {
    override fun create(conf: MiniSkullsPartConf, location: AbsolutePosRot, offset: PosRot?, center: Vector3D?): Part {
        return MiniSkullsPart(
            modelStandFactory,
            location,
            center ?: conf.center,
            offset ?: conf.offset,
            conf.skulls.map { MiniSkullsPart.MiniSkullData(it.offset, it.uv) }
        )
    }
}