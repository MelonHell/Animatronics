package ru.melonhell.animatronics.legacy.animations;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import ru.melonhell.animatronics.animation.reader.OldAnimationReader;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.spliterash.springspigot.schedule.ScheduleService;

@Getter
@Setter
@Deprecated
@RequiredArgsConstructor
public class AnimationPlayer {

	private final PlayerModel playerModel;
	private final Location location;
	private final double yaw;
	private final ScheduleService scheduleService;
	private final OldAnimationReader animationReader;

	Runnable callback = () -> {
	};

	boolean isPlaying = false;

	public void play(int frames, int speed) {
		playCycle(frames, frames, speed);
	}

	public void stop() {
		setPlaying(false);
		callback.run();
	}

	public void playCycle(int duration, int frames, int speed) {
		setPlaying(true);
		for (int i = 0; i < duration; i += speed) {
			int finalI = i % frames;
			scheduleService.runSyncTask(() -> {
				if (isPlaying()) loadFrame(finalI);
			}, (long) i * speed);
		}
		scheduleService.runSyncTask(() -> {
			if (isPlaying()) {
				callback.run();
				setPlaying(false);
			}
		}, (long) duration * speed);
	}

	public void loadFrame(int frame) {
		PlayerModelPose pose = animationReader.getPose(frame, 0);
		playerModel.loadPose(pose, location, yaw);
	}
}
