package ru.melonhell.animatronics.sounds.player;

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

    private boolean isPlaying = false;

    @Override
    public void play(Location location) {
        isPlaying = true;
        World world = location.getWorld();
        final int[] i = {0};
        scheduleService.runTaskTimer(() -> {
            if (i[0] % ticks == inTick)
                world.playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f);
            if (i[0] % ticks == outTick)
                world.playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f);
            i[0]++;
            if (i[0] > 1200) isPlaying = false; // На всякий случай. Стопает если уже 10 минут играет
            return isPlaying;
        }, 0, 1);
    }

    @Override
    public void stop() {
        isPlaying = false;
    }
}
