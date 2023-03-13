package ru.melonhell.animatronics.bukkit.models.stand.nel

import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.models.stand.ModelStand
import ru.melonhell.animatronics.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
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