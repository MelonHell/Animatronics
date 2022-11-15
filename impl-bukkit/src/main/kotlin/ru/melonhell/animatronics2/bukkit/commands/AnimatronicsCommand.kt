package ru.melonhell.animatronics2.bukkit.commands

import co.aikar.commands.BaseCommand
import co.aikar.commands.PaperCommandManager
import co.aikar.commands.annotation.*
import co.aikar.commands.bukkit.contexts.OnlinePlayer
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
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
import javax.annotation.PostConstruct

@Component
@CommandAlias("animatronics2")
class AnimatronicsCommand(
    private val paperCommandManager: PaperCommandManager,
    private val cameraManager: CameraManager,
    private val cooldownUtils: CooldownUtils,
    private val animationFactory: AnimationFactory,
    private val requestMessagesConfig: RequestMessagesService,
    private val animationRequestSender: AnimationRequestSender,
    private val animationDataService: AnimationDataService,
    private val packetEntityFactory: PacketEntityFactory
) : BaseCommand() {
    @PostConstruct
    private fun init() {
        paperCommandManager.registerCommand(this)
    }

    @Default
    @Subcommand("help")
    fun help(sender: CommandSender) {
        sender.sendMessage("Бля чел ты тупой?")
    }

    @Subcommand("test")
    @CommandPermission("op")
    fun test(player: Player) {
        MiniSkull(
            SingleModelStandFactory(packetEntityFactory),
            player.location.absolutePosRot(),
            Vector3D.ZERO,
            PosRot()
        )
    }

    @Subcommand("playanim")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> <pose> [bot]")
    @CommandCompletion("@players @animation @boolean")
    fun playAnim(
        sender: CommandSender?,
        onlinePlayer: OnlinePlayer,
        @Conditions("animation") anim: String,
        @Default("false") bot: Boolean,
        @Default("30") cooldownSeconds: Int
    ) {
        val player = onlinePlayer.getPlayer()
        if (cameraManager.isLocked(player)) return
        if (cooldownSeconds != 0 && cooldownUtils.cooldown(player, "animation", cooldownSeconds)) return
        val animationBuilder = animationFactory.newAnimationBuilder(anim)
        animationBuilder.location = player.absolutePosRotWithNoPitch()
        animationBuilder.addMember(PlayerAnimationMember(player, "steve", cameraManager))
        if (bot) animationBuilder.addMember(BotAnimationMember("steve"))
        animationBuilder.build().play()
    }

    @Subcommand("sendrequest")
    @CommandPermission("animatronics.sendrequest")
    @Syntax("<name> <url>")
    @CommandCompletion("@players @players @animation @request_message")
    fun sendRequest(
        sender: CommandSender?,
        playerFrom: OnlinePlayer,
        playerTo: OnlinePlayer,
        animName: String,
        requestMessagesName: String?
    ) {
        if (cooldownUtils.cooldown(playerFrom.getPlayer(), "animation", 30)) return
        animationRequestSender.send(
            playerFrom.getPlayer(),
            playerTo.getPlayer(),
            animName,
            requestMessagesConfig.requestMessageConfMap[requestMessagesName]!!
        )
    }

    @Subcommand("overrideskin")
    @CommandPermission("op")
    fun overrideSkin(player: Player, url: String) {
        if (url == "null") SkinUtils.skinOverrides.remove(player.uniqueId)
        else SkinUtils.skinOverrides[player.uniqueId] = UrlSkin(url)
    }

    @Subcommand("reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: CommandSender) {
        animationDataService.reload()
        sender.sendMessage("[Animatronics] success")
    }
}