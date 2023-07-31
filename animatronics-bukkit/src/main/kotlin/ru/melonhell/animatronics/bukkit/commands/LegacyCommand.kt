package ru.melonhell.animatronics.bukkit.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.Flag
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitPlayer.Companion.wrap
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitWorld.Companion.wrap
import ru.melonhell.animatronics.bukkit.legacy.CooldownUtils
import ru.melonhell.animatronics.bukkit.legacy.requests.AnimationRequestSender
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.bukkit.utils.SkinUtils
import ru.melonhell.animatronics.core.app.CloudCommand
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.config.someShit.RequestMessagesService
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics.core.scene.member.SceneMember
import ru.melonhell.skinlib.skinImage.impl.DefaultUrlSkinImage
import java.util.*

@CloudCommand
class LegacyCommand(
    private val plugin: JavaPlugin,
    private val cameraService: CameraService,
    private val cooldownUtils: CooldownUtils,
    private val sceneFactory: SceneFactory,
    private val animationRequestSender: AnimationRequestSender,
    private val requestMessagesService: RequestMessagesService,
    private val animationDataService: AnimationDataService
    private val dataLib: DataLib,
    private val animationDataService: AnimationDataService,
    private val skinTools: SkinTools,
) {
    @CommandPermission("animatronics.play")
    @CommandMethod("animatronics play <player> <animation>")
    fun play(
        sender: CommandSenderWrapper,
        @Argument("player") player: Player,
        @Argument("animation") animation: AnimationConf,
        @Flag("bot") bot: Boolean?,
        @Flag("cooldown") cooldown: Int?
    ) {
        Bukkit.getScheduler().runTask(plugin, Runnable {
            if (cameraService.contains(player.wrap())) return@Runnable
            if (cooldown != null && cooldownUtils.cooldown(player, "animation", cooldown)) return@Runnable
            val members = mutableListOf<SceneMember>(PlayerSceneMemberImpl(player.wrap(), cameraService))
            if (bot == true) members.add(BotSceneMember("steve"))
            sceneFactory.createScenePlayer(animation, player.world.wrap(), player.location.wrap().transformWithNoPitch(), members).play()
        })
    }

    @CommandPermission("animatronics.sendrequest")
    @CommandMethod("animatronics sendrequest <playerFrom> <playerTo> <animName> <requestMessagesName>")
    fun sendRequest(
        sender: CommandSenderWrapper,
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
            dataLib.requestMessages[requestMessagesName]!!
        )
    }

    @CommandMethod("animatronics overrideskin")
    @CommandPermission("op")
    fun overrideSkin(
        sender: CommandSenderWrapper,
        url: String
    ) {
        val player = sender.handle as Player
        if (url == "null") SkinUtils.skinOverrides.remove(player.uniqueId)
        else SkinUtils.skinOverrides[player.uniqueId] = DefaultUrlSkinImage(url)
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