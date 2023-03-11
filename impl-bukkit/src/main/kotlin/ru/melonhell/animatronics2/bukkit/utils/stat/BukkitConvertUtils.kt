package ru.melonhell.animatronics2.bukkit.utils.stat

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.World
import org.bukkit.entity.Player
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.data.Look
import ru.melonhell.animatronics2.core.utils.data.Transform

object BukkitConvertUtils {
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)
    fun Vector3D.bukkitEulerAngle(): EulerAngle = EulerAngle(x, y, z)
    fun Vector3D.bukkitLocation(world: World): Location = Location(world, x, y, z)
    fun Location.look(): Look = Look(yaw, pitch)
    fun Location.lookWithNoPitch(): Look = Look(yaw, 0f)
    fun Transform.bukkitLocation(world: World): Location = Location(world, position.x, position.y, position.z)
    fun Location.apacheVector(): Vector3D = Vector3D.of(x, y, z)
    fun Location.transform(): Transform = Transform(apacheVector(), look().rotation)
    fun Location.transformWithNoPitch(): Transform = Transform(apacheVector(), lookWithNoPitch().rotation)
    fun Player.transformWithNoPitch() = location.transformWithNoPitch()
    fun EntityLocation.bukkit(world: World): Location = Location(world, position.x, position.y, position.z, look.yaw, look.pitch)
}