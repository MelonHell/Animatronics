package ru.melonhell.animatronics2.api

import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.app.AnimatronicsPlugin
import ru.melonhell.animatronics2.models.player.PlayerModel

object AnimatronicsAPI {
    @JvmStatic
    fun <T> getService(serviceClass: Class<T>): T {
        return JavaPlugin.getPlugin(AnimatronicsPlugin::class.java).getService(serviceClass)
    }

    @JvmStatic
    fun newPlayerModel(location: Location): PlayerModel {
        return PlayerModel(location)
    }
}