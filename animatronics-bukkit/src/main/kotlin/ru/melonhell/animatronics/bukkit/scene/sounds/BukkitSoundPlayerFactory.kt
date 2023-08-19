package ru.melonhell.animatronics.bukkit.scene.sounds

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.core.config.data.animation.sound.MinecraftSoundConf
import ru.melonhell.animatronics.core.config.data.animation.sound.NbsSoundConf
import ru.melonhell.animatronics.core.config.data.animation.sound.SexSoundConf
import ru.melonhell.animatronics.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import java.io.File

@Singleton
class BukkitSoundPlayerFactory @Inject constructor(
    private val javaPlugin: JavaPlugin,
) : SoundPlayerFactory {
    override fun newSoundPlayer(soundConf: SoundConf, animationFolder: File): SoundPlayer {
        return when (soundConf) {
            is NbsSoundConf -> NbsSoundPlayer(
                soundConf.start.toShort(),
                File(animationFolder, soundConf.file),
                javaPlugin
            )

            is MinecraftSoundConf -> MinecraftSoundPlayer(
                soundConf.sound,
                soundConf.volume,
                soundConf.pitch,
                soundConf.maxDistance
            )

            is SexSoundConf -> SexSoundPlayer(
                soundConf.inTick,
                soundConf.outTick,
                soundConf.ticks,
                javaPlugin
            )

            else -> throw RuntimeException("Неизвестный тип SoundPlayer")
        }
    }
}