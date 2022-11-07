package ru.melonhell.animatronics2.legacy.sounds;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.SoundData;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class SoundPlayerFactory {
    private final ScheduleService scheduleService;

    public ISoundPlayer newSoundPlayer(SoundData soundData, File animationFolder) {
        return newSoundPlayer(soundData.getType(), animationFolder, soundData.getArgs());
    }

    public ISoundPlayer newSoundPlayer(String type, File animationFolder, Map<String, Object> args) {
        if ("nbs".equalsIgnoreCase(type)) {
            String file = (String) args.get("file");
            short start = args.containsKey("start") ? ((Integer) args.get("start")).shortValue() : 0;
            return new NbsSoundPlayer(start, new File(animationFolder, file), scheduleService);
        }
        if ("sex".equalsIgnoreCase(type)) {
            int inTick = (int) args.get("in_tick");
            int outTick = (int) args.get("out_tick");
            int ticks = (int) args.get("ticks");
            return new SexSoundPlayer(inTick, outTick, ticks, scheduleService);
        }

        throw new RuntimeException("Неизвестный тип SoundPlayer");
    }
}
