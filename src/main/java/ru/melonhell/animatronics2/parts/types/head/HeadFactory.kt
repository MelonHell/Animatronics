package ru.melonhell.animatronics2.parts.types.head

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.parts.IBodyPart
import ru.melonhell.animatronics2.parts.factory.AbstractBodyPartFactory

@Component
class HeadFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractBodyPartFactory<HeadConf>() {
    override fun create(conf: HeadConf, location: Location, offset: Vector?, center: Vector?): IBodyPart {
        return Head(
            modelStandFactory,
            location,
            center ?: conf.center,
            offset ?: conf.offset,
            QuaternionRotation.identity()
        );
    }
}