package ru.melonhell.animatronics2.bukkit.utils.stat

import org.bukkit.Location
import org.bukkit.util.Vector

object RayTraceUtils {
    fun getPosition(origin: Location, direction: Vector, blocksAway: Double): Location {
        return origin.clone().add(direction.clone().multiply(blocksAway))
    }

    fun worldRayTraceBlocks(origin: Location, direction: Vector, max: Double, skip: Double): Double? {
        val newOrigin = getPosition(origin, direction, skip)
        val rtr = newOrigin.world!!.rayTraceBlocks(newOrigin, direction, max - skip) ?: return null
        return newOrigin.distance(rtr.hitPosition.toLocation(newOrigin.world!!))
    }
}