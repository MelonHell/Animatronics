package ru.melonhell.animatronics2.bukkit.app

import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.bukkit.models.legacy.PlayerModel
import ru.melonhell.animatronics2.core.data.AbsolutePosRot

object AnimatronicsAPI {
    @JvmStatic
    fun <T> getService(serviceClass: Class<T>): T {
        return JavaPlugin.getPlugin(AnimatronicsPlugin::class.java).getService(serviceClass)
    }

    @JvmStatic
    fun newPlayerModel(location: AbsolutePosRot): PlayerModel {
        return PlayerModel(location)
    }
}