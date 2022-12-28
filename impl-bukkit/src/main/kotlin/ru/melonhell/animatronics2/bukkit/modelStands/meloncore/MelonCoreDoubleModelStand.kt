package ru.melonhell.animatronics2.bukkit.modelStands.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.modelStands.base.MelonCoreModelStand
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class MelonCoreDoubleModelStand @JvmOverloads constructor(
    entityFactory: EntityFactory,
    override var location: EntityLocation,
    size: Int = 3
) : MelonCoreModelStand() {
    private val armorStands: Array<ElbPacketArmorStand>
    private val emptyEquipment = EntityEquipmentWrapper()

    private var index = 0

    init {
        armorStands = Array(size) {
            entityFactory.spawnEntity(location.bukkit(), EntityType.ARMOR_STAND) as ElbPacketArmorStand
        }
    }

    override fun remove() {
        armorStands.forEach { it.remove() }
    }

    override fun update() {
        val stand = armorStands[getIndex(index - 1)]
        stand.spawn(location.bukkit(), stand.metadata.apply { updateMeta(this) }, emptyEquipment)
        updateEquipment(armorStands[index])
        incrementIndex()
    }

    private fun getIndex(index: Int): Int {
        return (armorStands.size + index) % armorStands.size
    }

    private fun incrementIndex() {
        index = getIndex(index + 1)
    }
}