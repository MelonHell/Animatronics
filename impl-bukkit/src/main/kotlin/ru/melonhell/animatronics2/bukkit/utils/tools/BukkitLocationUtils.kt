package ru.melonhell.animatronics2.bukkit.utils.tools

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.apacheVector
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.bukkit.utils.stat.RayTraceUtils
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.utils.tools.LocationUtils

@Component
class BukkitLocationUtils : LocationUtils {
    override fun getGroundLocation(world: WorldWrapper, location: Vector3D): Vector3D {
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
        ).apacheVector()
    }
}