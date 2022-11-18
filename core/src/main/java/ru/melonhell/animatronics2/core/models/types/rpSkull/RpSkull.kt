package ru.melonhell.animatronics2.core.models.types.rpSkull

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics2.core.minecraft.data.*
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import ru.melonhell.animatronics2.core.utils.MinecraftConsts

@DelicateCoroutinesApi
class RpSkull(
    modelStandFactory: ModelStandFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    var uvConverterData: UvConverterData? = null,
    private val customModelData: Int
) : SkinModel {
    private val stand: ModelStand

    init {
        val standPos = generatePos(absoluteLocation.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(absoluteLocation))
        stand.rightArmPose = standPos.rotation
        stand.rightHandItem = createItemStack(null)
        stand.update()
    }

    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        absoluteLocation = AbsolutePosRot(parent.world, position, rotation)
        val standPos = generatePos(absoluteLocation.rotation)
        stand.rightArmPose = standPos.rotation
        stand.location = standPos.getNewLocation(position.add(rotation.apply(center.multiply(-1.0))), parent.world)
        stand.update()
    }

    override fun remove() {
        stand.remove()
    }

    override var skin: Skin? = null
        set(value) {
            field = value
            if (value != null) {
                CoroutineScope(Dispatchers.IO).launch {
                    val texture = skinService.getTexture(value, uvConverterData)
                    this@RpSkull.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    private var texture: String? = null
        set(texture) {
            field = texture
            stand.rightHandItem = createItemStack(texture)
        }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = MinecraftConsts.standRightArmAxisPosition.negate()
        return StandPos(position, eulerAngle, 0.0)
    }

    private fun createItemStack(texture: String?): ItemStackWrapper {
        val item = itemStackFactory.createHead()
        item.setHeadTexture(texture)
        item.setCustomModelData(customModelData)
        return item
    }
}