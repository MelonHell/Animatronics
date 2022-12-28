package ru.melonhell.animatronics2.bukkit.modelStands.nel

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class NelSingleModelStandFactory(
    private val nmsEntityLib: NmsEntityLib
) : ModelStandFactory {
    override val name = "NelSingleModelStand"
    override fun create(location: EntityLocation): ModelStand {
        return NelSingleModelStand(nmsEntityLib, location)
    }
}