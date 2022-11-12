package ru.melonhell.animatronics2.bukkit.models.skull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Material
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitEulerAngle
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.utils.MinecraftConsts

class HeadSkullModel(
    modelStandFactory: ModelStandFactory,
    location: AbsolutePosRot
) : SkullModel {
    private val stand: ModelStand

    override var texture: String? = null
        set(texture) {
            field = texture
            val equipment = stand.equipment
            equipment[EquipmentSlot.HEAD] = SkinUtils.getHead(texture, null, null, null)
            stand.equipment = equipment
        }

    init {
        val standPos = generatePos(location.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(location))
        val metadata = stand.metadata
        metadata.isNoGravity = true
        metadata.isInvisible = true
        metadata.headPose = standPos.rotation.bukkitEulerAngle()
        metadata.isMarker = true
        metadata.isNoBasePlate = true
        stand.metadata = metadata
        val equipment = stand.equipment
        equipment[EquipmentSlot.HEAD] = ItemStack(Material.PLAYER_HEAD)
        stand.equipment = equipment
    }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = rotation.apply(Vector3D.of(0.0, -0.25, 0.0)).subtract(MinecraftConsts.standHeadAxisPosition)
        return StandPos(position, eulerAngle, 0.0)
    }

    override fun teleport(location: AbsolutePosRot) {
        val standPos = generatePos(location.rotation)
        val metadata = stand.metadata
        metadata.headPose = standPos.rotation.bukkitEulerAngle()
        stand.metadata = metadata
        stand.teleport(standPos.getNewLocation(location))
    }

    override fun remove() {
        stand.remove()
    }

    override val size: Double
        get() = 0.5
}