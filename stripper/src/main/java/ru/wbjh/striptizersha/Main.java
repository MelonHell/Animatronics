package ru.wbjh.striptizersha;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    static Striptizersha striptizersha;


    @Override
    public void onEnable() {
        // Plugin startup logic

        Bukkit.getScheduler().scheduleSyncDelayedTask(this, () -> {
            striptizersha = new Striptizersha();
        }, 200);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        striptizersha.remove();

    }
}
