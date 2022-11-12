package ru.melonhell.animatronics2.bukkit.requests

import net.md_5.bungee.api.ChatColor
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.TwoPlayerAnimation
import ru.melonhell.animatronics2.bukkit.legacy.data.config.requests.Message
import ru.melonhell.animatronics2.bukkit.legacy.data.config.requests.RequestMessages
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRotWithNoPitch

@Component
class AnimationRequestSender(
    private val keyRequest: KeyRequest,
    private val twoPlayerAnimation: TwoPlayerAnimation
) {
    fun send(playerFrom: Player, playerTo: Player, animName: String, requestMessages: RequestMessages) {
        sendMessage(playerTo, requestMessages.newRequest, playerFrom.name)
        playerTo.playSound(playerTo.location, Sound.ENTITY_PLAYER_LEVELUP, 0.25f, 1.0f)
        val actions = HashMap<Trigger, Runnable>()
        actions[Trigger.SWAP_HAND] = Runnable {
            stopTitle(playerTo)
            playerTo.playSound(playerTo.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            sendForce(playerFrom, playerTo, animName, requestMessages)
        }
        actions[Trigger.SNEAK] = Runnable {
            stopTitle(playerTo)
            playerTo.playSound(playerTo.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            sendMessage(playerFrom, requestMessages.deny, playerTo.name)
        }
        keyRequest.send(playerTo, actions, 220)
    }

    fun sendForce(playerFrom: Player, playerTo: Player, animName: String, requestMessages: RequestMessages) {
        sendMessage(playerFrom, requestMessages.select, playerFrom.name)
        val actions = HashMap<Trigger, Runnable>()
        actions[Trigger.SLOT_1] = Runnable {
            stopTitle(playerFrom)
            playerFrom.playSound(playerFrom.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            twoPlayerAnimation.play(playerFrom, playerTo, playerFrom.absolutePosRotWithNoPitch(), animName)
        }
        actions[Trigger.SLOT_2] = Runnable {
            stopTitle(playerFrom)
            playerFrom.playSound(playerFrom.location, Sound.UI_BUTTON_CLICK, 0.25f, 1.0f)
            twoPlayerAnimation.play(playerTo, playerFrom, playerFrom.absolutePosRotWithNoPitch(), animName)
        }
        keyRequest.send(playerFrom, actions, 220)
    }

    private fun sendMessage(player: Player, message: Message, senderName: String) {
        player.sendTitle(
            ChatColor.translateAlternateColorCodes(
                '&',
                message.title.replace("%sender%", senderName)
            ),
            ChatColor.translateAlternateColorCodes('&', message.subtitle.replace("%sender%", senderName)),
            10,
            200,
            10
        )
        if (!message.chat.isEmpty()) player.sendMessage(
            ChatColor.translateAlternateColorCodes(
                '&',
                message.chat.replace("%sender%", senderName)
            )
        )
    }

    private fun stopTitle(player: Player) {
        player.sendTitle(null, null, 0, 0, 0)
    }
}