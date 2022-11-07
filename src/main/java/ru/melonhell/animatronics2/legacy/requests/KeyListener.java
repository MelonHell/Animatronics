package ru.melonhell.animatronics2.legacy.requests;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import ru.spliterash.springspigot.listener.SpigotListener;

import java.util.Map;

@SpigotListener
@RequiredArgsConstructor
public class KeyListener implements Listener {
    private final KeyRequest keyRequest;

    @EventHandler
    public void onChangeSlot(PlayerItemHeldEvent event) {
        Player player = event.getPlayer();
        Map<Trigger, Runnable> actions = keyRequest.getActions(player);
        if (actions == null) return;
        if (!keyRequest.hasSlotAction(player)) return;
        player.getInventory().setHeldItemSlot(7);
        for (Trigger trigger : actions.keySet()) {
            if (trigger.isNumber()) {
                if (trigger.getSlotId() == event.getNewSlot()) {
                    actions.get(trigger).run();
                    keyRequest.remove(player);
                    return;
                }
            }
        }
    }

    @EventHandler
    public void onSwapHand(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();
        Map<Trigger, Runnable> actions = keyRequest.getActions(player);
        if (actions == null) return;
        for (Trigger trigger : actions.keySet()) {
            if (trigger == Trigger.SWAP_HAND) {
                event.setCancelled(true);
                actions.get(trigger).run();
                keyRequest.remove(player);
                return;
            }
        }
    }

    @EventHandler
    public void onSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        Map<Trigger, Runnable> actions = keyRequest.getActions(player);
        if (actions == null) return;
        for (Trigger trigger : actions.keySet()) {
            if (trigger == Trigger.SNEAK) {
                actions.get(trigger).run();
                keyRequest.remove(player);
                return;
            }
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        Player player = event.getPlayer();
        Map<Trigger, Runnable> actions = keyRequest.getActions(player);
        if (actions == null) return;
        for (Trigger trigger : actions.keySet()) {
            if (trigger == Trigger.DROP_ITEM) {
                event.setCancelled(true);
                actions.get(trigger).run();
                keyRequest.remove(player);
                return;
            }
        }
    }
}
