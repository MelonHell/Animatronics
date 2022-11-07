package ru.melonhell.animatronics2.legacy.requests

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerDropItemEvent
import org.bukkit.event.player.PlayerItemHeldEvent
import org.bukkit.event.player.PlayerSwapHandItemsEvent
import org.bukkit.event.player.PlayerToggleSneakEvent
import ru.spliterash.springspigot.listener.SpigotListener

@SpigotListener
class KeyListener    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (private val keyRequest: KeyRequest) : Listener {
    @EventHandler
    fun onChangeSlot(event: PlayerItemHeldEvent) {
        val player = event.player
        val actions = keyRequest.getActions(player) ?: return
        if (!keyRequest.hasSlotAction(player)) return
        player.inventory.heldItemSlot = 7
        for (trigger in actions.keys) {
            if (trigger.isNumber) {
                if (trigger.slotId == event.newSlot) {
                    actions[trigger]!!.run()
                    keyRequest.remove(player)
                    return
                }
            }
        }
    }

    @EventHandler
    fun onSwapHand(event: PlayerSwapHandItemsEvent) {
        val player = event.player
        val actions = keyRequest.getActions(player) ?: return
        for (trigger in actions.keys) {
            if (trigger == Trigger.SWAP_HAND) {
                event.isCancelled = true
                actions[trigger]!!.run()
                keyRequest.remove(player)
                return
            }
        }
    }

    @EventHandler
    fun onSneak(event: PlayerToggleSneakEvent) {
        val player = event.player
        val actions = keyRequest.getActions(player) ?: return
        for (trigger in actions.keys) {
            if (trigger == Trigger.SNEAK) {
                actions[trigger]!!.run()
                keyRequest.remove(player)
                return
            }
        }
    }

    @EventHandler
    fun onDrop(event: PlayerDropItemEvent) {
        val player = event.player
        val actions = keyRequest.getActions(player) ?: return
        for (trigger in actions.keys) {
            if (trigger == Trigger.DROP_ITEM) {
                event.isCancelled = true
                actions[trigger]!!.run()
                keyRequest.remove(player)
                return
            }
        }
    }
}