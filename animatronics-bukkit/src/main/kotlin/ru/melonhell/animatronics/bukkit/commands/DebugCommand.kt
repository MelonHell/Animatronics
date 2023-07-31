package ru.melonhell.animatronics.bukkit.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.debug.DebugSheeet
import ru.melonhell.animatronics.core.commands.CloudCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import java.util.*

@Singleton
class DebugCommand @Inject constructor(
    private val plugin: JavaPlugin,
    private val debugSheeet: DebugSheeet,
    private val animationDataService: AnimationDataService,
) : CloudCommand {
    @CommandMethod("animatronics debug start")
    @CommandPermission("op")
    fun debugStart(
        commandSenderWrapper: CommandSenderWrapper,
    ) {
        val player = commandSenderWrapper.handle as Player
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStart(player)
        })
    }

    @CommandMethod("animatronics debug stop")
    @CommandPermission("op")
    fun debugStop(
        sender: CommandSenderWrapper,
    ) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStop()
        })
    }

    @CommandPermission("op")
    @CommandMethod("animatronics debug play <animation>")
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