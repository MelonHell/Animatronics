package ru.melonhell.animatronics.minestom.scene.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import java.io.File

@Component
class MinestomSoundPlayerFactory : SoundPlayerFactory {
    override fun newSoundPlayer(soundConf: SoundConf, animationFolder: File) = FakeSoundPlayer
}