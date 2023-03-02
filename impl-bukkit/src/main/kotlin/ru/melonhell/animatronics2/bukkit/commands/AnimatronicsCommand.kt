package ru.melonhell.animatronics2.bukkit.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.Flag
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import org.bukkit.Bukkit
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.camera.CameraService
import ru.melonhell.animatronics2.bukkit.debug.DebugSheeet
import ru.melonhell.animatronics2.bukkit.legacy.CooldownUtils
import ru.melonhell.animatronics2.bukkit.legacy.requests.AnimationRequestSender
import ru.melonhell.animatronics2.bukkit.scene.member.BotSceneMember
import ru.melonhell.animatronics2.bukkit.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRotWithNoPitch
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.config.someShit.RequestMessagesService
import ru.melonhell.animatronics2.core.scene.SceneFactory
import ru.melonhell.animatronics2.core.scene.member.SceneMember
import ru.melonhell.skinlib.skinImage.impl.DefaultUrlSkinImage
import java.util.*


@Component
class AnimatronicsCommand(
    private val plugin: Plugin,
    private val cameraService: CameraService,
    private val cooldownUtils: CooldownUtils,
    private val sceneFactory: SceneFactory,
    private val requestMessagesConfig: RequestMessagesService,
    private val animationRequestSender: AnimationRequestSender,
    private val animationDataService: AnimationDataService,
    private val debugSheeet: DebugSheeet
) : CloudCommand {

    @CommandMethod("animatronics2 debug start")
    @CommandPermission("op")
    fun debugStart(player: Player) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStart(player)
        })
    }

    @CommandMethod("animatronics2 debug stop")
    @CommandPermission("op")
    fun debugStop(player: Player) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            debugSheeet.debugStop()
        })
    }

    @CommandPermission("op")
    @CommandMethod("animatronics2 debug play <animation>")
    fun debugPlay(
        player: Player,
        @Argument("animation") animation: AnimationConf,
    ) {
        debugSheeet.playAnim(animation)
    }

    @CommandPermission("animatronics.play")
    @CommandMethod("animatronics2 play <player> <animation>")
    fun play(
        sender: CommandSender,
        @Argument("player") player: Player,
        @Argument("animation") animation: AnimationConf,
        @Flag("bot") bot: Boolean?,
        @Flag("cooldown") cooldown: Int?
    ) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            if (cameraService.contains(player)) return@Runnable
            if (cooldown != null && cooldownUtils.cooldown(player, "animation", cooldown)) return@Runnable
            val members = mutableListOf<SceneMember>(PlayerSceneMemberImpl(player, cameraService))
            if (bot == true) members.add(BotSceneMember("steve"))
            sceneFactory.createScenePlayer(animation, player.absolutePosRotWithNoPitch(), members).play()
        })
    }

    @CommandPermission("animatronics.sendrequest")
    @CommandMethod("animatronics2 sendrequest <playerFrom> <playerTo> <animName> <requestMessagesName>")
    fun sendRequest(
        sender: CommandSender,
        @Argument("playerFrom") playerFrom: Player,
        @Argument("playerTo") playerTo: Player,
        @Argument("animName") animName: String,
        @Argument("requestMessagesName") requestMessagesName: String?
    ) {
        if (cooldownUtils.cooldown(playerFrom, "animation", 30)) return
        animationRequestSender.send(
            playerFrom,
            playerTo,
            animName,
            requestMessagesConfig.requestMessageConfMap[requestMessagesName]!!
        )
    }

    @CommandMethod("animatronics2 overrideskin")
    @CommandPermission("op")
    fun overrideSkin(player: Player, url: String) {
        if (url == "null") SkinUtils.skinOverrides.remove(player.uniqueId)
        else SkinUtils.skinOverrides[player.uniqueId] = DefaultUrlSkinImage(url)
    }

    @CommandMethod("animatronics2 reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: CommandSender) {
        animationDataService.reload()
        sender.sendMessage("[Animatronics] success")
    }

    @Suggestions("animation")
    fun animationSuggestions(sender: CommandContext<CommandSender>, input: String): List<String> {
        return animationDataService.animationNames
    }

    @Parser(suggestions = "animation")
    fun animationParser(sender: CommandContext<CommandSender>, input: Queue<String>): AnimationConf {
        return animationDataService.getAnimationData(input.poll())
    }
}