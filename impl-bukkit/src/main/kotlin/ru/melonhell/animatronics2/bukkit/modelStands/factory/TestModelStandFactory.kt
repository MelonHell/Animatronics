package ru.melonhell.animatronics2.bukkit.modelStands.factory

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.modelStands.*
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class TestModelStandFactory(
    private val entityFactory: PacketEntityFactory,
    private val mainConfig: MainConfig
) : ModelStandFactory {
    override fun create(location: EntityLocation): ModelStand {
        return when (val type = mainConfig.data.test.standType.lowercase()) {
            "multi" -> MultiModelStand(entityFactory, location)
            "single" -> SingleModelStand(entityFactory, location)
            "double" -> DoubleModelStand(entityFactory, location)
            "respawn" -> RespawnModelStand(entityFactory, location)
            "riding" -> RidingModelStand(entityFactory, location)
            else -> throw RuntimeException("неизвестный тип стенда $type")
        }
    }
}