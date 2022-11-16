package ru.melonhell.animatronics2.bukkit.models.stand.factory

import org.bukkit.Location
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.*
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory

@Component
class ModelStandFactory(
    private val entityFactory: PacketEntityFactory,
    private val mainConfig: MainConfig
) {
    fun create(location: Location): ModelStand {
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