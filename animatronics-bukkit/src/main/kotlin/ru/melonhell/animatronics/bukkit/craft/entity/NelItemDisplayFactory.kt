package ru.melonhell.animatronics.bukkit.craft.entity

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

@Singleton
class NelItemDisplayFactory @Inject constructor(
    private val plugin: JavaPlugin,
    private val nmsEntityLib: NmsEntityLib,
) : ItemDisplayWrapperFactory {
    override fun create(world: WorldWrapper, location: Vector3D): ItemDisplayWrapper {
        return NelItemDisplay(world, location, nmsEntityLib, plugin)
    }
}