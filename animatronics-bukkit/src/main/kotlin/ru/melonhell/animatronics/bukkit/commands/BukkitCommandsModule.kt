package ru.melonhell.animatronics.bukkit.commands

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.commands.base.LiteModule

object BukkitCommandsModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), LiteModule::class.java).apply {
            addBinding().to(LegacyCommand::class.java)
            addBinding().to(DebugCommand::class.java)
        }
    }
}