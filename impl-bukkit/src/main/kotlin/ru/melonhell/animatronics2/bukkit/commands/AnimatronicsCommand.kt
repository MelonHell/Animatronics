package ru.melonhell.animatronics2.bukkit.commands

import cloud.commandframework.annotations.Argument
import cloud.commandframework.annotations.CommandMethod
import cloud.commandframework.annotations.CommandPermission
import cloud.commandframework.annotations.Flag
import cloud.commandframework.annotations.parsers.Parser
import cloud.commandframework.annotations.suggestions.Suggestions
import cloud.commandframework.context.CommandContext
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Bukkit
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.animation.AnimationFactory
import ru.melonhell.animatronics2.bukkit.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.bukkit.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.bukkit.legacy.CooldownUtils
import ru.melonhell.animatronics2.bukkit.legacy.camera.CameraManager
import ru.melonhell.animatronics2.bukkit.models.stand.factory.SingleModelStandFactory
import ru.melonhell.animatronics2.bukkit.models.types.miniSkull.MiniSkull
import ru.melonhell.animatronics2.bukkit.requests.AnimationRequestSender
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRot
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRotWithNoPitch
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.data.folder.AnimationDataService
import ru.melonhell.animatronics2.core.config.data.requests.RequestMessagesService
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.texture.skin.skinImage.UrlSkin
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import java.util.*


@Component
class AnimatronicsCommand(
    private val javaPlugin: JavaPlugin,
    private val cameraManager: CameraManager,
    private val cooldownUtils: CooldownUtils,
    private val animationFactory: AnimationFactory,
    private val requestMessagesConfig: RequestMessagesService,
    private val animationRequestSender: AnimationRequestSender,
    private val animationDataService: AnimationDataService,
    private val packetEntityFactory: PacketEntityFactory
) : CloudCommand {

    @CommandMethod("animatronics2 test")
    @CommandPermission("op")
    fun test(player: Player) {
        MiniSkull(
            SingleModelStandFactory(packetEntityFactory),
            player.location.absolutePosRot(),
            Vector3D.ZERO,
            PosRot()
        )
    }

    @CommandPermission("animatronics.playanim")
    @CommandMethod("animatronics2 playanim <player> <animation>")
    fun playAnim(
        sender: CommandSender,
        @Argument("player") player: Player,
        @Argument("animation") animation: AnimationConf,
        @Flag("bot") bot: Boolean?,
        @Flag("cooldown") cooldown: Int?
    ) {
        Bukkit.getScheduler().runTask(javaPlugin, Runnable {
            if (cameraManager.isLocked(player)) return@Runnable
            if (cooldown != null && cooldownUtils.cooldown(player, "animation", cooldown)) return@Runnable
            val animationBuilder = animationFactory.newAnimationBuilder(animation)
            animationBuilder.location = player.absolutePosRotWithNoPitch()
            animationBuilder.addMember(PlayerAnimationMember(player, "steve", cameraManager))
            if (bot == true) animationBuilder.addMember(BotAnimationMember("steve"))
            animationBuilder.build().play()
        })
    }

    @CommandMethod("animatronics2 sendrequest")
    @CommandPermission("animatronics.sendrequest")
//    @Syntax("<name> <url>")
//    @CommandCompletion("@players @players @animation @request_message")
    fun sendRequest(
        sender: CommandSender?,
        playerFrom: String,
        playerTo: String,
        animName: String,
        requestMessagesName: String?
    ) {
        val bukkitPlayerFrom = Bukkit.getPlayer(playerFrom)!!
        val bukkitPlayerTo = Bukkit.getPlayer(playerTo)!!
        if (cooldownUtils.cooldown(bukkitPlayerFrom, "animation", 30)) return
        animationRequestSender.send(
            bukkitPlayerFrom,
            bukkitPlayerTo,
            animName,
            requestMessagesConfig.requestMessageConfMap[requestMessagesName]!!
        )
    }

    @CommandMethod("animatronics2 overrideskin")
    @CommandPermission("op")
    fun overrideSkin(player: Player, url: String) {
        if (url == "null") SkinUtils.skinOverrides.remove(player.uniqueId)
        else SkinUtils.skinOverrides[player.uniqueId] = UrlSkin(url)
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