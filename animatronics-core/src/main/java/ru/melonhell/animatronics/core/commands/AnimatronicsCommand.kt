package ru.melonhell.animatronics.core.commands

import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.app.CloudCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import java.util.*


class AnimatronicsCommand(
    private val animationDataService: AnimationDataService,
    private val dataLib: DataLib
) : CloudCommand {

    @CommandMethod("animatronics cloudtest")
    fun cloudtest(sender: CommandSenderWrapper) {
      sender.sendMessage("Этот ягнёнок лучший! Я его мама ебал!")
    }

    @CommandMethod("animatronics reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: CommandSenderWrapper) {
        animationDataService.reload()
        dataLib.reload()
        sender.sendMessage("[Animatronics] success")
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