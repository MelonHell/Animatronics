package ru.melonhell.animatronics.bukkit.models.stand.base

import org.bukkit.inventory.EquipmentSlot
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.eulerAngle
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitItemStack.Companion.unwrap
import ru.melonhell.animatronics.core.models.stand.ModelStand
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
        meta.headPose = headPose.eulerAngle()
        meta.rightArmPose = rightArmPose.eulerAngle()
    }

    fun updateEquipment(equipment: EntityEquipmentWrapper) {
        equipment[EquipmentSlot.HEAD] = headItem?.unwrap()
        equipment[EquipmentSlot.HAND] = rightHandItem?.unwrap()
    }

    fun updateMeta(stand: ElbArmorStand) {
        stand.metadata = stand.metadata.apply { updateMeta(this) }
    }

    fun updateEquipment(stand: ElbArmorStand) {
        stand.equipment = stand.equipment.apply { updateEquipment(this) }
    }
}