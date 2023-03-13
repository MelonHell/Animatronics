package ru.melonhell.animatronics.bukkit.models.stand.meloncore

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.models.stand.ModelStand
import ru.melonhell.animatronics.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class MelonCoreMultiModelStandFactory(
    private val entityFactory: PacketEntityFactory
) : ModelStandFactory {
    override val name = "MelonCoreMultiModelStand"
    override fun create(world: WorldWrapper, location: EntityLocation): ModelStand {
        return MelonCoreMultiModelStand(entityFactory, world, location)
    }
}