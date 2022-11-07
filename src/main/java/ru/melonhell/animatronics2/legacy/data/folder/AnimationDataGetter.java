package ru.melonhell.animatronics2.legacy.data.folder;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.animation.IAnimationData;
import ru.melonhell.animatronics2.legacy.data.config.animation.YamlAnimationData;

import javax.annotation.PostConstruct;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AnimationDataGetter {
    private final JavaPlugin javaPlugin;
    @Getter
    private List<String> animationNames = new ArrayList<>();

    @PostConstruct
    public void postConstruct() {
        reload();
    }

    private void recursiveShit(File dir, String subDir) {
        File subDirFull = new File(dir, subDir);
        if (new File(subDirFull, "animation.yml").exists()) {
            animationNames.add(subDir.replace(File.separator, "."));
            return;
        }
        File[] folders = subDirFull.listFiles(File::isDirectory);
        if (folders == null) return;
        for (File folder : folders) {
            String newSubDir = subDir;
            if (!newSubDir.isEmpty()) newSubDir += File.separator;
            newSubDir += folder.getName();
            recursiveShit(dir, newSubDir);
        }
    }

    public IAnimationData getAnimationData(String name) {
        File directory = new File(javaPlugin.getDataFolder(), "animations/" + name.replace(".", "/"));
        YamlAnimationData yamlAnimationData = new YamlAnimationData(directory, name);
        yamlAnimationData.load();
        return yamlAnimationData;
    }

    public void reload() {
        this.animationNames = new ArrayList<>();
        File animationsDir = new File(javaPlugin.getDataFolder(), "animations");
        recursiveShit(animationsDir, "");
    }
}
