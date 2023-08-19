package ru.melonhell.animatronics.bukkit.commands

import dev.rollczi.litecommands.argument.Arg
import dev.rollczi.litecommands.command.async.Async
import dev.rollczi.litecommands.command.execute.Execute
import dev.rollczi.litecommands.command.permission.Permission
import dev.rollczi.litecommands.command.route.Route
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.debug.DebugSheeet
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.core.commands.base.LiteCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.commands.SCommandSender
import java.util.*

@Singleton
@Route(name = "animatronics debug")
class DebugCommand @Inject constructor(
    private val plugin: JavaPlugin,
    private val debugSheeet: DebugSheeet,
) : LiteCommand {
    @Permission("op")
    @Execute(route = "start")
    fun debugStart(
        sender: SPlayer,
    ) {
        val player = sender.unwrap()
        debugSheeet.debugStart(player)
    }

    @Permission("op")
    @Execute(route = "stop")
    fun debugStop(
        sender: SCommandSender,
    ) {
        debugSheeet.debugStop()
    }

    @Async
    @Permission("op")
    @Execute(route = "play")
    fun debugPlay(
        sender: SCommandSender,
        @Arg animation: AnimationConf,
    ) {
        debugSheeet.playAnim(animation)
    }
}