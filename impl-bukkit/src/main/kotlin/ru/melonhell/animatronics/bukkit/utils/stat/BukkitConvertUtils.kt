package ru.melonhell.animatronics.bukkit.utils.stat

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.World
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.data.Look

object BukkitConvertUtils {
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)
    fun Location.apacheVector(): Vector3D = Vector3D.of(x, y, z)
    fun Vector3D.eulerAngle(): EulerAngle = EulerAngle(x, y, z)
    fun Vector3D.bukkitLocation(world: World?): Location = Location(world, x, y, z)
    fun EntityLocation.bukkit(world: World?): Location = Location(world, position.x, position.y, position.z, look.yaw, look.pitch)
    fun Location.wrap() = EntityLocation(apacheVector(), Look(yaw, pitch))
}