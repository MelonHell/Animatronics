package ru.melonhell.animatronics.animation.reader;

import ru.melonhell.animatronics.models.pose.Pose;

public class PlayerDummiesAnimationReader implements IAnimationReader {
	@Override
	public Pose getPose(int frame, int id) {
		return null;
	}

	@Override
	public int getAnimationCount() {
		return 0;
	}

	@Override
	public int getFrameCount(int id) {
		return 0;
	}
}
