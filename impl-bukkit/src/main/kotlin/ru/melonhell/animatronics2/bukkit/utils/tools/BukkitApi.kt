package ru.melonhell.animatronics2.bukkit.utils.tools

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.tools.CoreApi

@Component
class BukkitApi(
    private val javaPlugin: JavaPlugin
) : CoreApi {
    override val dataFolder get() = javaPlugin.dataFolder
    override val logger get() = javaPlugin.logger
}