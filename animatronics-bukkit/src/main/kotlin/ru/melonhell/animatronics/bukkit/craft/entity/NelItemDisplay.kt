package ru.melonhell.animatronics.bukkit.craft.entity


import org.bukkit.Bukkit
import org.bukkit.entity.EntityType
import org.bukkit.entity.ItemDisplay
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitItemStack.Companion.unwrap
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.jomlFloat
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapper.*
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.nmsentitylib.entity.base.NelEntityBukkit
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld
import org.bukkit.entity.ItemDisplay.ItemDisplayTransform as BukkitItemDisplayTransform
import org.bukkit.util.Transformation as BukkitTransformation

class NelItemDisplay(
    override var world: UmaWorld,
    override var location: Vector3D,
    nmsEntityLib: NmsEntityLib,
    private val plugin: JavaPlugin,
) : ItemDisplayWrapper {
    val entity: ItemDisplay
    override var item: ItemStackWrapper? = null
    override var transformation: Transformation = Transformation()
    override var itemDisplayTransform: ItemDisplayTransform = ItemDisplayTransform.NONE
    override var interpolationDelay: Int = 0
    override var interpolationDuration: Int = 0

    init {
        entity = nmsEntityLib.spawnEntity(
            location.bukkitLocation(world.unwrap()),
            EntityType.ITEM_DISPLAY,
            CreatureSpawnEvent.SpawnReason.CUSTOM,
            {
                it.disableMetaAutoUpdate = true
            }
        ) as ItemDisplay
    }

    override fun update() {
        entity.itemStack = item?.unwrap()
        entity.transformation = transformation.bukkit()
        entity.itemDisplayTransform = itemDisplayTransform.bukkit()
        entity.interpolationDelay = interpolationDelay
        entity.interpolationDuration = interpolationDuration

        entity.teleport(location.bukkitLocation(world.unwrap()))

        (entity as NelEntityBukkit).sendMetaChanges()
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