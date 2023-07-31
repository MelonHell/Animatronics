package ru.melonhell.animatronics.minestom.commands

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.commands.CloudCommand

object MinestomCommandsModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), CloudCommand::class.java).apply {
            addBinding().to(TestCommand::class.java)
        }
    }
}