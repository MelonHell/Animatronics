package ru.melonhell.animatronics.core.commands

import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.uma.common.internal.cloud.CloudCommand
import ru.melonhell.uma.common.internal.core.wrappers.UmaCommandSender
import java.util.*


@CloudCommand
class AnimatronicsCommand(
    private val animationDataService: AnimationDataService,
    private val dataLib: DataLib
) {

    @CommandMethod("animatronics cloudtest")
    fun cloudtest(sender: UmaCommandSender) {
      sender.sendMessage("Этот ягнёнок лучший! Я его мама ебал!")
    }

    @CommandMethod("animatronics reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: UmaCommandSender) {
        animationDataService.reload()
        dataLib.reload()
        sender.sendMessage("[Animatronics] success")
    }

    @Suggestions("animation")
    fun animationSuggestions(sender: CommandContext<UmaCommandSender>, input: String): List<String> {
        return animationDataService.animationNames
    }

    @Parser(suggestions = "animation")
    fun animationParser(sender: CommandContext<UmaCommandSender>, input: Queue<String>): AnimationConf {
        return animationDataService.getAnimationData(input.poll())
    }
}