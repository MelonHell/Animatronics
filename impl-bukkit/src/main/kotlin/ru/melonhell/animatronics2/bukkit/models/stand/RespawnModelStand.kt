package ru.melonhell.animatronics2.bukkit.models.stand

import org.bukkit.Location
import org.bukkit.entity.EntityType
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class RespawnModelStand(
    entityFactory: PacketEntityFactory,
    location: Location
) : ModelStand {
    private val packetStand: ElbPacketArmorStand
    override var equipment: EntityEquipmentWrapper = EntityEquipmentWrapper()

    override var metadata: ArmorStandMetadataWrapper = ArmorStandMetadataWrapper()


    init {
        packetStand = entityFactory.spawnEntity(location, EntityType.ARMOR_STAND) as ElbPacketArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun teleport(location: Location) {
        packetStand.spawn(location, metadata, equipment)
    }

    override val location: Location
        get() = packetStand.location
}