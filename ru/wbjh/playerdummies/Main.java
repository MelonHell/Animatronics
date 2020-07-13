package ru.wbjh.playerdummies;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.playerdummies.commands.CommandFixSkin;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.MetadataManager;

public class Main extends JavaPlugin {
  public void onEnable() {
    MetadataManager.setPlugin(this);
    Cleaner.cleanAll();
    getCommand("generateskin").setExecutor((CommandExecutor)new CommandGenerateSkin(this));
    getCommand("fixskin").setExecutor((CommandExecutor)new CommandFixSkin(this));
    Player p = Bukkit.getPlayer("MelonHell");
  }
}
