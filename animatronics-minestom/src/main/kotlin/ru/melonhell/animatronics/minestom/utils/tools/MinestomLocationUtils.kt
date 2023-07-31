package ru.melonhell.animatronics.minestom.utils.tools


import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class MinestomLocationUtils : LocationUtils {
    override fun getGroundLocation(world: UmaWorld, location: Vector3D): Vector3D {
        // TODO это затычка
        return location
    }
}