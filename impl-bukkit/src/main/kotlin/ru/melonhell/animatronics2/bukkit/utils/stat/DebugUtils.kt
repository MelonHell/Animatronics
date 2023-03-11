package ru.melonhell.animatronics2.bukkit.utils.stat

import org.bukkit.Bukkit

object DebugUtils {
    private val DEBUG_MODE = true

    fun broadcast(message: String) {
        if (DEBUG_MODE) Bukkit.broadcastMessage(message)
    }
}