package ru.melonhell.animatronics.core.craft.tools

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld

interface LocationUtils {
    fun getGroundLocation(world: SWorld, location: Vector3D): Vector3D
    fun getGroundLocation(world: SWorld, location: Transform): Transform {
        return Transform(getGroundLocation(world, location.position), location.rotation)
    }

    fun getPlayerLocation(player: SPlayer): EntityLocation
}