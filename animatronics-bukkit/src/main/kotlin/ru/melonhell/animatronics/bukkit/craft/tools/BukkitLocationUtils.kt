package ru.melonhell.animatronics.bukkit.craft.tools


import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.umaVector
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.RayTraceUtils
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class BukkitLocationUtils : LocationUtils {
    override fun getGroundLocation(world: UmaWorld, location: Vector3D): Vector3D {
        val radius: Double = RayTraceUtils.worldRayTraceBlocks(
            location.bukkitLocation(world.unwrap()),
            Vector(0, -1, 0),
            32.0,
            0.0
        ) ?: return location
        return RayTraceUtils.getPosition(
            location.bukkitLocation(world.unwrap()),
            Vector(0, -1, 0),
            radius
        ).umaVector()
    }
}