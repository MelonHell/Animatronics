package ru.melonhell.animatronics2.legacy.data.config.animation;

import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.SoundData;

import java.io.File;
import java.util.Map;

public interface IAnimationData {
    String getName();
    File getDirectory();
    Map<String, AnimationData> getAnimations();
    Map<String, SoundData> getSounds();
    int getDuration();
}
