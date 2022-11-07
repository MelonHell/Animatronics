package ru.melonhell.animatronics2.legacy.commands

import co.aikar.commands.BaseCommand
import co.aikar.commands.PaperCommandManager
import co.aikar.commands.annotation.*
import co.aikar.commands.bukkit.contexts.OnlinePlayer
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.command.CommandSender
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.animation.AnimationBuilder
import ru.melonhell.animatronics2.legacy.animation.AnimationFactory
import ru.melonhell.animatronics2.legacy.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.legacy.camera.CameraManager
import ru.melonhell.animatronics2.legacy.legacy.CooldownUtils
import javax.annotation.PostConstruct

@Component
@CommandAlias("animationbuilder2")
class AnimationBuilderCommand    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (
    private val paperCommandManager: PaperCommandManager,
    private val animationFactory: AnimationFactory,
    private val cameraManager: CameraManager,
    private val cooldownUtils: CooldownUtils
) : BaseCommand() {
    private val map: MutableMap<CommandSender, AnimationBuilder?> = HashMap()
    @PostConstruct
    private fun init() {
        paperCommandManager.registerCommand(this)
    }

    @Subcommand("new")
    @CommandPermission("animatronics.playanim")
    @Syntax("<pose>")
    @CommandCompletion("@animation")
    fun newAnimation(sender: CommandSender, anim: String) {
        map[sender] = animationFactory.newAnimationBuilder(anim)
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("add_player")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [setLocation] [altSkin]")
    @CommandCompletion("@players @boolean steve")
    fun addPlayer(
        sender: CommandSender,
        player: OnlinePlayer,
        @Default("false") setLocation: Boolean,
        @Default("steve") altSkin: String?
    ) {
        sender.sendMessage("setLocation $setLocation")
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        animationBuilder.addMember(PlayerAnimationMember(player.getPlayer(), altSkin, cameraManager))
        if (setLocation) animationBuilder.location = player.getPlayer().location
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("add_bot")
    @CommandPermission("animatronics.playanim")
    @Syntax("[skin]")
    fun addBot(sender: CommandSender, @Default("steve") skin: String) {
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        animationBuilder.addMember(BotAnimationMember(skin))
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("set_duration")
    @CommandPermission("animatronics.playanim")
    @Syntax("<duration>")
    fun setDuration(sender: CommandSender, duration: Int) {
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        animationBuilder.duration = duration
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("set_location")
    @CommandPermission("animatronics.playanim")
    @Syntax("<world> <x> <y> <z>")
    @CommandCompletion("@worlds")
    fun setLocation(sender: CommandSender, world: String?, x: Double, y: Double, z: Double) {
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        animationBuilder.location = Location(Bukkit.getWorld(world!!), x, y, z)
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("set_location_by_player")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player>")
    @CommandCompletion("@players @boolean")
    fun setLocationByPlayer(sender: CommandSender, player: OnlinePlayer, @Default("false") blockCenter: Boolean) {
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        val location = player.getPlayer().location
        if (blockCenter) {
            location.x = location.blockX + 0.5
            location.z = location.blockZ + 0.5
        }
        animationBuilder.location = location
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("play")
    @CommandPermission("animatronics.playanim")
    fun playAnimation(sender: CommandSender) {
        val animationBuilder = map[sender]
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку")
            return
        }
        for (member in animationBuilder.members) {
            if (!member.canStart()) {
                sender.sendMessage(member.name + " не может учавствовать в анимации")
                return
            }
        }
        animationBuilder.build().play()
        map.remove(sender)
        sender.sendMessage("[Animatronics] success")
    }

    @Subcommand("play_with_cooldown")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [altSkin]")
    @CommandCompletion("@players")
    fun playAnimationCd(sender: CommandSender, player: OnlinePlayer) {
        if (cooldownUtils.cooldown(player.getPlayer(), "animation", 30)) {
            sender.sendMessage(player.getPlayer().name + "ждёт кулдаун")
            return
        }
        playAnimation(sender)
    }
}