package ru.melonhell.animatronics.core.commands

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder

object CoreCommandsModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), CloudCommand::class.java).apply {
            addBinding().to(AnimatronicsCommand::class.java)
        }
    }
}