package ru.melonhell.animatronics.bukkit.app

import com.google.inject.Guice
import com.google.inject.Injector
import org.bukkit.Bukkit
import org.bukkit.event.Listener
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.core.utils.guice.getInstance

class AnimatronicsBukkitPlugin : JavaPlugin() {
    private lateinit var injector: Injector
    override fun onEnable() {
        injector = Guice.createInjector(AnimatronicsBukkitModule(this))

        injector.getInstance<Set<Listener>>().forEach {
            Bukkit.getPluginManager().registerEvents(it, this)
        }
    }

    override fun onDisable() {
    }
}