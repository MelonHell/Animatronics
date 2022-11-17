package ru.melonhell.animatronics2.bukkit.modelStands

import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class SingleModelStand(
    entityFactory: EntityFactory,
    override var location: EntityLocation
) : MelonCoreModelStand() {
    private val packetStand: ElbArmorStand

    init {
        packetStand = entityFactory.spawnEntity(location.bukkit(), EntityType.ARMOR_STAND) as ElbArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun update() {
        updateMeta(packetStand)
        updateEquipment(packetStand)
        packetStand.teleport(location.bukkit())
    }
}