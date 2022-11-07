package ru.melonhell.animatronics2.legacy.models.stand.factory

import org.bukkit.Location
import ru.melonhell.animatronics2.legacy.models.stand.ModelStand
import ru.melonhell.animatronics2.legacy.models.stand.SingleModelStand
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

class SingleModelStandFactory
    (private val entityFactory: PacketEntityFactory) : ModelStandFactory {
    override fun create(location: Location): ModelStand {
        return SingleModelStand(entityFactory, location)
    }
}