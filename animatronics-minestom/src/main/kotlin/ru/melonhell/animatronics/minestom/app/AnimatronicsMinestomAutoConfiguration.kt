package ru.melonhell.animatronics.minestom.app

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.app.AnimatronicsCoreModule

class AnimatronicsMinestomModule : AbstractModule() {
    override fun configure() {
        install(AnimatronicsCoreModule)
    }
}