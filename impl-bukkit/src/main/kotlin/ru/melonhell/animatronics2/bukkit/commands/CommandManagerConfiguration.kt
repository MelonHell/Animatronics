package ru.melonhell.animatronics2.bukkit.commands

import co.aikar.commands.ConditionFailedException
import co.aikar.commands.PaperCommandManager
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.data.folder.AnimationDataService
import ru.melonhell.animatronics2.core.config.data.requests.RequestMessagesService

@Configuration
open class CommandManagerConfiguration {
    @Bean
    open fun init(javaPlugin: JavaPlugin, animationDataService: AnimationDataService, requestMessagesService: RequestMessagesService): PaperCommandManager {
        val paperCommandManager = PaperCommandManager(javaPlugin)
        paperCommandManager.enableUnstableAPI("brigadier")
        paperCommandManager.commandCompletions.registerStaticCompletion("animation", animationDataService.animationNames)
        paperCommandManager.commandCompletions.registerStaticCompletion("boolean", listOf("true", "false"))
        paperCommandManager.commandCompletions.registerStaticCompletion("request_message", requestMessagesService.requestMessageConfMap.keys)
        paperCommandManager.commandCompletions.registerStaticCompletion("paramname", listOf("addbot", "addplayer", "setduration"))
        paperCommandManager.commandConditions.addCondition(String::class.java, "animation") { _, _, value ->
            if (value != null && value !in animationDataService.animationNames)
                throw ConditionFailedException("Бля чел, ты вписал хуйню, анимка $value не найдена")
        }
        return paperCommandManager
    }
}