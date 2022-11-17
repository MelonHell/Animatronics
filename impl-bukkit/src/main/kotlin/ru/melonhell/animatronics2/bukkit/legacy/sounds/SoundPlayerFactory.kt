package ru.melonhell.animatronics2.bukkit.legacy.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.sound.NbsSoundConf
import ru.melonhell.animatronics2.core.config.data.animation.sound.SexSoundConf
import ru.melonhell.animatronics2.core.config.data.animation.sound.SoundConf
import ru.spliterash.springspigot.schedule.ScheduleService
import java.io.File

@Component
class SoundPlayerFactory(
    private val scheduleService: ScheduleService
) {
    fun newSoundPlayer(soundConf: SoundConf, animationFolder: File): ISoundPlayer {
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