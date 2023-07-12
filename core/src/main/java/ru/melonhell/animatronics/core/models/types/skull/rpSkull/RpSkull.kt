package ru.melonhell.animatronics.core.models.types.skull.rpSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.models.stand.ModelStand
import ru.melonhell.animatronics.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics.core.models.types.skull.AbstractSkull
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.animatronics.core.utils.data.StandPos
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.stat.MinecraftConsts
import ru.melonhell.animatronics.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics.core.utils.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.skinlib.SkinService

class RpSkull(
    modelStandFactory: ModelStandFactory,
    skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override val world: WorldWrapper,
    override var position: Transform,
    override var center: Vector3D,
    override var offset: Transform,
    uvConverterData: UvConverterData? = null,
    private val customModelData: Int
) : AbstractSkull(skinService, uvConverterData) {
    override val stand: ModelStand

    private val standRightArmAxisPosition = MinecraftConsts.getStandRightArmAxisPosition(false)

    init {
        val standPos = generatePos(position.rotation)
        stand = modelStandFactory.create(world, standPos.getNewLocation(position.position))
        stand.rightArmPose = standPos.rotation
        stand.rightHandItem = createItemStack(DEFAULT_TEXTURE)
        stand.update()
    }

    override fun teleport(pose: Transform, parent: Transform) {
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        this.position = Transform(position, rotation)
        val standPos = generatePos(this.position.rotation)
        stand.rightArmPose = standPos.rotation
        stand.location = standPos.getNewLocation(position.add(rotation.apply(center.multiply(-1.0))))
        stand.update()
    }

    override var texture: String? = null
        set(texture) {
            field = texture
            stand.rightHandItem = createItemStack(texture)
        }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = standRightArmAxisPosition.negate()
        return StandPos(position, eulerAngle, 0.0)
    }

    private fun createItemStack(texture: String?): ItemStackWrapper {
        val item = itemStackFactory.createHead()
        item.setHeadTexture(texture)
        item.setCustomModelData(customModelData)
        return item
    }
}