package ru.melonhell.animatronics.bukkit.models.stand.base

import org.bukkit.entity.ArmorStand
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.eulerAngle
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitItemStack.Companion.unwrap
import ru.melonhell.animatronics.core.models.stand.ModelStand

abstract class NelModelStand : ModelStand() {
    fun setStandData(armorStand: ArmorStand) {
        armorStand.isInvisible = invisible
        armorStand.isMarker = marker
        armorStand.setGravity(!noGravity)
        armorStand.setBasePlate(!noBasePlate)
        armorStand.isSmall = small
        armorStand.headPose = headPose.eulerAngle()
        armorStand.rightArmPose = rightArmPose.eulerAngle()

        armorStand.equipment.helmet = headItem?.unwrap()
        armorStand.equipment.setItemInMainHand(rightHandItem?.unwrap())
    }
}