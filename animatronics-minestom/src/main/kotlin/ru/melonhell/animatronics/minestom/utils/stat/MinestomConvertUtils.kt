package ru.melonhell.animatronics.minestom.utils.stat

import com.extollit.linalg.mutable.Vec3d
import net.minestom.server.coordinate.Pos
import net.minestom.server.coordinate.Vec
import net.minestom.server.entity.PlayerSkin

import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.uma.common.internal.core.utilts.data.craft.EntityLocation
import ru.melonhell.uma.common.internal.core.utilts.data.craft.Look
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D

object MinestomConvertUtils {
    fun Vector3D.minestomVec3d(): Vec3d = Vec3d(x, y, z)
    fun Vector3D.minestomVecDegrees(): Vec = Vec(Math.toDegrees(x), Math.toDegrees(y), Math.toDegrees(z))
    fun Pos.look(): Look = Look(yaw, pitch)
    fun Pos.lookWithNoPitch(): Look = Look(yaw, 0f)
    fun Pos.apacheVector(): Vector3D = Vector3D(x, y, z)
    fun Pos.entityLocation() = EntityLocation(apacheVector(), look())
    fun EntityLocation.minestom() = Pos(position.x, position.y, position.z, look.yaw, look.pitch)
    fun Pos.transformWithNoPitch() = Transform(apacheVector(), lookWithNoPitch().rotation)
    fun PlayerSkin.skinLib() = SkinProperty(textures(), signature())
}