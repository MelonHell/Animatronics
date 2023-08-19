package ru.melonhell.animatronics.core.app

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.commands.CoreCommandsModule
import ru.melonhell.animatronics.core.config.ConfigModule
import ru.melonhell.animatronics.core.models.ModelsModule
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.SceneModule
import ru.melonhell.animatronics.core.skinLib.SkinLibModule

object AnimatronicsCoreModule : AbstractModule() {
    override fun configure() {
        install(CoreCommandsModule)
        install(SkinLibModule)

        install(ModelsModule)
        install(ConfigModule)

        install(SceneModule)
    }
}