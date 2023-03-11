package ru.melonhell.animatronics2.core.utils.tools

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

interface LocationUtils {
    fun getGroundLocation(world: WorldWrapper, location: Vector3D): Vector3D
    fun getGroundLocation(world: WorldWrapper, location: Transform): Transform {
        return Transform(getGroundLocation(world, location.position), location.rotation)
    }
}