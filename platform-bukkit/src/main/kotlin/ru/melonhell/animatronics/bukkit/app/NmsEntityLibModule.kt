package ru.melonhell.animatronics.bukkit.app

import com.google.inject.AbstractModule
import ru.melonhell.nmsentitylib.NmsEntityLib


object NmsEntityLibModule : AbstractModule() {
    override fun configure() {
        bind(NmsEntityLib::class.java).toInstance(NmsEntityLib.INSTANCE)
    }
}