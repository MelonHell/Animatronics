package ru.melonhell.animatronics.core.scene.sound

import ru.melonhell.animatronics.core.config.data.animation.sound.SoundConf
import java.io.File

interface SoundPlayerFactory {
    fun newSoundPlayer(soundConf: SoundConf, animationFolder: File): SoundPlayer
}
