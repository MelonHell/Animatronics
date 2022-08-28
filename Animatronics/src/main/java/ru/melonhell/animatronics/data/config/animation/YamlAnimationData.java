package ru.melonhell.animatronics.data.config.animation;

import de.exlll.configlib.annotation.ElementType;
import de.exlll.configlib.configs.yaml.YamlConfiguration;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.data.config.animation.types.AnimationData;
import ru.melonhell.animatronics.data.config.animation.types.SoundData;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("FieldMayBeFinal")
@Getter
public class YamlAnimationData extends YamlConfiguration implements IAnimationData {
    private final File directory;

    public YamlAnimationData(File directory) {
        super(new File(directory, "animation.yml").toPath());
        this.directory = directory;
    }

    @ElementType(AnimationData.class)
    private Map<String, AnimationData> animations = new HashMap<>();
    @ElementType(SoundData.class)
    private Map<String, SoundData> sounds = new HashMap<>();
    private int duration = 0;
}
