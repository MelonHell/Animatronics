package ru.melonhell.animatronics.bukkit.utils.stat

import net.minecraft.server.v1_16_R3.BlockPosition
import net.minecraft.server.v1_16_R3.WorldServer
import org.bukkit.Location
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity
import org.bukkit.entity.Entity

object NmsUtils {
    fun Entity.teleportForce(location: Location): Boolean {
        this as CraftEntity
        val handle = this.handle

        if (handle.dead) return false
        if (location.world != getWorld()) {
            handle.teleportTo((location.world as CraftWorld).handle, BlockPosition(location.x, location.y, location.z))
        } else {
            handle.setLocation(location.x, location.y, location.z, location.yaw, location.pitch)
            handle.headRotation = location.yaw
            (handle.world as WorldServer).chunkCheck(handle)
        }
        return true
    }
}