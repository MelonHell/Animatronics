package ru.melonhell.animatronics2.bukkit.models.stand.factory

import org.bukkit.Location
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand
import ru.melonhell.animatronics2.bukkit.models.stand.MultiModelStand
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class MultiModelStandFactory(
    private val entityFactory: PacketEntityFactory
) : ModelStandFactory {
    override fun create(location: Location): ModelStand {
        return MultiModelStand(entityFactory, location)
    }
}