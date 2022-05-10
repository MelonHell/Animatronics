package ru.melonhell.animatronics.animation.reader;

import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class AnimationReaderFactory {
    private final JavaPlugin javaPlugin;

    public IAnimationReader getAnimationReader(String name, File animationFolder, Map<String, Object> args) {
        if (Objects.equals(name, "MineImator")) {
            Object fileObj = args.get("file");
            if (!(fileObj instanceof String)) return null;
            String file = (String) fileObj;
            try {
                return new MineImatorAnimationReader(animationFolder + "/" + file);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        if (Objects.equals(name, "Legacy")) {
            Object fileObj = args.get("files");
            if (!(fileObj instanceof List)) return null;
            List<?> list = (List<?>) fileObj;
            List<FileConfiguration> fcList = new ArrayList<>();
            for (Object o : list) {
                if (!(o instanceof String)) continue;
                String fileName = (String) o;
                FileConfiguration animFc = YamlConfiguration.loadConfiguration(new File(animationFolder, fileName));
                fcList.add(animFc);
            }
            return new PlayerDummiesAnimationReader(fcList);
        }
        return null;
    }
}
