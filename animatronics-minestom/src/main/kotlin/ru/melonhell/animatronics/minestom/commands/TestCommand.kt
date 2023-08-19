package ru.melonhell.animatronics.minestom.commands

import dev.rollczi.litecommands.argument.Arg
import dev.rollczi.litecommands.command.async.Async
import dev.rollczi.litecommands.command.execute.Execute
import dev.rollczi.litecommands.command.permission.Permission
import dev.rollczi.litecommands.command.route.Route
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.minestom.server.entity.Player
import ru.melonhell.animatronics.core.commands.base.LiteCommand
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.SceneMember
import ru.melonhell.animatronics.minestom.utils.MinestomConvertUtils.transformWithNoPitch
import ru.melonhell.animatronics.minestom.utils.unwrap
import ru.melonhell.animatronics.minestom.utils.wrap
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.commands.SCommandSender
import java.util.*

@Singleton
@Route(name = "animatronics stom")
class TestCommand @Inject constructor(
    private val sceneFactory: SceneFactory,
) : LiteCommand {
    @Async
    @Permission("op")
    @Execute(route = "play")
    fun cloudtest(
        sender: SPlayer,
        @Arg animation: AnimationConf,
    ) {
        try {
            val player = sender.unwrap()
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
}