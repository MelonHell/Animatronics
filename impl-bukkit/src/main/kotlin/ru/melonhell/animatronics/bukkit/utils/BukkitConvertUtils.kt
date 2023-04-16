package ru.melonhell.animatronics.bukkit.utils



import org.bukkit.Location
import org.bukkit.World
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import org.joml.Quaternionf
import org.joml.Vector3f
import ru.melonhell.uma.common.internal.core.utilts.data.craft.EntityLocation
import ru.melonhell.uma.common.internal.core.utilts.data.craft.Look
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D

object BukkitConvertUtils {
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)
    fun Vector3D.jomlFloat(): Vector3f = Vector3f(x.toFloat(), y.toFloat(), z.toFloat())
    fun Location.umaVector(): Vector3D = Vector3D(x, y, z)
    fun Vector3D.eulerAngle(): EulerAngle = EulerAngle(x, y, z)
    fun Vector3D.bukkitLocation(world: World?): Location = Location(world, x, y, z)
    fun EntityLocation.bukkit(world: World?): Location = Location(world, position.x, position.y, position.z, look.yaw, look.pitch)
    fun Location.wrap() = EntityLocation(umaVector(), Look(yaw, pitch))
    fun QuaternionRotation.jomlFloat() = Quaternionf(qx, qy, qz, qw)
}