package ru.melonhell.animatronics.legacy.animations;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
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
    private final int poseId;
    private final ScheduleService scheduleService;

    @Setter
    private Runnable callback = () -> {
    };

    private boolean isPlaying = false;

    public void play(int frames, int speed) {
        playCycle(frames, frames, speed);
    }

    public void stop() {
        isPlaying = false;
        callback.run();
    }

    public void playCycle(int duration, int frames, int period) {
        if (isPlaying) throw new RuntimeException("еблан, нах ты пытаешься запустить то, что уже запущено");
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
        Pose pose = animationReader.getPose(frame, poseId);
        if (pose instanceof PlayerModelPose && model instanceof PlayerModel) {
            ((PlayerModel) model).loadPose((PlayerModelPose) pose, location);
        } else {
            throw new RuntimeException("Крч еблан не ту позу не той модели ты пропихнул");
        }
    }
}
