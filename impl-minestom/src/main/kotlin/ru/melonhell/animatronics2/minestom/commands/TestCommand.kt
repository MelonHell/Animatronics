package ru.melonhell.animatronics2.minestom.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import net.minestom.server.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.app.CloudCommand
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.utils.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics2.core.scene.SceneFactory
import ru.melonhell.animatronics2.core.scene.member.BotSceneMember
import ru.melonhell.animatronics2.core.scene.member.SceneMember
import ru.melonhell.animatronics2.minestom.utils.wrappers.MinestomWorldWrapper.Companion.wrap
import ru.melonhell.animatronics2.minestom.utils.stat.MinestomConvertUtils.transformWithNoPitch
import java.util.*

@Component
class TestCommand(
    private val sceneFactory: SceneFactory,
    private val animationDataService: AnimationDataService
) : CloudCommand {
    @CommandMethod("animatronics2 stom play <animation>")
    fun cloudtest(
        sender: CommandSenderWrapper,
        @Argument("animation") animation: AnimationConf,
    ) {
        try {
            val player = sender.handle as Player
            val members = mutableListOf<SceneMember>(BotSceneMember(player.username))
            sceneFactory.createScenePlayer(animation, player.instance!!.wrap(), player.position.transformWithNoPitch(), members).play()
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