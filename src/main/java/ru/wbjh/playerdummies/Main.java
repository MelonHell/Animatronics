package ru.wbjh.playerdummies;

import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.objects.ConfigManager;
import ru.wbjh.playerdummies.camera.Camera;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandPlayAnimation;


public class Main extends JavaPlugin {

    public static ConfigManager configManager;

    @Override
    public void onEnable() {
        // start
        configManager = new ConfigManager(Main.getPlugin(Main.class));

        getServer().getPluginManager().registerEvents(new Camera(), this);

        // commands
        getCommand("generateskin").setExecutor(new CommandGenerateSkin());
        getCommand("playanim").setExecutor(new CommandPlayAnimation());
    }

    @Override
    public void onDisable() {
    }
}
