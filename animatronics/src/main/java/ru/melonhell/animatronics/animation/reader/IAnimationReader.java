package ru.melonhell.animatronics.animation.reader;

import ru.melonhell.animatronics.models.pose.Pose;

public interface IAnimationReader {
    Pose getPose(int frame);
    int getFrames();
    boolean isCycle();
    int getTempo();
}
