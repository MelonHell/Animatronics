package ru.melonhell.animatronics.bukkit.craft.entity


import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class NelItemDisplayFactory(
    private val plugin: JavaPlugin,
    private val nmsEntityLib: NmsEntityLib
) : ItemDisplayWrapperFactory {
    override fun create(world: UmaWorld, location: Vector3D): ItemDisplayWrapper {
        return NelItemDisplay(world, location, nmsEntityLib, plugin)
    }
}