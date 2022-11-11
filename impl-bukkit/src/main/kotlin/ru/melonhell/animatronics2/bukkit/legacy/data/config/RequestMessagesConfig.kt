package ru.melonhell.animatronics2.bukkit.legacy.data.config

import de.exlll.configlib.annotation.ElementType
import de.exlll.configlib.configs.yaml.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.requests.RequestMessages
import java.io.File

@Component
class RequestMessagesConfig(javaPlugin: JavaPlugin) :
    YamlConfiguration(File(javaPlugin.dataFolder, "request_messages.yml").toPath()) {

    @ElementType(RequestMessages::class)
    val requestMessagesMap: Map<String?, RequestMessages?> = HashMap()

    init {
        load()
    }
}