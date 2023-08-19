package ru.melonhell.animatronics.bukkit.craft.tools

import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.util.Vector
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.apacheVector
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.bukkit.utils.RayTraceUtils
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld

@Singleton
class BukkitLocationUtils : LocationUtils {
    override fun getGroundLocation(world: SWorld, location: Vector3D): Vector3D {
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

    override fun getPlayerLocation(player: SPlayer): EntityLocation {
        return player.unwrap().location.wrap()
    }
}