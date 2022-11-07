package ru.melonhell.animatronics2.legacy.app

import ru.spliterash.springspigot.init.SpringSpigotPlugin

class AnimatronicsPlugin : SpringSpigotPlugin() {
    override fun getAppClass(): Class<*> {
        return AnimatronicsApplication::class.java
    }
}