package ru.melonhell.animatronics2.bukkit.models.simple

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkit

class StandPos(
    val position: Vector3D,
    val rotation: Vector3D,
    val yaw: Double
) {
    fun getNewLocation(location: Location): Location {
        val result = location.clone()
        result.add(position.bukkit())
        result.yaw = yaw.toFloat()
        return result
    }
}