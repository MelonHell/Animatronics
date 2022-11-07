package ru.melonhell.animatronics2.legacy.commands

import co.aikar.commands.BaseCommand
import co.aikar.commands.PaperCommandManager
import co.aikar.commands.annotation.*
import co.aikar.commands.bukkit.contexts.OnlinePlayer
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.animation.AnimationFactory
import ru.melonhell.animatronics2.legacy.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.legacy.camera.CameraManager
import ru.melonhell.animatronics2.legacy.data.config.RequestMessagesConfig
import ru.melonhell.animatronics2.legacy.data.folder.AnimationDataGetter
import ru.melonhell.animatronics2.legacy.legacy.CooldownUtils
import ru.melonhell.animatronics2.legacy.requests.AnimationRequestSender
import ru.melonhell.animatronics2.legacy.skins.SkinGenerator
import javax.annotation.PostConstruct

@Component
@CommandAlias("animatronics2")
class AnimatronicsCommand(
    private val paperCommandManager: PaperCommandManager,
    private val cameraManager: CameraManager,
    private val cooldownUtils: CooldownUtils,
    private val skinGenerator: SkinGenerator,
    private val animationFactory: AnimationFactory,
    private val requestMessagesConfig: RequestMessagesConfig,
    private val animationRequestSender: AnimationRequestSender,
    private val animationDataGetter: AnimationDataGetter
) : BaseCommand() {
    @PostConstruct
    private fun init() {
        paperCommandManager.registerCommand(this)
    }

    @Default
    fun help(sender: CommandSender) {
        sender.sendMessage("Бля чел ты тупой?")
    }

    @Subcommand("test")
    @CommandPermission("op")
    fun test(player: Player?) {
//        new TestPart(packetEntityService.createGroup(player.getLocation(), AllPlayersGroup.INSTANCE), 3, 3, 3, player.getLocation(), new Vector());
    }

    @Subcommand("playanim")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> <pose> [bot]")
    @CommandCompletion("@players @animation @boolean")
    fun playAnim(
        sender: CommandSender?,
        onlinePlayer: OnlinePlayer,
        anim: String,
        @Default("false") bot: Boolean,
        @Default("30") cooldownSeconds: Int
    ) {
        val player = onlinePlayer.getPlayer()
        if (cameraManager.isLocked(player)) return
        if (cooldownSeconds != 0 && cooldownUtils.cooldown(player, "animation", cooldownSeconds)) return
        val animationBuilder = animationFactory.newAnimationBuilder(anim)
        animationBuilder.location = player.location
        animationBuilder.addMember(PlayerAnimationMember(player, "steve", cameraManager))
        if (bot) animationBuilder.addMember(BotAnimationMember("steve"))
        animationBuilder.build().play()
    }

    @Subcommand("generateskin")
    @CommandPermission("animatronics.generateskin")
    @Syntax("<name> <url>")
    fun generateSkin(sender: CommandSender, name: String, url: String?) {
        skinGenerator.generateSkinFromUrl(url, name) { sender.sendMessage("skin $name generated") }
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
            requestMessagesConfig.requestMessagesMap[requestMessagesName]!!
        )
    }

    @Subcommand("reload")
    @CommandPermission("animatronics.reload")
    fun reload(sender: CommandSender) {
        animationDataGetter.reload()
        sender.sendMessage("[Animatronics] success")
    }
}