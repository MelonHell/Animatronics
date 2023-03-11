package ru.melonhell.animatronics2.bukkit.models.stand.nel

import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.entity.AreaEffectCloud
import org.bukkit.entity.ArmorStand
import org.bukkit.entity.EntityType
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.plugin.Plugin
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.models.stand.base.NelModelStand
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

class NelRidingModelStand(
    override var world: WorldWrapper,
    override var location: EntityLocation,
    nmsEntityLib: NmsEntityLib,
    private val plugin: Plugin
) : NelModelStand() {
    private val vehicle: AreaEffectCloud
    private val packetStand: ArmorStand

    init {
        vehicle = nmsEntityLib.spawnEntity(
            vehicleLocation,
            EntityType.AREA_EFFECT_CLOUD,
            CreatureSpawnEvent.SpawnReason.CUSTOM,
            {
                it as AreaEffectCloud
                it.radius = 0f
                it.color = Color.BLACK
                it.particle = Particle.SPELL
            }) as AreaEffectCloud
        packetStand = nmsEntityLib.spawnEntity(
            vehicleLocation,
            EntityType.ARMOR_STAND,
            CreatureSpawnEvent.SpawnReason.CUSTOM,
            {
                setStandData(it as ArmorStand)
            }) as ArmorStand
        vehicle.addPassenger(packetStand)
    }

    override fun remove() {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            vehicle.remove()
            packetStand.remove()
        })
    }

    @Suppress("UnstableApiUsage")
    override fun update() {
        setStandData(packetStand)

        vehicle.teleport(vehicleLocation, true, false)
    }

    private val vehicleLocation: Location
        get() = location.bukkit(world.unwrap()).add(0.0, -0.35, 0.0)
}