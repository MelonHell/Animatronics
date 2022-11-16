package ru.melonhell.animatronics2.bukkit.legacy

import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.bukkit.app.AnimatronicsPlugin

object AnimatronicsAPI {
    @JvmStatic
    fun <T> getService(serviceClass: Class<T>): T {
        return JavaPlugin.getPlugin(AnimatronicsPlugin::class.java).getService(serviceClass)
    }
}