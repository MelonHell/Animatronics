package ru.melonhell.playerdummies.init;

import ru.spliterash.springspigot.init.SpringSpigotPlugin;

public class PlayerDummies extends SpringSpigotPlugin {
    @Override
    protected Class<?> getAppClass() {
        return PlayerDummiesApplication.class;
    }
}
