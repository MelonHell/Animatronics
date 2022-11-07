package ru.melonhell.animatronics2.legacy.api

import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.legacy.app.AnimatronicsPlugin
import ru.melonhell.animatronics2.legacy.models.player.PlayerModel
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory

class AnimatronicsAPI private constructor() {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    init {
        throw UnsupportedOperationException("This is a utility class and cannot be instantiated")
    } //</editor-fold>

    companion object {
        fun <T> getService(serviceClass: Class<T>): T {
            return JavaPlugin.getPlugin(AnimatronicsPlugin::class.java).getService(serviceClass)
        }

        fun newPlayerModel(location: Location): PlayerModel {
            val modelStandFactory = getService(
                ModelStandFactory::class.java
            )
            return PlayerModel(modelStandFactory, location)
        }
    }
}