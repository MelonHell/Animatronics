package ru.melonhell.playerdummies.legacy.wbjhlib;

import org.bukkit.entity.Player;

@Deprecated
public class CooldownAPI {

    public static void set(Player p, String name, int seconds){
        MetadataAPI.set(p, "cooldown." + name, System.currentTimeMillis() + seconds * 1000);
    }

    public static int getSeconds(Player p, String name){
        Long cd = MetadataAPI.get(p, "cooldown." + name);
        if (cd == null) return 0;
        if (cd <= System.currentTimeMillis()) {
            return 0;
        } else {
            return (int) ((cd - System.currentTimeMillis()) / 1000);
        }
    }

    public static boolean has(Player p, String name) {
        if (MetadataAPI.has(p, "cooldown." + name)) {
            Long cd = MetadataAPI.get(p, "cooldown." + name);
            if (cd == null) return false;
            return cd >= System.currentTimeMillis();
        }
        return false;
    }

    public static boolean cooldown(Player p, String name, int seconds) {
        if (p.hasPermission("wbjh.bypasscooldowns")) return false;
        if (has(p, name)) {
            p.sendMessage("Повторное использование команды возможно через " + CooldownAPI.getSeconds(p, name) + " сек.");
            return true;
        } else {
            set(p, name, seconds);
            return false;
        }
    }

}
