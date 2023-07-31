package ru.melonhell.animatronics.bukkit.commands

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.commands.CloudCommand

object BukkitCommandsModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), CloudCommand::class.java).apply {
            addBinding().to(DebugCommand::class.java)
            addBinding().to(LegacyCommand::class.java)
        }
    }
}