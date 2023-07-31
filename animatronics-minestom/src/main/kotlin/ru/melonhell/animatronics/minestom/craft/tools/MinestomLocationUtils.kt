package ru.melonhell.animatronics.minestom.craft.tools

import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

@Singleton
class MinestomLocationUtils : LocationUtils {
    override fun getGroundLocation(world: WorldWrapper, location: Vector3D): Vector3D {
        // TODO это затычка
        return location
    }
}