package ru.melonhell.animatronics2.legacy.requests;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class KeyRequest {
    private final ScheduleService scheduleService;
    private final Map<Player, Map<Trigger, Runnable>> actionsMap = new HashMap<>();
    private final Map<Player, Boolean> hasSlotAction = new HashMap<>();
    public void send(Player player, Map<Trigger, Runnable> actions, int timeoutTicks) {
        actionsMap.put(player, actions);
        for (Trigger trigger : actions.keySet()) {
            if (trigger.isNumber()) {
                player.getInventory().setHeldItemSlot(7);
                hasSlotAction.put(player, true);
                break;
            }
        }
        scheduleService.runSyncTask(() -> {
            if (!actionsMap.containsKey(player)) return;
            hasSlotAction.remove(player);
            actionsMap.remove(player);
            Runnable runnable = actions.get(Trigger.TIMEOUT);
            if (runnable != null) runnable.run();
        }, timeoutTicks);
    }

    public void remove(Player player) {
        hasSlotAction.remove(player);
        actionsMap.remove(player);
    }

    public Map<Trigger, Runnable> getActions(Player player) {
        return actionsMap.get(player);
    }

    public boolean hasSlotAction(Player player) {
        Boolean aBoolean = hasSlotAction.get(player);
        if (aBoolean == null) return false;
        return aBoolean;
    }
}
