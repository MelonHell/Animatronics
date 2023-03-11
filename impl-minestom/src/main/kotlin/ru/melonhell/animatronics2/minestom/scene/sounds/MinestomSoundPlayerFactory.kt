package ru.melonhell.animatronics2.minestom.scene.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayerFactory
import java.io.File

@Component
class MinestomSoundPlayerFactory : SoundPlayerFactory {
    override fun newSoundPlayer(soundConf: SoundConf, animationFolder: File) = FakeSoundPlayer
}