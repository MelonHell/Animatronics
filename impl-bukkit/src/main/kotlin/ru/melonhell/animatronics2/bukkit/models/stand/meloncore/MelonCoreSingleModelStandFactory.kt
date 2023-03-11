package ru.melonhell.animatronics2.bukkit.models.stand.meloncore

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class MelonCoreSingleModelStandFactory(
    private val entityFactory: PacketEntityFactory
) : ModelStandFactory {
    override val name = "MelonCoreSingleModelStand"
    override fun create(world: WorldWrapper, location: EntityLocation): ModelStand {
        return MelonCoreSingleModelStand(entityFactory, world, location)
    }
}