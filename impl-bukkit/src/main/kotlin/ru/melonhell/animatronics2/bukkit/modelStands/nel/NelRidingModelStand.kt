package ru.melonhell.animatronics2.bukkit.modelStands.nel

import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.entity.AreaEffectCloud
import org.bukkit.entity.ArmorStand
import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.modelStands.base.NelModelStand
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.nmsentitylib.NmsEntityLib

class NelRidingModelStand(
    nmsEntityLib: NmsEntityLib,
    override var location: EntityLocation
) : NelModelStand() {
    private val vehicle: AreaEffectCloud
    private val packetStand: ArmorStand

    init {
        vehicle = nmsEntityLib.spawnEntity(vehicleLocation, EntityType.AREA_EFFECT_CLOUD) {
            it as AreaEffectCloud
            it.radius = 0f
            it.color = Color.BLACK
            it.particle = Particle.SPELL
        } as AreaEffectCloud
        packetStand = nmsEntityLib.spawnEntity(vehicleLocation, EntityType.ARMOR_STAND) {
            setStandData(it as ArmorStand)
        } as ArmorStand
        vehicle.addPassenger(packetStand)
    }

    override fun remove() {
        vehicle.remove()
        packetStand.remove()
    }

    override fun update() {
        setStandData(packetStand)

        vehicle.teleport(vehicleLocation, true, false)
    }

    private val vehicleLocation: Location
        get() = location.bukkit().add(0.0, -0.35, 0.0)
}