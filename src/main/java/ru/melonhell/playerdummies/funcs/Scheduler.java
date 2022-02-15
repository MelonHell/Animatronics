//package ru.melonhell.playerdummies.funcs;
//
//import lombok.RequiredArgsConstructor;
//import org.bukkit.Bukkit;
//import org.bukkit.scheduler.BukkitScheduler;
//import org.springframework.stereotype.Component;
//import ru.melonhell.playerdummies.PlayerDummies;
//
//@RequiredArgsConstructor
//@Component
//public class Scheduler {
//    private final BukkitScheduler scheduler = Bukkit.getScheduler();
//    private final PlayerDummies plugin;
//
//    public int delayed(Runnable runnable, int delay) {
//        return scheduler.scheduleSyncDelayedTask(plugin, runnable, delay);
//    }
//
//    public int repeating(Runnable runnable, int i, int j) {
//        return scheduler.scheduleSyncRepeatingTask(plugin, runnable, i, j);
//    }
//
//    public void stop(int id) {
//        scheduler.cancelTask(id);
//    }
//}
