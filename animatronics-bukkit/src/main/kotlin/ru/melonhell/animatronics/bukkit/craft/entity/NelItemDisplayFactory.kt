package ru.melonhell.animatronics.bukkit.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class NelItemDisplayFactory(
    private val plugin: JavaPlugin,
    private val nmsEntityLib: NmsEntityLib
) : ItemDisplayWrapperFactory {
    override fun create(world: WorldWrapper, location: Vector3D): ItemDisplayWrapper {
        return NelItemDisplay(world, location, nmsEntityLib, plugin)
    }
}