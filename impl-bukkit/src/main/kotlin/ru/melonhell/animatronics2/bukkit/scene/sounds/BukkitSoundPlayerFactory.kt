package ru.melonhell.animatronics2.bukkit.scene.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.sound.NbsSoundConf
import ru.melonhell.animatronics2.core.config.data.animation.sound.SexSoundConf
import ru.melonhell.animatronics2.core.config.data.animation.sound.SoundConf
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayer
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayerFactory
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

            is SexSoundConf -> SexSoundPlayer(
                soundConf.inTick,
                soundConf.outTick,
                soundConf.ticks,
                scheduleService
            )

            else -> throw RuntimeException("Неизвестный тип SoundPlayer")
        }
    }
}