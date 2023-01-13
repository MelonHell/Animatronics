package ru.melonhell.animatronics2.bukkit.modelStands.nel

import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class NelRidingModelStandFactory(
    private val nmsEntityLib: NmsEntityLib,
    private val plugin: Plugin
) : ModelStandFactory {
    override val name = "NelRidingModelStand"
    override fun create(location: EntityLocation): ModelStand {
        return NelRidingModelStand(location, nmsEntityLib, plugin)
    }
}