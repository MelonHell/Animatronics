package ru.melonhell.animatronics.core.craft.tools

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.utils.data.Transform

interface LocationUtils {
    fun getGroundLocation(world: WorldWrapper, location: Vector3D): Vector3D
    fun getGroundLocation(world: WorldWrapper, location: Transform): Transform {
        return Transform(getGroundLocation(world, location.position), location.rotation)
    }
}