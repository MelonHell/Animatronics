package ru.melonhell.animatronics2.core.models.types.skull.miniSkull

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
import kotlin.math.*

// Большая = 0.25 блока
// Маленькая = 0.125 блока
class MiniSkull(
    modelStandFactory: ModelStandFactory,
    skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    uvConverterData: UvConverterData? = null,
    private val small: Boolean = false
) : AbstractSkull(skinService, uvConverterData) {
    override val stand: ModelStand

    private val standRightArmAxisPosition = MinecraftConsts.getStandRightArmAxisPosition(small)
    private val miniSkullMagicNumber = MinecraftConsts.getMiniSkullMagicNumber(small)

    private var standPos: StandPos = generatePos(absoluteLocation.rotation)
    init {
        stand = modelStandFactory.create(standPos.getNewLocation(absoluteLocation))
        stand.small = this@MiniSkull.small
        stand.rightArmPose = standPos.rotation
        stand.rightHandItem = itemStackFactory.createHead()
        stand.update()
    }


    override fun teleport(pose: PosRot, parent: AbsolutePosRot) {
        val position = parent.position.add(parent.rotation.apply(pose.position.add(offset.position)))
        val rotation = parent.rotation.multiply(offset.rotation).multiply(pose.rotation)
        if (rotation != absoluteLocation.rotation) standPos = generatePos(rotation)
        absoluteLocation = AbsolutePosRot(parent.world, position, rotation)
        stand.rightArmPose = standPos.rotation
        stand.location = standPos.getNewLocation(position.add(rotation.apply(center.multiply(-1.0))), parent.world)
        stand.update()
    }

    override var texture: String? = null
        set(texture) {
            field = texture
            stand.rightHandItem = itemStackFactory.createHead().apply { setHeadTexture(texture) }
        }


    // тут происходит лютая магия
    private fun generatePos(rotation: QuaternionRotation): StandPos {
        // тут мы указываем положение руки, но уже не константа
        // конвертируем майнкрафтовый угол в угол для арморстенда
        val (rotS, rotZ, rotY) = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.YZY).angles
        var standPosition = standRightArmAxisPosition.subtract(miniSkullMagicNumber)
        // поворачиваем по Y
        standPosition = rotateY(standPosition, -rotY)
        // поворачиваем по Z
        standPosition = rotateZ(standPosition, rotZ)
        // вычитаем оффсет оси руки
        standPosition = standPosition.subtract(standRightArmAxisPosition)
        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        standPosition = rotateY(standPosition, -rotS)
        val armRotation = Vector3D.of(Math.toRadians(315.0), -rotY + Math.toRadians(225.0), -rotZ)
        return StandPos(standPosition, armRotation, Math.toDegrees(-rotS))
    }


    // найти координаты после вращения на rotate градусов
    private fun rotate2D(x: Double, y: Double, angle: Double): Pair<Double, Double> {
        var newX = x
        var newY = y
        if (angle % (Math.PI * 2) != 0.0) {
            val newAngle = atan2(newX, newY) - angle
            val radius = sqrt(newX.pow(2.0) + newY.pow(2.0))
            newX = sin(newAngle) * radius
            newY = cos(newAngle) * radius
        }
        return Pair(newX, newY)
    }

    private fun rotateZ(vector: Vector3D, angle: Double): Vector3D {
        val (newX, newY) = rotate2D(vector.x, vector.y, angle)
        return Vector3D.of(newX, newY, vector.z)
    }

    private fun rotateY(vector: Vector3D, angle: Double): Vector3D {
        val (newX, newZ) = rotate2D(vector.x, vector.z, angle)
        return Vector3D.of(newX, vector.y, newZ)
    }
}