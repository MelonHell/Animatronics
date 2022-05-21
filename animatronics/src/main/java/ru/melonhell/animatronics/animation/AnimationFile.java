package ru.melonhell.animatronics.animation;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class AnimationFile {
    private final String animationLoader = "MineImator";
    private final Map<String, Object> animationArgs = new HashMap<>();
    private final int duration = 400;
    private final int frames = 10;
    private final boolean cycle = true;

    public AnimationFile () {
        animationArgs.put("file", "sex_minet.miproject");
    }
}
