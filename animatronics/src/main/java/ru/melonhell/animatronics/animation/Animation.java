package ru.melonhell.animatronics.animation;

import lombok.RequiredArgsConstructor;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;

@RequiredArgsConstructor
public class Animation {
    private final AnimationFile animationFile;
    private final AnimationReaderFactory animationReaderFactory;
}
