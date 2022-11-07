package ru.melonhell.animatronics2.legacy.data.config.animation;

import de.exlll.configlib.annotation.ElementType;
import de.exlll.configlib.configs.yaml.YamlConfiguration;
import lombok.Getter;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.SoundData;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("FieldMayBeFinal")
@Getter
public class YamlAnimationData extends YamlConfiguration implements IAnimationData {
    private final File directory;
    private final String name;

    public YamlAnimationData(File directory, String name) {
        super(new File(directory, "animation.yml").toPath());
        this.directory = directory;
        this.name = name;
    }

    @ElementType(AnimationData.class)
    private Map<String, AnimationData> animations = new HashMap<>();
    @ElementType(SoundData.class)
    private Map<String, SoundData> sounds = new HashMap<>();
    private int duration = 0;
}
