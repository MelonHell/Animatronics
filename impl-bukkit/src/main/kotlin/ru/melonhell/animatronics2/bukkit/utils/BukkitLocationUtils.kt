package ru.melonhell.animatronics2.bukkit.utils

import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.apacheVector
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.utils.LocationUtils

@Component
class BukkitLocationUtils : LocationUtils {
    override fun getGroundLocation(location: AbsolutePosRot): AbsolutePosRot {
        val radius: Double? = RayTraceUtils.worldRayTraceBlocks(location.bukkitLocation(), Vector(0, -1, 0), 32.0, 0.0)
        return if (radius != null) {
            val nl = RayTraceUtils.getPosition(location.bukkitLocation(), Vector(0, -1, 0), radius).apacheVector()
            AbsolutePosRot(location.world, nl, location.rotation)
        } else location
    }
}