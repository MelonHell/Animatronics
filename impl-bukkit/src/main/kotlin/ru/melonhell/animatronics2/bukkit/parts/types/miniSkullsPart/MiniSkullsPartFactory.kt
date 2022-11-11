package ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.parts.Part
import ru.melonhell.animatronics2.bukkit.parts.factory.AbstractPartFactory

@Component
class MiniSkullsPartFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractPartFactory<MiniSkullsPartConf>() {
    override fun create(conf: MiniSkullsPartConf, location: Location, offset: Vector?, center: Vector?): Part {
        return MiniSkullsPart(
            modelStandFactory,
            location,
            center ?: conf.center,
            offset ?: conf.offset,
            QuaternionRotation.identity(),
            conf.skulls.map { MiniSkullsPart.MiniSkullData(it.offset, it.uv) }
        )
    }
}