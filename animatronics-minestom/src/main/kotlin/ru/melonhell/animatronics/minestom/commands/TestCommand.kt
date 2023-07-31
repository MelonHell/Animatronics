package ru.melonhell.animatronics.minestom.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.minestom.server.entity.Player
import ru.melonhell.animatronics.core.commands.CloudCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.SceneMember
import ru.melonhell.animatronics.minestom.utils.MinestomConvertUtils.transformWithNoPitch
import ru.melonhell.animatronics.minestom.craft.wrappers.MinestomWorld.Companion.wrap
import java.util.*

@Singleton
class TestCommand @Inject constructor(
    private val sceneFactory: SceneFactory,
    private val animationDataService: AnimationDataService,
) : CloudCommand {
    @CommandMethod("animatronics stom play <animation>")
    fun cloudtest(
        sender: CommandSenderWrapper,
        @Argument("animation") animation: AnimationConf,
    ) {
        try {
            val player = sender.handle as Player
            val members = mutableListOf<SceneMember>(BotSceneMember(player.username))
            sceneFactory.createScenePlayer(
                animation,
                player.instance!!.wrap(),
                player.position.transformWithNoPitch(),
                members
            ).play()
        } catch (ex: Exception) {
            ex.printStackTrace()
        }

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