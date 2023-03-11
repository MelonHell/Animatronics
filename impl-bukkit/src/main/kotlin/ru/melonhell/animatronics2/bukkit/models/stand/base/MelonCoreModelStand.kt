package ru.melonhell.animatronics2.bukkit.models.stand.base

import org.bukkit.inventory.EquipmentSlot
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitItemStackWrapper
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkitEulerAngle
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand

abstract class MelonCoreModelStand : ModelStand() {
    fun updateMeta(meta: ArmorStandMetadataWrapper) {
        meta.isInvisible = invisible
        meta.isMarker = marker
        meta.isNoGravity = noGravity
        meta.isNoBasePlate = noBasePlate
        meta.isSmall = small
        meta.headPose = headPose.bukkitEulerAngle()
        meta.rightArmPose = rightArmPose.bukkitEulerAngle()
    }

    fun updateEquipment(equipment: EntityEquipmentWrapper) {
        equipment[EquipmentSlot.HEAD] = (headItem as BukkitItemStackWrapper?)?.handle
        equipment[EquipmentSlot.HAND] = (rightHandItem as BukkitItemStackWrapper?)?.handle
    }

    fun updateMeta(stand: ElbArmorStand) {
        stand.metadata = stand.metadata.apply { updateMeta(this) }
    }

    fun updateEquipment(stand: ElbArmorStand) {
        stand.equipment = stand.equipment.apply { updateEquipment(this) }
    }
}