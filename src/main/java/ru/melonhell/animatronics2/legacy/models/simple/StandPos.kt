package ru.melonhell.animatronics2.legacy.models.simple

import org.bukkit.Location
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector

class StandPos    //</editor-fold>
    (//<editor-fold defaultstate="collapsed" desc="delombok">
    val position: Vector, val rotation: EulerAngle, val yaw: Double
) {
    fun getNewLocation(location: Location): Location {
        val result = location.clone()
        result.add(position)
        result.yaw = yaw.toFloat()
        return result
    }
}