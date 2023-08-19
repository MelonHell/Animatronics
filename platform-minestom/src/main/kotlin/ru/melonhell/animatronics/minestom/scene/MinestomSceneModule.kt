package ru.melonhell.animatronics.minestom.scene

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import ru.melonhell.animatronics.minestom.scene.sounds.MinestomSoundPlayerFactory

object MinestomSceneModule : AbstractModule() {
    override fun configure() {
        bind(SoundPlayerFactory::class.java).to(MinestomSoundPlayerFactory::class.java)
    }
}