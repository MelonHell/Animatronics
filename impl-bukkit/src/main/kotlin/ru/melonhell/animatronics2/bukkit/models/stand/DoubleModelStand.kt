package ru.melonhell.animatronics2.bukkit.models.stand

import org.bukkit.Location
import org.bukkit.entity.EntityType
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class DoubleModelStand @JvmOverloads constructor(
    entityFactory: EntityFactory,
    override var location: Location,
    size: Int = 3
) : ModelStand {
    private val armorStands: Array<ElbPacketArmorStand>
    private val emptyEquipment = EntityEquipmentWrapper()
    override var equipment = EntityEquipmentWrapper()
        set(value) {
            field = value
            armorStands[index].equipment = value
        }
    override var metadata = ArmorStandMetadataWrapper()

    private var index = 0

    init {
        armorStands = Array(size) {
            entityFactory.spawnEntity(location, EntityType.ARMOR_STAND) as ElbPacketArmorStand
        }
    }

    override fun remove() {
        armorStands.forEach { it.remove() }
    }

    override fun teleport(location: Location) {
        this.location = location
        armorStands[getIndex(index - 1)].spawn(location, metadata, emptyEquipment)
        armorStands[index].equipment = equipment
        index = getIndex(index + 1)
    }

    private fun getIndex(index: Int): Int {
        return (armorStands.size + index) % armorStands.size
    }
}