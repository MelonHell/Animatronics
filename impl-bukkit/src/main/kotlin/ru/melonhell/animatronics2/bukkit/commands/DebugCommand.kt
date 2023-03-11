package ru.melonhell.animatronics2.bukkit.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.debug.DebugSheeet
import ru.melonhell.animatronics2.core.app.CloudCommand
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.utils.wrappers.CommandSenderWrapper
import java.util.*

@Component
class DebugCommand(
    private val plugin: JavaPlugin,
    private val debugSheeet: DebugSheeet,
    private val animationDataService: AnimationDataService
) : CloudCommand {
    @CommandMethod("animatronics2 debug start")
    @CommandPermission("op")
    fun debugStart(
        commandSenderWrapper: CommandSenderWrapper
    ) {
        val player = commandSenderWrapper.handle as Player
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStart(player)
        })
    }

    @CommandMethod("animatronics2 debug stop")
    @CommandPermission("op")
    fun debugStop(
        sender: CommandSenderWrapper
    ) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStop()
        })
    }

    @CommandPermission("op")
    @CommandMethod("animatronics2 debug play <animation>")
    fun debugPlay(
        sender: CommandSenderWrapper,
        @Argument("animation") animation: AnimationConf,
    ) {
        debugSheeet.playAnim(animation)
    }

    @Suggestions("animation")
    fun animationSuggestions(sender: CommandContext<CommandSenderWrapper>, input: String): List<String> {
        return animationDataService.animationNames
    }

    @Parser(suggestions = "animation")
    fun animationParser(sender: CommandContext<CommandSenderWrapper>, input: Queue<String>): AnimationConf {
        return animationDataService.getAnimationData(input.poll())
    }
}