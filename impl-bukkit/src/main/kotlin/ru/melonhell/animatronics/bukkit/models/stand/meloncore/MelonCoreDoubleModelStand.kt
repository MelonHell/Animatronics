package ru.melonhell.animatronics.bukkit.models.stand.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.entity.ElbPacketArmorStand

class MelonCoreDoubleModelStand constructor(
    entityFactory: EntityFactory,
    override var world: WorldWrapper,
    override var location: EntityLocation,
    size: Int = 3
) : MelonCoreModelStand() {
    private val armorStands: Array<ElbPacketArmorStand>
    private val emptyEquipment = EntityEquipmentWrapper()

    private var index = 0

    init {
        armorStands = Array(size) {
            entityFactory.spawnEntity(location.bukkit(world.unwrap()), EntityType.ARMOR_STAND) as ElbPacketArmorStand
        }
    }

    override fun remove() {
        armorStands.forEach { it.remove() }
    }

    override fun update() {
        val stand = armorStands[getIndex(index - 1)]
        stand.spawn(location.bukkit(world.unwrap()), stand.metadata.apply { updateMeta(this) }, emptyEquipment)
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