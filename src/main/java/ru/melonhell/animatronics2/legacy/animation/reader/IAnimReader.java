package ru.melonhell.animatronics2.legacy.animation.reader;

import ru.melonhell.animatronics2.legacy.models.pose.Pose;

public interface IAnimReader {
    Pose getPose(int frame);
    int getFrames();
    boolean isCycle();
    int getTempo();
}
