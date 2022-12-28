package ru.melonhell.animatronics2.bukkit.modelStands.meloncore

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class MelonCoreRidingModelStandFactory(
    private val entityFactory: PacketEntityFactory
) : ModelStandFactory {
    override val name = "MelonCoreRidingModelStand"
    override fun create(location: EntityLocation): ModelStand {
        return MelonCoreRidingModelStand(entityFactory, location)
    }
}