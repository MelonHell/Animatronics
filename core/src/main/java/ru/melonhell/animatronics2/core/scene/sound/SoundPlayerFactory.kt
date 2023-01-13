package ru.melonhell.animatronics2.core.scene.sound

import ru.melonhell.animatronics2.core.config.data.animation.sound.SoundConf
import java.io.File

interface SoundPlayerFactory {
    fun newSoundPlayer(soundConf: SoundConf, animationFolder: File): SoundPlayer
}
