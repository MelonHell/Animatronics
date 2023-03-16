package ru.melonhell.animatronics.bukkit.models.entity.nel

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Bukkit
import org.bukkit.entity.EntityType
import org.bukkit.entity.ItemDisplay
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitItemStack.Companion.unwrap
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplay
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

class NelItemDisplay(
    override var world: WorldWrapper,
    override var location: Vector3D,
    nmsEntityLib: NmsEntityLib,
    private val plugin: JavaPlugin
) : ModelItemDisplay() {
    val entity: ItemDisplay

    init {
        entity = nmsEntityLib.spawnEntity(
            location.bukkitLocation(world.unwrap()),
            EntityType.ITEM_DISPLAY,
        ) as ItemDisplay
        entity.itemDisplayTransform = ItemDisplay.ItemDisplayTransform.FIXED
    }

    override fun update() {
        entity.itemStack = item?.unwrap()
        val transformation = entity.transformation

        entity.transformation = Transformation(
            transformation.translation,
            Quaternionf(rotation.quaternion.x, rotation.quaternion.y, rotation.quaternion.z, rotation.quaternion.w),
            Vector3f(scale.x.toFloat(), scale.y.toFloat(), scale.z.toFloat()),
            transformation.rightRotation
        )

        entity.teleport(location.bukkitLocation(world.unwrap()))
    }

    override fun remove() {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            entity.remove()
        })
    }
}