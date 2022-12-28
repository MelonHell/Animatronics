package ru.melonhell.animatronics2.bukkit.modelStands.nel

import org.bukkit.entity.ArmorStand
import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.modelStands.base.NelModelStand
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.nmsentitylib.NmsEntityLib

class NelSingleModelStand(
    nmsEntityLib: NmsEntityLib,
    override var location: EntityLocation
) : NelModelStand() {
    private val packetStand: ArmorStand

    init {
        packetStand = nmsEntityLib.spawnEntity(location.bukkit(), EntityType.ARMOR_STAND) {
            setStandData(it as ArmorStand)
        } as ArmorStand
    }

    override fun remove() {
        packetStand.remove()
    }

    override fun update() {
        setStandData(packetStand)
        packetStand.teleport(location.bukkit())
    }
}