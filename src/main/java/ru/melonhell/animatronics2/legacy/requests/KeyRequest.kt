package ru.melonhell.animatronics2.legacy.requests

import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.spliterash.springspigot.schedule.ScheduleService

@Component
class KeyRequest(
    private val scheduleService: ScheduleService) {
    private val actionsMap: MutableMap<Player, Map<Trigger, Runnable>> = HashMap()
    private val hasSlotAction: MutableMap<Player, Boolean> = HashMap()

    //<editor-fold defaultstate="collapsed" desc="delombok">
    //</editor-fold>
    fun send(player: Player, actions: Map<Trigger, Runnable>, timeoutTicks: Int) {
        actionsMap[player] = actions
        for (trigger in actions.keys) {
            if (trigger.isNumber) {
                player.inventory.heldItemSlot = 7
                hasSlotAction[player] = true
                break
            }
        }
        scheduleService.runSyncTask({
            if (!actionsMap.containsKey(player)) return@runSyncTask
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