package ru.melonhell.animatronics2.core.models.types.miniSkull

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.minecraft.data.StandPos
import ru.melonhell.animatronics2.core.models.SkinModel
import ru.melonhell.animatronics2.core.models.stand.ModelStand
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.texture.skin.SkinService
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import ru.melonhell.animatronics2.core.utils.MathUtils
import ru.melonhell.animatronics2.core.utils.MinecraftConsts.standRightArmAxisPosition

@DelicateCoroutinesApi
class MiniSkull(
    modelStandFactory: ModelStandFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    override var absoluteLocation: AbsolutePosRot,
    override var center: Vector3D,
    override var offset: PosRot,
    var uvConverterData: UvConverterData? = null
) : SkinModel {
    private val stand: ModelStand
    private var standPos: StandPos

    init {
        // затычка
        val emptyHead = itemStackFactory.createHead().apply {
//        setHeadTexture(
//            // texture url http://textures.minecraft.net/texture/ad03b8ca791a272ec88356c56da24045811eb434368f2157aa5f593da572d93e
//            "ewogICJ0aW1lc3RhbXAiIDogMTY2ODA5MjUyMjk1NywKICAicHJvZmlsZUlkIiA6ICIwMGZiNTRiOWI4NDA0YTA0YTViMmJhMzBlYzBlYTAxMiIsCiAgInByb2ZpbGVOYW1lIiA6ICJrbGxveWQ3MCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9hZDAzYjhjYTc5MWEyNzJlYzg4MzU2YzU2ZGEyNDA0NTgxMWViNDM0MzY4ZjIxNTdhYTVmNTkzZGE1NzJkOTNlIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
//        )
        }

        standPos = generatePos(absoluteLocation.rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(absoluteLocation))
        stand.rightArmPose = standPos.rotation
        stand.rightHandItem = emptyHead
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

    override var skin: Skin? = null
        set(value) {
            field = value
            if (value != null) {
                CoroutineScope(Dispatchers.IO).launch {
                    val texture = skinService.getTexture(value, uvConverterData)
                    this@MiniSkull.texture = texture
                }
            } else {
                this.texture = null
            }
        }

    private var texture: String? = null
        set(texture) {
            field = texture
            stand.rightHandItem = itemStackFactory.createHead().apply { setHeadTexture(texture) }
        }

    override fun remove() {
        stand.remove()
    }

    private fun generatePos(rotation: QuaternionRotation): StandPos {
        // тут мы указываем положение руки, но уже не константа
        // конвертируем майнкрафтовый угол в угол для арморстенда
        val (rotS, rotZ, rotY) = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.YZY).angles
        var (posX, posY, posZ) = standRightArmAxisPosition.subtract(fuckingMagicNumber).toArray()

        // поворачиваем по Y
        run {
            val resultRotate: Vector2D = MathUtils.polarRotate2D(posX, posZ, -rotY)
            posX = resultRotate.x
            posZ = resultRotate.y
        }
        // поворачиваем по Z
        run {
            val resultRotate = MathUtils.polarRotate2D(posX, posY, rotZ)
            posX = resultRotate.x
            posY = resultRotate.y
        }

        // преобразовываем коорды
        // поизция стенда = позиция руки минус хуйня из констант и ещё добавляем смещение которое означает что-то типа длины руки
        var standPosition = Vector3D.of(posX, posY, posZ).subtract(standRightArmAxisPosition)

        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        standPosition = MathUtils.rotateY(standPosition, -rotS)

        val armRotation = Vector3D.of(Math.toRadians(315.0), -rotY + Math.toRadians(225.0), -rotZ)
        return StandPos(standPosition, armRotation, Math.toDegrees(-rotS))
    }

    companion object {
        // позиция головы относительно стенда
        // высчитано по скрину, в векторе кол-во пикселей (1024 - размер одного блока на скрине)
        private val fuckingMagicNumber = Vector3D.of(205.0, 1055.0, -435.0).multiply(1.0 / 1024)
    }
}