package ru.melonhell.animatronics2.legacy.utils

import org.bukkit.Location
import org.bukkit.util.Vector

object RayTrace {
    fun getPosition(origin: Location, direction: Vector, blocksAway: Double): Location {
        return origin.clone().add(direction.clone().multiply(blocksAway))
    }

    fun worldRayTraceBlocks(origin: Location, direction: Vector, max: Double, skip: Double): Double? {
        val newOrigin = getPosition(origin, direction, skip)
        try {
            val rtr = newOrigin.world!!.rayTraceBlocks(newOrigin, direction, max - skip) ?: return null
            return newOrigin.distance(rtr.hitPosition.toLocation(newOrigin.world!!))
        } catch (e: NoSuchMethodError) {
            var i = 0
            while (i < max * 10) {
                val pos = getPosition(newOrigin, direction, i / 10.0)
                if (!pos.block.isEmpty && !pos.block.isLiquid) {
                    return i - 1 / 10.0
                }
                i++
            }
        }
        return null
    }
}