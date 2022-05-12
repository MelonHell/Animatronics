package ru.wbjh.hotcoffee;

import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.hotcoffee.commands.CommandSex;
import ru.wbjh.library.objects.ConfigManager;
import ru.wbjh.library.objects.MessageSender;


public class HotCoffee extends JavaPlugin {

    public static ConfigManager configManager;
    public static MessageSender messageSender;

    @Override
    public void onEnable() {
        configManager = new ConfigManager(getPlugin(HotCoffee.class));
        messageSender = new MessageSender(configManager.get(null, "messages"));
        getCommand("sex").setExecutor(new CommandSex(this));
    }

    @Override
    public void onDisable() {
    }
}
