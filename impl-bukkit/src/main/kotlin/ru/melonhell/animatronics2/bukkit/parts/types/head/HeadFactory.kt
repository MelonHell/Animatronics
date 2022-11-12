package ru.melonhell.animatronics2.bukkit.parts.types.head

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.config.data.parts.HeadConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.Part
import ru.melonhell.animatronics2.core.parts.factory.AbstractPartFactory

@Component
class HeadFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractPartFactory<HeadConf>() {
    override fun create(conf: HeadConf, location: AbsolutePosRot, offset: PosRot?, center: Vector3D?): Part {
        return Head(
            modelStandFactory,
            location,
            center ?: conf.center,
            offset ?: conf.offset,
        )
    }
}