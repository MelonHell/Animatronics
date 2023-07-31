package ru.melonhell.animatronics.bukkit.legacy.requests

import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.md_5.bungee.api.ChatColor
import org.bukkit.Sound
import org.bukkit.entity.Player
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitPlayer.Companion.wrap
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitWorld.Companion.wrap
import ru.melonhell.animatronics.bukkit.legacy.TwoPlayerAnimation
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.core.config.data.requests.MessageConf
import ru.melonhell.animatronics.core.config.data.requests.RequestMessageConf

@Singleton
class AnimationRequestSender @Inject constructor(
    private val keyRequest: KeyRequest,
    private val twoPlayerAnimation: TwoPlayerAnimation,
) {
    fun send(playerFrom: Player, playerTo: Player, animName: String, requestMessageConf: RequestMessageConf) {
        sendMessage(playerTo, requestMessageConf.newRequest, playerFrom.name)
        playerTo.playSound(playerTo.location, Sound.ENTITY_PLAYER_LEVELUP, 0.25f, 1.0f)
        val actions = HashMap<Trigger, Runnable>()
        actions[Trigger.SWAP_HAND] = Runnable {
            stopTitle(playerTo)
            playerTo.playSound(playerTo.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            sendForce(playerFrom, playerTo, animName, requestMessageConf)
        }
        actions[Trigger.SNEAK] = Runnable {
            stopTitle(playerTo)
            playerTo.playSound(playerTo.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            sendMessage(playerFrom, requestMessageConf.deny, playerTo.name)
        }
        keyRequest.send(playerTo, actions, 220)
    }

    private fun sendForce(
        playerFrom: Player,
        playerTo: Player,
        animName: String,
        requestMessageConf: RequestMessageConf,
    ) {
        sendMessage(playerFrom, requestMessageConf.select, playerFrom.name)
        val actions = HashMap<Trigger, Runnable>()
        actions[Trigger.SLOT_1] = Runnable {
            stopTitle(playerFrom)
            playerFrom.playSound(playerFrom.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            twoPlayerAnimation.play(
                playerFrom.wrap(),
                playerTo.wrap(),
                playerFrom.world.wrap(),
                playerFrom.location.wrap().transformWithNoPitch(),
                animName
            )
        }
        actions[Trigger.SLOT_2] = Runnable {
            stopTitle(playerFrom)
            playerFrom.playSound(playerFrom.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            twoPlayerAnimation.play(
                playerTo.wrap(),
                playerFrom.wrap(),
                playerFrom.world.wrap(),
                playerFrom.location.wrap().transformWithNoPitch(),
                animName
            )
        }
        keyRequest.send(playerFrom, actions, 220)
    }

    private fun sendMessage(player: Player, messageConf: MessageConf, senderName: String) {
        player.sendTitle(
            ChatColor.translateAlternateColorCodes(
                '&',
                messageConf.title.replace("%sender%", senderName)
            ),
            ChatColor.translateAlternateColorCodes('&', messageConf.subtitle.replace("%sender%", senderName)),
            10,
            200,
            10
        )
        if (messageConf.chat.isNotEmpty()) player.sendMessage(
            ChatColor.translateAlternateColorCodes(
                '&',
                messageConf.chat.replace("%sender%", senderName)
            )
        )
    }

    private fun stopTitle(player: Player) {
        player.sendTitle(null, null, 0, 0, 0)
    }
}