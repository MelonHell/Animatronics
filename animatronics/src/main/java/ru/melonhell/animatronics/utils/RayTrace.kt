package ru.melonhell.animatronics.utils

import org.bukkit.Location
import org.bukkit.util.Vector

object RayTrace {
    @JvmStatic
    fun getPosition(origin: Location, direction: Vector, blocksAway: Double): Location {
        if (blocksAway == 0.0) return origin
        return origin.clone().add(direction.clone().multiply(blocksAway))
    }

    @JvmStatic
    fun worldRayTraceBlocks(origin: Location, direction: Vector, max: Double, skip: Double): Double? {
        try {
            val world = origin.world ?: return null
            val newOrigin = getPosition(origin, direction, skip)
            val rtr = world.rayTraceBlocks(newOrigin, direction, max - skip) ?: return null
            return rtr.hitPosition.toLocation(world).distance(origin)
        } catch (e: NoSuchMethodError) {
            var i = 0
            while (i < max * 10) {
                val pos = getPosition(origin, direction, i / 10.0)
                if (!pos.block.isEmpty && !pos.block.isLiquid) {
                    return i - 1 / 10.0
                }
                i++
            }
        }
        return null
    }
}