package ru.melonhell.animatronics2.bukkit.modelStands.base

import org.bukkit.entity.ArmorStand
import ru.melonhell.animatronics2.bukkit.data.item.BukkitItemStackWrapper
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitEulerAngle
import ru.melonhell.animatronics2.core.models.stand.ModelStand

abstract class NelModelStand : ModelStand() {
    fun setStandData(armorStand: ArmorStand) {
        armorStand.isInvisible = invisible
        armorStand.isMarker = marker
        armorStand.setGravity(!noGravity)
        armorStand.setBasePlate(!noBasePlate)
        armorStand.isSmall = small
        armorStand.headPose = headPose.bukkitEulerAngle()
        armorStand.rightArmPose = rightArmPose.bukkitEulerAngle()

        armorStand.equipment.helmet = (headItem as BukkitItemStackWrapper?)?.handle
        armorStand.equipment.setItemInMainHand((rightHandItem as BukkitItemStackWrapper?)?.handle)
    }
}