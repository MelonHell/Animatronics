package ru.melonhell.animatronics2.bukkit.models.stand

import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.entity.EntityType
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.entity.ElbAreaEffectCloud
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand
import ru.melonhell.meloncore.entitylib.entity.ElbEntity

class RidingModelStand(
    entityFactory: EntityFactory,
    location: Location
) : ModelStand {
    private val vehicle: ElbAreaEffectCloud
    private val packetStand: ElbArmorStand
    override var equipment: EntityEquipmentWrapper = EntityEquipmentWrapper()
        set(equipment) {
            field = equipment
            packetStand.equipment = equipment
        }
    override var metadata: ArmorStandMetadataWrapper = ArmorStandMetadataWrapper()
        set(metadata) {
            field = metadata
            packetStand.metadata = metadata
        }

    init {
        vehicle = entityFactory.spawnEntity(location, EntityType.AREA_EFFECT_CLOUD) as ElbAreaEffectCloud
        val vehicleMeta = vehicle.metadata
        vehicleMeta.isInvisible = true
        vehicleMeta.radius = 0f
        vehicleMeta.color = 0
        vehicleMeta.isPoint = false
        vehicleMeta.particle = Particle.SPELL
        vehicle.metadata = vehicleMeta
        packetStand = entityFactory.spawnEntity(location, EntityType.ARMOR_STAND) as ElbArmorStand
        vehicle.addPassenger(packetStand)
    }

    override fun remove() {
        vehicle.remove()
        packetStand.remove()
    }

    override fun teleport(location: Location) {
        vehicle.teleport(location.clone().add(0.0, -0.35, 0.0))
    }

    override val location: Location
        get() = packetStand.location
}