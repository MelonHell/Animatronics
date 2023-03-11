package ru.melonhell.animatronics2.bukkit.models.stand.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class MelonCoreSingleModelStand(
    entityFactory: EntityFactory,
    override var world: WorldWrapper,
    override var location: EntityLocation
) : MelonCoreModelStand() {
    private val packetStand: ElbArmorStand

    init {
        packetStand = entityFactory.spawnEntity(location.bukkit(world.unwrap()), EntityType.ARMOR_STAND) as ElbArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun update() {
        updateMeta(packetStand)
        updateEquipment(packetStand)
        packetStand.teleport(location.bukkit(world.unwrap()))
    }
}