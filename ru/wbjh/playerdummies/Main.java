package ru.wbjh.playerdummies;

import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.playerdummies.commands.CommandFixSkin;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandGetSkin;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.MetadataManager;

public class Main extends JavaPlugin {
  public void onEnable() {
    MetadataManager.setPlugin(this);
    Cleaner.cleanAll();
    getCommand("generateskin").setExecutor((CommandExecutor)new CommandGenerateSkin(this));
    getCommand("fixskin").setExecutor((CommandExecutor)new CommandFixSkin(this));
    getCommand("getskin").setExecutor((CommandExecutor)new CommandGetSkin(this));
  }
}
