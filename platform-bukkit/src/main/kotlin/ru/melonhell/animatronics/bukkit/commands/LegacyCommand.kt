package ru.melonhell.animatronics.bukkit.commands


import dev.rollczi.litecommands.argument.Arg
import dev.rollczi.litecommands.argument.flag.Flag
import dev.rollczi.litecommands.command.async.Async
import dev.rollczi.litecommands.command.execute.Execute
import dev.rollczi.litecommands.command.permission.Permission
import dev.rollczi.litecommands.command.route.Route
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import panda.std.Option
import ru.melonhell.animatronics.bukkit.legacy.CooldownUtils
import ru.melonhell.animatronics.bukkit.legacy.requests.AnimationRequestSender
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.bukkit.utils.SkinUtils
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.bukkit.utils.wrap
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.commands.base.LiteCommand
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics.core.scene.member.SceneMember
import ru.melonhell.skinlib.skinImage.impl.DefaultUrlSkinImage
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.commands.SCommandSender
import java.util.*

@Singleton
@Route(name = "animatronics")
class LegacyCommand @Inject constructor(
    private val plugin: JavaPlugin,
    private val cameraService: CameraService,
    private val cooldownUtils: CooldownUtils,
    private val sceneFactory: SceneFactory,
    private val animationRequestSender: AnimationRequestSender,
    private val dataLib: DataLib
) : LiteCommand {
    @Async
    @Permission("animatronics.play")
    @Execute(route = "play")
    fun play(
        sender: SCommandSender,
        @Arg player: Player,
        @Arg animation: AnimationConf,
        @Flag("-bot") bot: Boolean,
//        @Flag("cooldown") cooldown: Option<Int>,
    ) {
//        val bot = false
        val cooldown = Option.none<Int>()
        Bukkit.getScheduler().runTask(plugin, Runnable {
            if (cameraService.contains(player.wrap())) return@Runnable
            if (cooldown.isPresent && cooldownUtils.cooldown(player, "animation", cooldown.get())) return@Runnable
            val members = mutableListOf<SceneMember>(PlayerSceneMemberImpl(player.wrap(), cameraService))
            if (bot == true) members.add(BotSceneMember("steve"))
            sceneFactory.createScenePlayer(
                animation,
                player.world.wrap(),
                player.location.wrap().transformWithNoPitch(),
                members
            ).play()
        })
    }

    @Async
    @Permission("animatronics.sendrequest")
    @Execute(route = "sendrequest")
    fun sendRequest(
        sender: SCommandSender,
        @Arg playerFrom: Player,
        @Arg playerTo: Player,
        @Arg animName: String,
        @Arg requestMessagesName: String?,
    ) {
        if (cooldownUtils.cooldown(playerFrom, "animation", 30)) return
        animationRequestSender.send(
            playerFrom,
            playerTo,
            animName,
            dataLib.requestMessages[requestMessagesName]!!
        )
    }

    @Async
    @Permission("op")
    @Execute(route = "overrideskin")
    fun overrideSkin(
        sender: SPlayer,
        @Arg url: String,
    ) {
        val player = sender.unwrap()
        if (url == "null") SkinUtils.skinOverrides.remove(player.uniqueId)
        else SkinUtils.skinOverrides[player.uniqueId] = DefaultUrlSkinImage(url)
    }

//    @Suggestions("animation")
//    fun animationSuggestions(sender: CommandContext<CommandSenderWrapper>, input: String): List<String> {
//        return animationDataService.animationNames
//    }
//
//    @Parser(suggestions = "animation")
//    fun animationParser(sender: CommandContext<CommandSenderWrapper>, input: Queue<String>): AnimationConf {
//        return animationDataService.getAnimationData(input.poll())
//    }
}