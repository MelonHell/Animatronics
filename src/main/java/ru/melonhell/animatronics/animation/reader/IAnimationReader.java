package ru.melonhell.animatronics.animation.reader;

import ru.melonhell.animatronics.models.pose.Pose;

public interface IAnimationReader {
	Pose getPose(int frame, int id);
	int getAnimationCount();
	int getFrameCount(int id);
}
