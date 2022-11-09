package ru.melonhell.animatronics2.parts.types.miniSkull

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.IBodyPart
import ru.melonhell.animatronics2.parts.factory.AbstractBodyPartFactory

@Component
class MiniSkullFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractBodyPartFactory<MiniSkullPart2Conf>() {
    override fun create(conf: MiniSkullPart2Conf, location: Location, offset: Vector?, center: Vector?): IBodyPart {
        return MiniSkullsPart2(
            modelStandFactory,
            location,
            center ?: conf.center,
            offset ?: conf.offset,
            QuaternionRotation.identity(),
            conf.skulls.map { MiniSkullsPart2.MiniSkullData(it.offset, it.uv) }
        );
    }
}