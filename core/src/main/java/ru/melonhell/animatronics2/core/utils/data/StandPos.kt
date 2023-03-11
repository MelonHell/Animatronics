package ru.melonhell.animatronics2.core.utils.data

import org.apache.commons.geometry.euclidean.threed.Vector3D

class StandPos(
    val position: Vector3D,
    val rotation: Vector3D,
    val yaw: Double
) {
    fun getNewLocation(location: Vector3D): EntityLocation {
        return EntityLocation(location.add(position), Look(yaw.toFloat(), 0f))
    }
}