package ru.melonhell.animatronics.minestom.app

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.app.AnimatronicsCoreModule
import ru.melonhell.animatronics.minestom.commands.MinestomCommandsModule
import ru.melonhell.animatronics.minestom.craft.MinestomCraftModule
import ru.melonhell.animatronics.minestom.scene.MinestomSceneModule

object AnimatronicsMinestomModule : AbstractModule() {
    override fun configure() {
        install(AnimatronicsCoreModule)
        bind(MinestomCloudCommandRegisterer::class.java).asEagerSingleton()

        install(MinestomCommandsModule)
        install(MinestomCraftModule)
        install(MinestomSceneModule)
    }
}