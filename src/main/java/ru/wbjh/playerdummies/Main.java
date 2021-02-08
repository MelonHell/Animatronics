package ru.wbjh.playerdummies;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.ConfigManager;
import ru.wbjh.playerdummies.animations.Animations;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;


public class Main extends JavaPlugin {

    public static ConfigManager configManager;

    @Override
    public void onEnable() {
        // start
        configManager = new ConfigManager(Main.getPlugin(Main.class));

        // commands
        getCommand("generateskin").setExecutor(new CommandGenerateSkin());

        Animations.test123();
        Bukkit.getLogger().info("WBJH-PlayerDummies ENABLED");

    }

    @Override
    public void onDisable() {
        Animations.testDummy.remove();
    }
}
