package ru.melonhell.animatronics.animation.config.yaml;

import de.exlll.configlib.annotation.ElementType;
import de.exlll.configlib.configs.yaml.YamlConfiguration;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.animation.config.yaml.types.AnimationData;
import ru.melonhell.animatronics.animation.config.yaml.types.SoundData;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("FieldMayBeFinal")
@Getter
public class YamlAnimationInfo extends YamlConfiguration {
    public YamlAnimationInfo(JavaPlugin javaPlugin, String name) {
        super(new File(javaPlugin.getDataFolder(), "animations/" + name + "/animation.yml").toPath());
    }

    @ElementType(AnimationData.class)
    private Map<String, AnimationData> animations = new HashMap<>();
    @ElementType(SoundData.class)
    private Map<String, SoundData> sounds = new HashMap<>();
    private int duration = 0;
}
