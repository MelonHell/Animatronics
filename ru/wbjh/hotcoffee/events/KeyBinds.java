package ru.wbjh.hotcoffee.events;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.metadata.Metadatable;
import ru.wbjh.hotcoffee.callbacks.NumberCallback;
import ru.wbjh.hotcoffee.funcs.MetadataManager;
import ru.wbjh.hotcoffee.objects.WaitNumberData;

public class KeyBinds implements Listener {
  @EventHandler
  public void pressNumberEvent(PlayerItemHeldEvent e) {
    Player p = e.getPlayer();
    if (MetadataManager.has((Metadatable)p, "wait_number")) {
      WaitNumberData wnd = (WaitNumberData)MetadataManager.get((Metadatable)p, "wait_number");
      int newSlot = e.getNewSlot();
      if (newSlot <= wnd.max - 1) {
        MetadataManager.remove((Metadatable)p, "wait_number");
        p.getInventory().setHeldItemSlot(wnd.slot);
        wnd.callback.select(p, newSlot + 1);
      } else {
        p.getInventory().setHeldItemSlot(7);
      } 
    } 
  }
  
  @EventHandler
  public void pressShiftEvent(PlayerToggleSneakEvent e) {
    Player p = e.getPlayer();
  }
  
  @EventHandler
  public void pressFEvent(PlayerSwapHandItemsEvent e) {
    Player p = e.getPlayer();
  }
  
  public static void waitNumber(Player p, int max, NumberCallback callback) {
    int slot = p.getInventory().getHeldItemSlot();
    p.getInventory().setHeldItemSlot(7);
    WaitNumberData wnd = new WaitNumberData(slot, max, callback);
    MetadataManager.set((Metadatable)p, "wait_number", wnd);
  }
}
