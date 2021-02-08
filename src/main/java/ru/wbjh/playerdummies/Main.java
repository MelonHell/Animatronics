package ru.wbjh.playerdummies;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.ConfigManager;
import ru.wbjh.playerdummies.animationsv2.AnimationsV2;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;


public class Main extends JavaPlugin {

    public static ConfigManager configManager;

    @Override
    public void onEnable() {
        // start
        configManager = new ConfigManager(Main.getPlugin(Main.class));

        // commands
        getCommand("generateskin").setExecutor(new CommandGenerateSkin());

        AnimationsV2.test123();
        Bukkit.getLogger().info("WBJH-PlayerDummies ENABLED");

    }

    @Override
    public void onDisable() {
        AnimationsV2.testDummy.remove();
    }
}
