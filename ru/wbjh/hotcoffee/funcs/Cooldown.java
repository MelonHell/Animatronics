package ru.wbjh.hotcoffee.funcs;

import org.bukkit.entity.Player;
import org.bukkit.metadata.Metadatable;
import ru.wbjh.hotcoffee.configs.MessagesConfig;

public class Cooldown {
  public static void set(Player p, String name, int seconds) {
    MetadataManager.set((Metadatable)p, "cooldown." + name, Long.valueOf(System.currentTimeMillis() + (seconds * 1000)));
  }
  
  public static int getSeconds(Player p, String name) {
    long cd = ((Long)MetadataManager.<Long>get((Metadatable)p, "cooldown." + name)).longValue();
    if (cd <= System.currentTimeMillis())
      return 0; 
    return (int)((cd - System.currentTimeMillis()) / 1000L);
  }
  
  public static boolean has(Player p, String name) {
    if (MetadataManager.has((Metadatable)p, "cooldown." + name)) {
      long cd = ((Long)MetadataManager.<Long>get((Metadatable)p, "cooldown." + name)).longValue();
      return (cd >= System.currentTimeMillis());
    } 
    return false;
  }
  
  public static boolean cooldown(Player p, String name, int seconds) {
    if (p.hasPermission("hotcoffee.bypasscooldowns"))
      return false; 
    if (has(p, name)) {
      p.sendMessage(MessagesConfig.get("error.cooldown", getSeconds(p, "sex") + ""));
      return true;
    } 
    set(p, name, seconds);
    return false;
  }
}
