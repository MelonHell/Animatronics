package ru.melonhell.animatronics.bukkit.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.World
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import org.joml.Quaternionf
import org.joml.Vector3f
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.data.Look

object BukkitConvertUtils {
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)
    fun Vector3D.jomlFloat(): Vector3f = Vector3f(x.toFloat(), y.toFloat(), z.toFloat())
    fun Location.apacheVector(): Vector3D = Vector3D.of(x, y, z)
    fun Vector3D.eulerAngle(): EulerAngle = EulerAngle(x, y, z)
    fun Vector3D.bukkitLocation(world: World?): Location = Location(world, x, y, z)
    fun EntityLocation.bukkit(world: World?): Location = Location(world, position.x, position.y, position.z, look.yaw, look.pitch)
    fun Location.wrap() = EntityLocation(apacheVector(), Look(yaw, pitch))
    fun QuaternionRotation.jomlFloat() = Quaternionf(quaternion.x, quaternion.y, quaternion.z, quaternion.w)
}