package ru.melonhell.animatronics2.bukkit.sounds

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.SoundData
import ru.spliterash.springspigot.schedule.ScheduleService
import java.io.File

@Component
class SoundPlayerFactory(
    private val scheduleService: ScheduleService
) {
    fun newSoundPlayer(soundData: SoundData, animationFolder: File): ISoundPlayer {
        return newSoundPlayer(soundData.type, animationFolder, soundData.args)
    }

    fun newSoundPlayer(type: String, animationFolder: File, args: Map<String, Any>): ISoundPlayer {
        if ("nbs".equals(type, ignoreCase = true)) {
            val file = args["file"] as String?
            val start = if (args.containsKey("start")) (args["start"] as Int?)!!.toShort() else 0
            return NbsSoundPlayer(start, File(animationFolder, file), scheduleService)
        }
        if ("sex".equals(type, ignoreCase = true)) {
            val inTick = args["in_tick"] as Int
            val outTick = args["out_tick"] as Int
            val ticks = args["ticks"] as Int
            return SexSoundPlayer(inTick, outTick, ticks, scheduleService)
        }
        throw RuntimeException("Неизвестный тип SoundPlayer")
    }
}