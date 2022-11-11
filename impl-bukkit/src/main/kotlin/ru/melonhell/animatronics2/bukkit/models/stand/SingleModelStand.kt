package ru.melonhell.animatronics2.bukkit.models.stand

import org.bukkit.Location
import org.bukkit.entity.EntityType
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class SingleModelStand(
    entityFactory: EntityFactory,
    location: Location
) : ModelStand {
    private val packetStand: ElbArmorStand
    override var equipment: EntityEquipmentWrapper = EntityEquipmentWrapper()
        set(equipment) {
            field = equipment
            packetStand.equipment = equipment
        }
    override var metadata: ArmorStandMetadataWrapper = ArmorStandMetadataWrapper()
        set(metadata) {
            field = metadata
            packetStand.metadata = metadata
        }

    init {
        packetStand = entityFactory.spawnEntity(location, EntityType.ARMOR_STAND) as ElbArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun teleport(location: Location) {
        packetStand.teleport(location)
    }

    override val location: Location
        get() = packetStand.location
}