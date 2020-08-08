package ru.wbjh.playerdummies;

import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.playerdummies.commands.CommandFixSkin;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.MetadataManager;

public class Main extends JavaPlugin {
  public void onEnable() {
    MetadataManager.setPlugin(this);
    Cleaner.cleanAll();
    getCommand("fixskin").setExecutor((CommandExecutor)new CommandFixSkin(this));
  }
}
