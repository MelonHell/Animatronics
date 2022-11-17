package ru.melonhell.animatronics2.core.minecraft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D

class StandPos(
    val position: Vector3D,
    val rotation: Vector3D,
    val yaw: Double
) {
    fun getNewLocation(location: AbsolutePosRot): EntityLocation {
        return EntityLocation(location.world, location.position.add(position), Look(yaw.toFloat(), 0f))
    }

    fun getNewLocation(location: Vector3D, world: WorldWrapper): EntityLocation {
        return EntityLocation(world, location.add(position), Look(yaw.toFloat(), 0f))
    }
}