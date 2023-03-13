package ru.melonhell.animatronics.bukkit.models.stand.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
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