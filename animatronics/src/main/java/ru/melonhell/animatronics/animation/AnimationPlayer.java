package ru.melonhell.animatronics.animation;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.melonhell.animatronics.models.pose.Pose;

@Getter
@RequiredArgsConstructor
public class AnimationPlayer {

    private final Model model;
    private final Location location;
    private final IAnimationReader animationReader;
    private final JavaPlugin javaPlugin;

    private BukkitTask bukkitTask;

    @Setter
    private Runnable callback = () -> {
    };

    public void stop() {
        if (bukkitTask != null) {
            bukkitTask.cancel();
            bukkitTask = null;
        }
    }

    public void play(int duration) {
        if (bukkitTask != null) throw new RuntimeException("еблан, нах ты пытаешься запустить то, что уже запущено");
        int frames = animationReader.isCycle() ? getFrames() : duration;
        int period = 1;
        final int[] tick = {0};

        Runnable runnable = () -> {
                if (tick[0] == duration) {
                    callback.run();
                    stop();
                }
                int frame = tick[0] % frames;
                loadFrame(frame);
                tick[0]+= period;
        };

        bukkitTask = Bukkit.getScheduler().runTaskTimer(javaPlugin, runnable, 0, 1);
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
