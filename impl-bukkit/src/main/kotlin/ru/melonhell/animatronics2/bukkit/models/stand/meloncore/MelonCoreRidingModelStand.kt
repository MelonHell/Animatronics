package ru.melonhell.animatronics2.bukkit.models.stand.meloncore

import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.entity.EntityType
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.models.stand.base.MelonCoreModelStand
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbAreaEffectCloud
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

class MelonCoreRidingModelStand(
    entityFactory: EntityFactory,
    override var world: WorldWrapper,
    override var location: EntityLocation
) : MelonCoreModelStand() {
    private val vehicle: ElbAreaEffectCloud
    private val packetStand: ElbArmorStand


    init {
        vehicle = entityFactory.spawnEntity(vehicleLocation, EntityType.AREA_EFFECT_CLOUD) as ElbAreaEffectCloud
        val vehicleMeta = vehicle.metadata
        vehicleMeta.isInvisible = true
        vehicleMeta.radius = 0f
        vehicleMeta.color = 0
        vehicleMeta.isPoint = false
        vehicleMeta.particle = Particle.SPELL
        vehicle.metadata = vehicleMeta
        packetStand = entityFactory.spawnEntity(vehicleLocation, EntityType.ARMOR_STAND) as ElbArmorStand
        vehicle.addPassenger(packetStand)
    }

    override fun remove() {
        vehicle.remove()
        packetStand.remove()
    }

    override fun update() {
        updateMeta(packetStand)
        updateEquipment(packetStand)
        vehicle.teleport(vehicleLocation)
    }

    private val vehicleLocation: Location
        get() = location.bukkit(world.unwrap()).add(0.0, -0.35, 0.0)
}