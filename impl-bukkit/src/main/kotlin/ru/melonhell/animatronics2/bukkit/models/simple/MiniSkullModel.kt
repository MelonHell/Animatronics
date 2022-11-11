package ru.melonhell.animatronics2.bukkit.models.simple

import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.utils.MathUtils
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.setTexture

class MiniSkullModel(
    modelStandFactory: ModelStandFactory,
    var location: Location,
    var rotation: QuaternionRotation
) : ISkullModel {
    private val stand: ModelStand
    private var standPos: StandPos

    override var texture: String? = null
        set(texture) {
            field = texture
            val equipment = stand.equipment
            equipment[EquipmentSlot.HAND] = SkinUtils.getHead(texture, null, null, null)
            stand.equipment = equipment
        }

    init {
        standPos = generatePos(rotation)
        stand = modelStandFactory.create(standPos.getNewLocation(location))
        val metadata = stand.metadata
        metadata.isNoGravity = true
        metadata.isInvisible = true
        metadata.rightArmPose = standPos.rotation
        metadata.isMarker = true
        metadata.isNoBasePlate = true
        stand.metadata = metadata
        val equipment = stand.equipment
        equipment[EquipmentSlot.HAND] = emptyHead
        stand.equipment = equipment
    }

    fun generatePos(rotation: QuaternionRotation): StandPos {
        // тут мы указываем положение руки, но уже не константа
        val arm_pos = defaultArmPos.clone()
        // конвертируем майнкрафтовый угол в угол для арморстенда
        val axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.YZY)
        val arm_rot_y = axisAngleSequence.angle1
        val arm_rot_z = axisAngleSequence.angle2
        val arm_rot_s = axisAngleSequence.angle3
        var result_rotate: Vector2D
        // поворачиваем по Y
        result_rotate = MathUtils.polarRotate2D(arm_pos.x, arm_pos.z, arm_rot_y)
        arm_pos.x = result_rotate.x
        arm_pos.z = result_rotate.y
        // поворачиваем по Z
        result_rotate = MathUtils.polarRotate2D(arm_pos.x, arm_pos.y, arm_rot_z)
        arm_pos.x = result_rotate.x
        arm_pos.y = result_rotate.y
        // преобразовываем коорды
        // поизция стенда = позиция руки минус хуйня из констант и ещё добавляем смещение которое означает что-то типа длины руки
        val stand_pos = arm_pos.clone().subtract(defaultArmPos).add(idkShit)
        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        result_rotate = MathUtils.polarRotate2D(stand_pos.x, stand_pos.z, arm_rot_s)
        stand_pos.x = result_rotate.x
        stand_pos.z = result_rotate.y
        val armPose = EulerAngle(Math.toRadians(315.0), arm_rot_y + Math.toRadians(225.0), -arm_rot_z)
        return StandPos(stand_pos, armPose, Math.toDegrees(arm_rot_s))
    }

    override fun teleport(location: Location, rotation: QuaternionRotation) {
        if (rotation != this.rotation) {
            standPos = generatePos(rotation)
        }
        this.location = location
        this.rotation = rotation
        val metadata = stand.metadata
        metadata.rightArmPose = standPos.rotation
        stand.metadata = metadata
        stand.teleport(standPos.getNewLocation(location))
    }

    override fun remove() {
        stand.remove()
    }

    override val size: Double
        get() = 0.25

    companion object {
        // это вроде положение руки относительно стенда (константа)
        private val defaultArmPos = Vector(-0.5125, 0.345, 0.425)

        // то же самое, но с каким-то смещением, уже не ебу каким
        private val idkShit = Vector(-0.2, -1.03, 0.425)

        // затычка
        val emptyHead = ItemStack(Material.PLAYER_HEAD).apply {
            setTexture(
                // texture url http://textures.minecraft.net/texture/ad03b8ca791a272ec88356c56da24045811eb434368f2157aa5f593da572d93e
                "ewogICJ0aW1lc3RhbXAiIDogMTY2ODA5MjUyMjk1NywKICAicHJvZmlsZUlkIiA6ICIwMGZiNTRiOWI4NDA0YTA0YTViMmJhMzBlYzBlYTAxMiIsCiAgInByb2ZpbGVOYW1lIiA6ICJrbGxveWQ3MCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9hZDAzYjhjYTc5MWEyNzJlYzg4MzU2YzU2ZGEyNDA0NTgxMWViNDM0MzY4ZjIxNTdhYTVmNTkzZGE1NzJkOTNlIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
            )
        }
    }
}