package ru.melonhell.animatronics2.bukkit.models.stand.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class MelonCoreRespawnModelStand(
    entityFactory: PacketEntityFactory,
    override var world: WorldWrapper,
    override var location: EntityLocation
) : MelonCoreModelStand() {
    private val packetStand: ElbPacketArmorStand


    init {
        packetStand = entityFactory.spawnEntity(location.bukkit(world.unwrap()), EntityType.ARMOR_STAND) as ElbPacketArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun update() {
        packetStand.spawn(
            location.bukkit(world.unwrap()),
            packetStand.metadata.apply { updateMeta(this) },
            packetStand.equipment.apply { updateEquipment(this) })
    }
}