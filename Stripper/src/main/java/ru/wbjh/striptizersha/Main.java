package ru.wbjh.striptizersha;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    static StriptizershaNew striptizersha;


    @Override
    public void onEnable() {
        striptizersha = new StriptizershaNew();
    }

    @Override
    public void onDisable() {
        striptizersha.remove();
    }
}
