package ru.melonhell.animatronics2.bukkit.models.stand.meloncore

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class MelonCoreMultiModelStand constructor(
    entityFactory: EntityFactory,
    override var world: WorldWrapper,
    override var location: EntityLocation,
    size: Int = 6
) : MelonCoreModelStand() {
    private val armorStands: Array<ElbArmorStand>
    private val emptyEquipment = EntityEquipmentWrapper()

    private var index = 0

    init {
        armorStands = Array(size) {
            entityFactory.spawnEntity(location.bukkit(world.unwrap()), EntityType.ARMOR_STAND) as ElbArmorStand
        }
    }

    override fun update() {
        updateMeta(armorStands[getIndex(index - 2)])
        armorStands[getIndex(index - 2)].teleport(location.bukkit(world.unwrap()))
        armorStands[getIndex(index - 1)].equipment = emptyEquipment
        updateEquipment(armorStands[index])
        incrementIndex()
    }

    override fun remove() {
        armorStands.forEach { it.remove() }
    }

    private fun getIndex(index: Int): Int {
        return (armorStands.size + index) % armorStands.size
    }

    private fun incrementIndex() {
        index = getIndex(index + 1)
    }
}