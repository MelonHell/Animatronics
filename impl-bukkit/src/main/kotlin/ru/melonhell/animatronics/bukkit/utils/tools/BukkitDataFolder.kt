package ru.melonhell.animatronics.bukkit.utils.tools

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.utils.tools.DataFolderProvider

@Component
class BukkitDataFolder(
    private val javaPlugin: JavaPlugin
) : DataFolderProvider {
    override val dataFolder get() = javaPlugin.dataFolder
}