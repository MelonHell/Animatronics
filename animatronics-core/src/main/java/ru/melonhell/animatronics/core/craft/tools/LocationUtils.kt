package ru.melonhell.animatronics.core.craft.tools

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface LocationUtils {
    fun getGroundLocation(world: UmaWorld, location: Vector3D): Vector3D
    fun getGroundLocation(world: UmaWorld, location: Transform): Transform {
        return Transform(getGroundLocation(world, location.position), location.rotation)
    }
}