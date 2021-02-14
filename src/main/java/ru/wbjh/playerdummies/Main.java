package ru.wbjh.playerdummies;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.ConfigManager;
import ru.wbjh.playerdummies.animations.Test;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandPlayAnimation;


public class Main extends JavaPlugin {

    public static ConfigManager configManager;

    @Override
    public void onEnable() {
        // start
        configManager = new ConfigManager(Main.getPlugin(Main.class));

        // commands
        getCommand("generateskin").setExecutor(new CommandGenerateSkin());
        getCommand("playanim").setExecutor(new CommandPlayAnimation());

        Test.test123();
        Bukkit.getLogger().info("WBJH-PlayerDummies ENABLED");

    }

    @Override
    public void onDisable() {
        Test.testDummy.remove();
    }
}
