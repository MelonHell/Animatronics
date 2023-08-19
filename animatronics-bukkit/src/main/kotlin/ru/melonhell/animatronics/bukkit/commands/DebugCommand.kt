package ru.melonhell.animatronics.bukkit.commands

import dev.rollczi.litecommands.argument.Arg
import dev.rollczi.litecommands.command.execute.Execute
import dev.rollczi.litecommands.command.permission.Permission
import dev.rollczi.litecommands.command.route.Route
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.debug.DebugSheeet
import ru.melonhell.animatronics.core.commands.base.LiteCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import java.util.*

@Singleton
@Route(name = "animatronics debug")
class DebugCommand @Inject constructor(
    private val plugin: JavaPlugin,
    private val debugSheeet: DebugSheeet
) : LiteCommand {
    @Permission("op")
    @Execute(route = "start")
    fun debugStart(
        commandSenderWrapper: CommandSenderWrapper,
    ) {
        val player = commandSenderWrapper.handle as Player
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStart(player)
        })
    }

    @Permission("op")
    @Execute(route = "stop")
    fun debugStop(
        sender: CommandSenderWrapper,
    ) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStop()
        })
    }

    @Permission("op")
    @Execute(route = "play")
    fun debugPlay(
        sender: CommandSenderWrapper,
        @Arg animation: AnimationConf,
    ) {
        debugSheeet.playAnim(animation)
    }
}