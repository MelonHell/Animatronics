package ru.melonhell.animatronics.minestom.models.stand

import net.minestom.server.coordinate.Pos
import net.minestom.server.entity.Entity
import net.minestom.server.entity.EntityType
import net.minestom.server.entity.LivingEntity
import net.minestom.server.entity.metadata.other.AreaEffectCloudMeta
import net.minestom.server.entity.metadata.other.ArmorStandMeta
import net.minestom.server.item.ItemStack
import ru.melonhell.animatronics.core.models.stand.ModelStand
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics.minestom.utils.stat.MinestomConvertUtils.minestom
import ru.melonhell.animatronics.minestom.utils.stat.MinestomConvertUtils.minestomVecDegrees
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomItemStack.Companion.unwrap
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomWorld.Companion.unwrap

class MinestomRidingModelStand(
    override var world: WorldWrapper,
    override var location: EntityLocation
) : ModelStand() {
    private val stand: LivingEntity
    private val aec: Entity

    init {
        val instance = world.unwrap()

        stand = LivingEntity(EntityType.ARMOR_STAND).apply {
            val meta = entityMeta as ArmorStandMeta
            setStandMeta(meta)
            setInstance(instance, vehicleLocation)
        }

        aec = Entity(EntityType.AREA_EFFECT_CLOUD).apply {
            val meta = entityMeta as AreaEffectCloudMeta
            meta.radius = 0f
            meta.isHasNoGravity = true
            setInstance(instance, vehicleLocation)
            addPassenger(stand)
        }
    }

    override fun update() {
        setStandMeta(stand.entityMeta as ArmorStandMeta)
        setStandEquipment()
        aec.teleport(vehicleLocation)
    }

    override fun remove() {
        stand.remove()
        aec.remove()
    }

    private val vehicleLocation: Pos
        get() = location.minestom().add(0.0, -0.35, 0.0)

    private fun setStandMeta(meta: ArmorStandMeta) {
        meta.isInvisible = invisible
        meta.isMarker = marker
        meta.isHasNoGravity = noGravity
        meta.isHasNoBasePlate = noBasePlate
        meta.isSmall = small
        meta.headRotation = headPose.minestomVecDegrees()
        meta.rightArmRotation = rightArmPose.minestomVecDegrees()
    }

    private fun setStandEquipment() {
        stand.helmet = headItem?.unwrap() ?: ItemStack.AIR
        stand.itemInMainHand = rightHandItem?.unwrap() ?: ItemStack.AIR
    }
}