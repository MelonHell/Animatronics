package ru.melonhell.animatronics2.bukkit.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.util.Vector

object BukkitConvertUtils {
    @JvmStatic
    fun Vector3D.bukkit(): Vector = Vector(x, y, z)
    @JvmStatic
    fun Vector.apache(): Vector3D = Vector3D.of(x, y, z)
}