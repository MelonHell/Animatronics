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
import ru.melonhell.animatronics.core.utils.wrappers.CommandSenderWrapper
import java.util.*


@Component
class AnimatronicsCommand(
    private val animationDataService: AnimationDataService,
) : CloudCommand {

    @CommandMethod("animatronics cloudtest")
    fun cloudtest(sender: CommandSenderWrapper) {
      sender.sendMessage("Этот ягнёнок лучший! Я его мама ебал!")
    }

    @CommandMethod("animatronics reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: CommandSenderWrapper) {
        animationDataService.reload()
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