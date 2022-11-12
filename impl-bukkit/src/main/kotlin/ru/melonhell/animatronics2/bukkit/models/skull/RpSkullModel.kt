package ru.melonhell.animatronics2.bukkit.models.skull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Material
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitEulerAngle
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.setTexture
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.utils.MinecraftConsts

class RpSkullModel(
    modelStandFactory: ModelStandFactory,
    location: AbsolutePosRot,
    private val customModelData: Int
) : SkullModel {
    private val stand: ModelStand

    override var texture: String? = null
        set(texture) {
            field = texture
            val equipment = stand.equipment
            equipment[EquipmentSlot.HAND] = getItemStack(texture)
            stand.equipment = equipment
        }

    init {
        val standPos = generatePos(location.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(location))
        val metadata = stand.metadata
        metadata.isNoGravity = true
        metadata.isInvisible = true
        metadata.rightArmPose = standPos.rotation.bukkitEulerAngle()
        metadata.isMarker = true
        metadata.isNoBasePlate = true
        stand.metadata = metadata
        val equipment = stand.equipment
        equipment[EquipmentSlot.HAND] = getItemStack(null)
        stand.equipment = equipment
    }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = MinecraftConsts.standRightArmAxisPosition.negate()
        return StandPos(position, eulerAngle, 0.0)
    }

    override fun teleport(location: AbsolutePosRot) {
        val standPos = generatePos(location.rotation)
        val metadata = stand.metadata
        metadata.rightArmPose = standPos.rotation.bukkitEulerAngle()
        stand.metadata = metadata
        stand.teleport(standPos.getNewLocation(location))
    }

    private fun getItemStack(texture: String?): ItemStack {
        val item = ItemStack(Material.PLAYER_HEAD)
        val itemMeta = item.itemMeta as SkullMeta
        itemMeta.setCustomModelData(customModelData)
        itemMeta.setTexture(texture, null)
        item.itemMeta = itemMeta
        return item
    }

    override fun remove() {
        stand.remove()
    }

    override val size: Double
        get() = 0.5
}