package ru.melonhell.animatronics2.minestom.utils.tools

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.utils.tools.LocationUtils

@Component
class MinestomLocationUtils : LocationUtils {
    override fun getGroundLocation(world: WorldWrapper, location: Vector3D): Vector3D {
        // TODO это затычка
        return location
    }
}