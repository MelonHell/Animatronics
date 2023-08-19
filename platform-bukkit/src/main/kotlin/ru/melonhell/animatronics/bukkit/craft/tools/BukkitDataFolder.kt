package ru.melonhell.animatronics.bukkit.craft.tools

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider

@Singleton
class BukkitDataFolder @Inject constructor(
    private val javaPlugin: JavaPlugin,
) : DataFolderProvider {
    override val dataFolder get() = javaPlugin.dataFolder
}