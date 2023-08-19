package ru.melonhell.animatronics.bukkit.debug

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import org.bukkit.event.Listener

object DebugModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), Listener::class.java).apply {
            addBinding().to(DebugSheeet::class.java)
        }
    }
}