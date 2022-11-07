package ru.melonhell.animatronics2.legacy.data.config

import de.exlll.configlib.annotation.ElementType
import de.exlll.configlib.configs.yaml.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.data.config.requests.RequestMessages
import java.io.File

@Component
class RequestMessagesConfig(javaPlugin: JavaPlugin) :
    YamlConfiguration(File(javaPlugin.dataFolder, "request_messages.yml").toPath()) {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    //</editor-fold>
    @ElementType(RequestMessages::class)
    val requestMessagesMap: Map<String?, RequestMessages?> = HashMap()

    init {
        load()
    }
}