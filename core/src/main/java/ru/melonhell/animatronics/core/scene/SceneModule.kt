package ru.melonhell.animatronics.core.scene

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReaderFactory

object SceneModule : AbstractModule() {
    override fun configure() {
        bind(AnimationReaderFactory::class.java)
        bind(SceneFactory::class.java)
    }
}