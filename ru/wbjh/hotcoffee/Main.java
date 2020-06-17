package ru.wbjh.hotcoffee;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandExecutor;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.EulerAngle;
import ru.wbjh.hotcoffee.callbacks.AnimationCallback;
import ru.wbjh.hotcoffee.commands.CommandFixSkin;
import ru.wbjh.hotcoffee.commands.CommandGenerateSkin;
import ru.wbjh.hotcoffee.commands.CommandSex;
import ru.wbjh.hotcoffee.commands.test.CommandFixSpeed;
import ru.wbjh.hotcoffee.commands.test.CommandSummonDummy;
import ru.wbjh.hotcoffee.commands.test.CommandSummonLimb;
import ru.wbjh.hotcoffee.commands.test.CommandSummonSkull;
import ru.wbjh.hotcoffee.commands.test.CommandTestSound;
import ru.wbjh.hotcoffee.events.CameraLock;
import ru.wbjh.hotcoffee.events.KeyBinds;
import ru.wbjh.hotcoffee.funcs.Cleaner;
import ru.wbjh.hotcoffee.funcs.MetadataManager;
import ru.wbjh.hotcoffee.objects.dummy.Dummy;

public class Main extends JavaPlugin {
  public void onEnable() {
    MetadataManager.setPlugin(this);
    Cleaner.cleanAll();
    getCommand("sex").setExecutor((CommandExecutor)new CommandSex(this));
    getCommand("generateskin").setExecutor((CommandExecutor)new CommandGenerateSkin(this));
    getCommand("fixskin").setExecutor((CommandExecutor)new CommandFixSkin(this));
    getCommand("summonskull").setExecutor((CommandExecutor)new CommandSummonSkull(this));
    getCommand("summonlimb").setExecutor((CommandExecutor)new CommandSummonLimb(this));
    getCommand("summondummy").setExecutor((CommandExecutor)new CommandSummonDummy(this));
    getCommand("fixspeed").setExecutor((CommandExecutor)new CommandFixSpeed(this));
    getCommand("ts").setExecutor((CommandExecutor)new CommandTestSound(this));
    getServer().getPluginManager().registerEvents((Listener)new CameraLock(), (Plugin)this);
    getServer().getPluginManager().registerEvents((Listener)new KeyBinds(), (Plugin)this);
    AnimationCallback callback = dummy -> dummy.remove();
    World world = Bukkit.getWorld("worlds/main");
    Location testLoc = new Location(world, -5.5D, 71.0D, 8.5D);
    Dummy testDummy1 = new Dummy(testLoc, new EulerAngle(0.0D, 0.0D, 0.0D), true);
    testDummy1.setSkin("Pepe");
    testDummy1.runAnimation("doggy", 0, Math.toRadians(0.0D), 40, callback);
    Dummy testDummy2 = new Dummy(testLoc, new EulerAngle(0.0D, 0.0D, 0.0D));
    testDummy2.setSkin("boobs_sexy");
    testDummy2.runAnimation("doggy", 1, Math.toRadians(0.0D), 40, callback);
  }
  
  public void onDisable() {
    getLogger().info("zalupa onDisable");
  }
}
