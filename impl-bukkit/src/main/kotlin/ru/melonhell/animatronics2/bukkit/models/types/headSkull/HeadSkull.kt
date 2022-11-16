package ru.melonhell.animatronics2.bukkit.models.types.headSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Material
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import ru.melonhell.animatronics2.bukkit.legacy.AnimatronicsAPI
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitEulerAngle
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitWorld
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils
import ru.melonhell.animatronics2.bukkit.utils.data.StandPos
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import ru.melonhell.animatronics2.core.utils.MinecraftConsts

class HeadSkull(
    modelStandFactory: ModelStandFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    var uvConverterData: UvConverterData? = null
) : SkinModel {
    private val stand: ModelStand

    init {
        val standPos = generatePos(absoluteLocation.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(absoluteLocation))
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

    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        absoluteLocation = AbsolutePosRot(parent.world, position, rotation)
        val standPos = generatePos(absoluteLocation.rotation)
        val metadata = stand.metadata
        metadata.headPose = standPos.rotation.bukkitEulerAngle()
        stand.metadata = metadata
        stand.teleport(standPos.getNewLocation(position.add(rotation.apply(center.multiply(-1.0))), parent.bukkitWorld()))
    }

    override var skin: Skin? = null
        set(value) {
            field = value
            if (value != null) {
                val skinService = AnimatronicsAPI.getService(SkinService::class.java)
                skinService.getTexture(value, uvConverterData).whenComplete { texture, ex ->
                    if (ex != null) ex.printStackTrace()
                    else this.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    private var texture: String? = null
        set(texture) {
            field = texture
            val equipment = stand.equipment
            equipment[EquipmentSlot.HEAD] = SkinUtils.getHead(texture, null, null, null)
            stand.equipment = equipment
        }
    override fun remove() {
        stand.remove()
    }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = rotation.apply(Vector3D.of(0.0, -0.25, 0.0)).subtract(MinecraftConsts.standHeadAxisPosition)
        return StandPos(position, eulerAngle, 0.0)
    }
}