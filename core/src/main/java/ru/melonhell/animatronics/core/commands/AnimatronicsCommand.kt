package ru.melonhell.animatronics.core.commands

import dev.rollczi.litecommands.command.async.Async
import dev.rollczi.litecommands.command.execute.Execute
import dev.rollczi.litecommands.command.permission.Permission
import dev.rollczi.litecommands.command.route.Route
import jakarta.inject.Inject
import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.commands.base.LiteCommand
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.survival.api.commands.SCommandSender
import java.util.*


@Singleton
@Route(name = "animatronics")
class AnimatronicsCommand @Inject constructor(
    private val animationDataService: AnimationDataService,
    private val dataLib: DataLib,
) : LiteCommand {

    @Async
    @Permission("op")
    @Execute(route = "cloudtest")
    fun cloudtest(sender: SCommandSender) {
        sender.sendMessage("Этот ягнёнок лучший! Я его мама ебал!")
    }

    @Async
    @Permission("animatronics.reload")
    @Execute(route = "reload")
    fun reload(sender: SCommandSender) {
        animationDataService.reload()
        dataLib.reload()
        sender.sendMessage("[Animatronics] success")
    }
}