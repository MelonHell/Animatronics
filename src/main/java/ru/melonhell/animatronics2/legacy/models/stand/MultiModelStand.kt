package ru.melonhell.animatronics2.legacy.models.stand

import org.bukkit.Location
import org.bukkit.entity.EntityType
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class MultiModelStand @JvmOverloads constructor(
    entityFactory: EntityFactory,
    override var location: Location,
    size: Int = 6
) : ModelStand {
    private val armorStands: Array<ElbArmorStand?>
    private val emptyEquipment = EntityEquipmentWrapper()
    override var equipment = EntityEquipmentWrapper()
        set(value) {
            field = value
            armorStands[getIndex(index + 2)]!!.equipment = value
        }
    override var metadata = ArmorStandMetadataWrapper()
        set(metadata) {
            field = metadata
            armorStands[index]!!.metadata = metadata
        }

    private var index = 0

    init {
        armorStands = arrayOfNulls(size)
        for (i in armorStands.indices) {
            armorStands[i] = entityFactory.spawnEntity(location, EntityType.ARMOR_STAND) as ElbArmorStand
        }
    }

    override fun remove() {
        for (armorStand in armorStands) {
            armorStand!!.remove()
        }
    }

    override fun teleport(location: Location) {
        this.location = location
        armorStands[index]!!.teleport(location)
        armorStands[getIndex(index + 1)]!!.equipment = emptyEquipment
        armorStands[getIndex(index + 2)]!!.equipment = equipment
        index = getIndex(index + 1)
    }

    private fun getIndex(index: Int): Int {
        return (armorStands.size + index) % armorStands.size
    }
}