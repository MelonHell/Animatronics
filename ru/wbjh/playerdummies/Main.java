package ru.wbjh.playerdummies;

import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.ConfigManager;
import ru.wbjh.playerdummies.commands.CommandFixSkin;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandGetSkin;

public class Main extends JavaPlugin {
  public static ConfigManager configManager;
  
  public void onEnable() {
    configManager = new ConfigManager((Plugin)getPlugin(Main.class));
    getCommand("generateskin").setExecutor((CommandExecutor)new CommandGenerateSkin(this));
    getCommand("fixskin").setExecutor((CommandExecutor)new CommandFixSkin(this));
    getCommand("getskin").setExecutor((CommandExecutor)new CommandGetSkin(this));
  }
}
