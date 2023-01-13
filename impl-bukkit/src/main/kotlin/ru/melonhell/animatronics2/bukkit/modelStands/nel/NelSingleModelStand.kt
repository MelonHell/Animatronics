package ru.melonhell.animatronics2.bukkit.modelStands.nel

import org.bukkit.Bukkit
import org.bukkit.entity.ArmorStand
import org.bukkit.entity.EntityType
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.plugin.Plugin
import ru.melonhell.animatronics2.bukkit.modelStands.base.NelModelStand
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.nmsentitylib.NmsEntityLib

class NelSingleModelStand(
    override var location: EntityLocation,
    nmsEntityLib: NmsEntityLib,
    private val plugin: Plugin
) : NelModelStand() {
    private val packetStand: ArmorStand

    init {
        packetStand = nmsEntityLib.spawnEntity(
            location.bukkit(),
            EntityType.ARMOR_STAND,
            CreatureSpawnEvent.SpawnReason.CUSTOM,
            {
                setStandData(it as ArmorStand)
            }) as ArmorStand
    }

    override fun remove() {
        Bukkit.getScheduler().runTask(plugin, Runnable { packetStand.remove() })
    }

    override fun update() {
        setStandData(packetStand)
        packetStand.teleport(location.bukkit())
    }
}