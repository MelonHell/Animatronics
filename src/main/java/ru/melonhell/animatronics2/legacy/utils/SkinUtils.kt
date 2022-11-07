package ru.melonhell.animatronics2.legacy.utils

import com.google.common.collect.ForwardingMultimap
import org.bukkit.entity.Player

object SkinUtils {
    @Suppress("UNCHECKED_CAST")
    fun getSkin(player: Player?): String? {
        try {
            val profile = player!!.javaClass.getMethod("getProfile").invoke(player)
            val properties =
                profile.javaClass.getMethod("getProperties").invoke(profile) as ForwardingMultimap<String, *>
            val textures = properties["textures"]
            for (o in textures) {
                return o.javaClass.getMethod("getValue").invoke(o).toString()
            }
        } catch (ignored: Exception) {
        }
        return null
    }
}