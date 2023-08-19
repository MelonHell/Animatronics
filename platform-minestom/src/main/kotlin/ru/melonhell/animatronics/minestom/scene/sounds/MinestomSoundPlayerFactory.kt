package ru.melonhell.animatronics.minestom.scene.sounds

import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import java.io.File

@Singleton
class MinestomSoundPlayerFactory : SoundPlayerFactory {
    override fun newSoundPlayer(soundConf: SoundConf, animationFolder: File) = FakeSoundPlayer
}