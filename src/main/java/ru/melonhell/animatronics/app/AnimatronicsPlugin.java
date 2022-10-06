package ru.melonhell.animatronics.app;

import ru.spliterash.springspigot.init.SpringSpigotPlugin;

public class AnimatronicsPlugin extends SpringSpigotPlugin {
    @Override
    protected Class<?> getAppClass() {
        return AnimatronicsApplication.class;
    }
}
