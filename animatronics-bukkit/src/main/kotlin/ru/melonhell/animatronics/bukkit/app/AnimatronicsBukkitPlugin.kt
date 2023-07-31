package ru.melonhell.animatronics.bukkit.app

import com.google.inject.Guice
import com.google.inject.Key
import com.google.inject.util.Types
import org.bukkit.Bukkit
import org.bukkit.event.Listener
import org.bukkit.plugin.java.JavaPlugin

class AnimatronicsBukkitPlugin : JavaPlugin() {
    override fun onEnable() {
        val injector = Guice.createInjector(AnimatronicsBukkitModule(this))

        (injector.getInstance(Key.get(Types.setOf(Listener::class.java))) as Set<Listener>).forEach {
            Bukkit.getPluginManager().registerEvents(it, this)
        }

        injector.getInstance(BukkitCloudCommandRegisterer::class.java)
    }

    override fun onDisable() {

    }
}