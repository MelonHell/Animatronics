package ru.melonhell.animatronics2.bukkit.models.stand.nel

import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class NelSingleModelStandFactory(
    private val nmsEntityLib: NmsEntityLib,
    private val plugin: Plugin
) : ModelStandFactory {
    override val name = "NelSingleModelStand"
    override fun create(world: WorldWrapper, location: EntityLocation): ModelStand {
        return NelSingleModelStand(world, location, nmsEntityLib, plugin)
    }
}