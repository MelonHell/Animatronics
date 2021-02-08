package ru.wbjh.playerdummies.funcs;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitScheduler;
import ru.wbjh.playerdummies.Main;

public class Scheduler {
    static BukkitScheduler scheduler = Bukkit.getScheduler();
    static Main plugin = Main.getPlugin(Main.class);

    public static int delayed(Runnable runnable, int delay) {
        return scheduler.scheduleSyncDelayedTask(plugin, runnable, delay);
    }
    public static int repeating(Runnable runnable, int i, int j) {
        return scheduler.scheduleSyncRepeatingTask(plugin, runnable, i, j);
    }
    public static void stop(int id) {
        scheduler.cancelTask(id);
    }
}
