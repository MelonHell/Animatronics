package ru.melonhell.animatronics2.core.models.types.skull.headSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.minecraft.data.StandPos
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.models.types.skull.AbstractSkull
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import ru.melonhell.animatronics2.core.utils.MinecraftConsts

// Большая ~ 0.6 блока
// Маленькая ~ 0.415 блока
class HeadSkull(
    modelStandFactory: ModelStandFactory,
    skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    uvConverterData: UvConverterData? = null,
    small: Boolean = false
) : AbstractSkull(skinService, uvConverterData) {
    override val stand: ModelStand

    private val standHeadAxisPosition = MinecraftConsts.getStandHeadAxisPosition(small)

    init {
        val standPos = generatePos(absoluteLocation.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(absoluteLocation))
        stand.small = small
        stand.headPose = standPos.rotation
        stand.headItem = itemStackFactory.createHead()
        stand.update()
    }

    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        absoluteLocation = AbsolutePosRot(parent.world, position, rotation)
        val standPos = generatePos(absoluteLocation.rotation)
        stand.headPose = standPos.rotation
        stand.location = standPos.getNewLocation(position.add(rotation.apply(center.multiply(-1.0))), parent.world)
        stand.update()
    }

    override var texture: String? = null
        set(texture) {
            field = texture
            stand.headItem = itemStackFactory.createHead().apply { setHeadTexture(texture) }
        }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZYX)
        val eulerAngle = Vector3D.of(axisAngleSequence.angle3, -axisAngleSequence.angle2, -axisAngleSequence.angle1)
        val position = rotation.apply(Vector3D.of(0.0, -0.25, 0.0)).subtract(standHeadAxisPosition)
        return StandPos(position, eulerAngle, 0.0)
    }
}