package ru.melonhell.animatronics.core.commands

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import ru.melonhell.animatronics.core.commands.base.LiteModule

object CoreCommandsModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), LiteModule::class.java).apply {
            addBinding().to(AnimatronicsCommand::class.java)
            addBinding().to(AnimationArgument::class.java)
        }
    }
}