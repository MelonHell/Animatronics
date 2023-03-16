package ru.melonhell.animatronics.bukkit.models.entity.nel

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplay
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplayFactory
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class NelItemDisplayFactory(
    private val plugin: JavaPlugin,
    private val nmsEntityLib: NmsEntityLib
) : ModelItemDisplayFactory {
    override fun create(world: WorldWrapper, location: Vector3D): ModelItemDisplay {
        return NelItemDisplay(world, location, nmsEntityLib, plugin)
    }

    override val name: String = "NelItemDisplay"
}