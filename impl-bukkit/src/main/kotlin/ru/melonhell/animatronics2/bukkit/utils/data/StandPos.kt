package ru.melonhell.animatronics2.bukkit.utils.data

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.World
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.core.data.AbsolutePosRot

class StandPos(
    val position: Vector3D,
    val rotation: Vector3D,
    val yaw: Double
) {
    fun getNewLocation(location: AbsolutePosRot): Location {
        val result = location.bukkitLocation()
        result.add(position.bukkit())
        result.yaw = yaw.toFloat()
        return result
    }

    fun getNewLocation(location: Vector3D, world: World): Location {
        val result = location.bukkit().toLocation(world)
        result.add(position.bukkit())
        result.yaw = yaw.toFloat()
        return result
    }
}