package ru.melonhell.animatronics2.bukkit.modelStands

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class RespawnModelStand(
    entityFactory: PacketEntityFactory,
    override var location: EntityLocation
) : MelonCoreModelStand() {
    private val packetStand: ElbPacketArmorStand


    init {
        packetStand = entityFactory.spawnEntity(location.bukkit(), EntityType.ARMOR_STAND) as ElbPacketArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun update() {
        packetStand.spawn(
            location.bukkit(),
            packetStand.metadata.apply { updateMeta(this) },
            packetStand.equipment.apply { updateEquipment(this) })
    }
}