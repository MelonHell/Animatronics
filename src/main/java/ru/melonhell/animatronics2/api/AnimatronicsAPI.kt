package ru.melonhell.animatronics2.api

import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.app.AnimatronicsPlugin
import ru.melonhell.animatronics2.models.player.PlayerModel
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory

object AnimatronicsAPI {
    @JvmStatic
    fun <T> getService(serviceClass: Class<T>): T {
        return JavaPlugin.getPlugin(AnimatronicsPlugin::class.java).getService(serviceClass)
    }

    @JvmStatic
    fun newPlayerModel(location: Location): PlayerModel {
        val modelStandFactory = getService(
            ModelStandFactory::class.java
        )
        return PlayerModel(modelStandFactory, location)
    }
}