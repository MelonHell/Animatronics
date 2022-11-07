package ru.melonhell.animatronics2.legacy.sounds;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import ru.spliterash.springspigot.schedule.ScheduleService;

@RequiredArgsConstructor
public class SexSoundPlayer implements ISoundPlayer{
    private final int inTick;
    private final int outTick;
    private final int ticks;
    private final ScheduleService scheduleService;

    @Getter
    private boolean isPlaying = false;

    @Override
    public void play(Location location, int maxDuration) {
        isPlaying = true;
        World world = location.getWorld();
        final int[] i = {0};
        scheduleService.runTaskTimer(() -> {
            if (i[0] == maxDuration) {
                isPlaying = false;
                return false;
            }
            if (i[0] % ticks == inTick)
                world.playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f);
            if (i[0] % ticks == outTick)
                world.playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f);
            i[0]++;
            return isPlaying;
        }, 0, 1);
    }

    @Override
    public void stop() {
        isPlaying = false;
    }
}
