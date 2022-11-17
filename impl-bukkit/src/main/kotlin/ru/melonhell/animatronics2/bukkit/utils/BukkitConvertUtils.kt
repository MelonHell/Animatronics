package ru.melonhell.animatronics2.bukkit.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.data.world.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.data.world.BukkitWorldWrapper.Companion.wrap
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation
import ru.melonhell.animatronics2.core.minecraft.data.Look

object BukkitConvertUtils {
    @JvmStatic
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)

    @JvmStatic
    fun Vector3D.bukkitEulerAngle(): EulerAngle = EulerAngle(x, y, z)

    @JvmStatic
    fun Location.look(): Look = Look(yaw, pitch)

    @JvmStatic
    fun AbsolutePosRot.bukkitLocation(): Location = Location(world.unwrap(), position.x, position.y, position.z)

    @JvmStatic
    fun Location.apacheVector(): Vector3D = Vector3D.of(x, y, z)

    @JvmStatic
    fun Location.absolutePosRot(): AbsolutePosRot =
        AbsolutePosRot(world!!.wrap(), apacheVector(), look().rotation)

    @JvmStatic
    fun Player.absolutePosRotWithNoPitch(): AbsolutePosRot {
        val location = location
        location.pitch = 0f
        return location.absolutePosRot()
    }

    @JvmStatic
    fun EntityLocation.bukkit(): Location = Location(world.unwrap(), position.x, position.y, position.z, look.yaw, look.pitch)
}