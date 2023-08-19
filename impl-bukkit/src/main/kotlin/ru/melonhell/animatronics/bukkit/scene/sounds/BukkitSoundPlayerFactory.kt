package ru.melonhell.animatronics.bukkit.scene.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.animation.sound.MinecraftSoundConf
import ru.melonhell.animatronics.core.config.data.animation.sound.NbsSoundConf
import ru.melonhell.animatronics.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import ru.spliterash.springspigot.schedule.ScheduleService
import java.io.File

@Component
class BukkitSoundPlayerFactory(
    private val scheduleService: ScheduleService
) : SoundPlayerFactory {
    override fun newSoundPlayer(soundConf: SoundConf, animationFolder: File): SoundPlayer {
        return when (soundConf) {
            is NbsSoundConf -> NbsSoundPlayer(
                soundConf.start.toShort(),
                File(animationFolder, soundConf.file),
                scheduleService
            )

            is MinecraftSoundConf -> MinecraftSoundPlayer(
                soundConf.sound,
                soundConf.volume,
                soundConf.pitch,
                soundConf.maxDistance
            )

            else -> throw IllegalArgumentException("Неизвестный тип SoundPlayer")
        }
    }
}