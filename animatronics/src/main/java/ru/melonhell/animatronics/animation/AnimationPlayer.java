package ru.melonhell.animatronics.animation;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.melonhell.animatronics.models.pose.Pose;
import ru.spliterash.springspigot.schedule.ScheduleService;
import ru.spliterash.springspigot.schedule.func.CancelRunnable;

@Getter
@RequiredArgsConstructor
public class AnimationPlayer {

    private final Model model;
    private final Location location;
    private final IAnimationReader animationReader;
    private final ScheduleService scheduleService;

    @Setter
    private Runnable callback = () -> {
    };

    private boolean isPlaying = false;

    public void stop() {
        isPlaying = false;
        callback.run();
    }

    public void play(int duration) {
        if (isPlaying) throw new RuntimeException("еблан, нах ты пытаешься запустить то, что уже запущено");
        int frames = animationReader.isCycle() ? getFrames() : duration;
        int period = 1;
        isPlaying = true;
        final int[] tick = {0};
        CancelRunnable cancelRunnable = () -> {
            if (tick[0] == duration || !isPlaying) {
                callback.run();
                isPlaying = false;
                return false;
            }
            int frame = tick[0] % frames;
            loadFrame(frame);
            tick[0]+= period;
            return true;
        };
        scheduleService.runTaskTimer(cancelRunnable, 0, period);
    }

    public void loadFrame(int frame) {
        Pose pose = animationReader.getPose(frame);
        if (pose instanceof PlayerModelPose && model instanceof PlayerModel) {
            ((PlayerModel) model).loadPose((PlayerModelPose) pose, location);
        } else {
            throw new RuntimeException("Крч еблан не ту позу не той модели ты пропихнул");
        }
    }

    private int getFrames() {
        return animationReader.getFrames() * 20 / animationReader.getTempo();
    }
}
