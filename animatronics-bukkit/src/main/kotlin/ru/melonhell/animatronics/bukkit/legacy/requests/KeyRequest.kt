package ru.melonhell.animatronics.bukkit.legacy.requests

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin

@Singleton
class KeyRequest @Inject constructor(
    private val javaPlugin: JavaPlugin,
) {
    private val actionsMap: MutableMap<Player, Map<Trigger, Runnable>> = HashMap()
    private val hasSlotAction: MutableMap<Player, Boolean> = HashMap()


    fun send(player: Player, actions: Map<Trigger, Runnable>, timeoutTicks: Int) {
        actionsMap[player] = actions
        for (trigger in actions.keys) {
            if (trigger.isNumber) {
                player.inventory.heldItemSlot = 7
                hasSlotAction[player] = true
                break
            }
        }

        Bukkit.getScheduler().runTaskLater(javaPlugin, Runnable {
            if (!actionsMap.containsKey(player)) return@Runnable
            hasSlotAction.remove(player)
            actionsMap.remove(player)
            val runnable = actions[Trigger.TIMEOUT]
            runnable?.run()
        }, timeoutTicks.toLong())
    }

    fun remove(player: Player) {
        hasSlotAction.remove(player)
        actionsMap.remove(player)
    }

    fun getActions(player: Player): Map<Trigger, Runnable>? {
        return actionsMap[player]
    }

    fun hasSlotAction(player: Player): Boolean {
        return hasSlotAction[player] ?: return false
    }
}