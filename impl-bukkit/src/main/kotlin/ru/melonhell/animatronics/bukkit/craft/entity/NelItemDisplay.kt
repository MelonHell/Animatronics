package ru.melonhell.animatronics.bukkit.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Bukkit
import org.bukkit.entity.EntityType
import org.bukkit.entity.ItemDisplay
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitItemStack.Companion.unwrap
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.jomlFloat
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper.*
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib
import org.bukkit.entity.ItemDisplay.ItemDisplayTransform as BukkitItemDisplayTransform
import org.bukkit.util.Transformation as BukkitTransformation

class NelItemDisplay(
    override var world: WorldWrapper,
    override var location: Vector3D,
    nmsEntityLib: NmsEntityLib,
    private val plugin: JavaPlugin
) : ItemDisplayWrapper {
    val entity: ItemDisplay
    override var item: ItemStackWrapper? = null
    override var transformation: Transformation = Transformation()
    override var itemDisplayTransform: ItemDisplayTransform = ItemDisplayTransform.NONE

    init {
        entity = nmsEntityLib.spawnEntity(
            location.bukkitLocation(world.unwrap()),
            EntityType.ITEM_DISPLAY,
        ) as ItemDisplay
    }

    override fun update() {
        entity.itemStack = item?.unwrap()
        entity.transformation = transformation.bukkit()
        entity.itemDisplayTransform = itemDisplayTransform.bukkit()

        entity.teleport(location.bukkitLocation(world.unwrap()))
    }

    override fun remove() {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            entity.remove()
        })
    }

    companion object {
        fun Transformation.bukkit() = BukkitTransformation(
            translation.jomlFloat(),
            leftRotation.jomlFloat(),
            scale.jomlFloat(),
            rightRotation.jomlFloat()
        )

        fun ItemDisplayTransform.bukkit() = BukkitItemDisplayTransform.valueOf(name)
    }
}