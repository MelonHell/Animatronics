package ru.melonhell.animatronics2.legacy.animation.reader;

import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData;

import java.io.File;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AnimReaderFactory {
    public IAnimReader newAnimationReader(AnimationData animationData, File animationFolder) {
        return newAnimationReader(animationData.getType(), animationFolder, animationData.getArgs());
    }
    public IAnimReader newAnimationReader(String type, File animationFolder, Map<String, Object> args) {
        if ("MineImator".equalsIgnoreCase(type)) {
            String fileName = (String) args.get("file");
            String charId = (String) args.get("char");
            int frames = (int) args.get("frames");
            boolean cycle = (boolean) args.get("cycle");
            try {
                return new MineImatorAnimReader(animationFolder + "/" + fileName, charId, frames, cycle);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        if ("Legacy".equalsIgnoreCase(type)) {
            String fileName = (String) args.get("file");
            int frames = (int) args.get("frames");
            boolean cycle = (boolean) args.get("cycle");
            FileConfiguration animFc = YamlConfiguration.loadConfiguration(new File(animationFolder, fileName));
            return new PlayerDummiesAnimReader(animFc, frames, cycle);
        }
        throw new RuntimeException("Неизвестный тип AnimationReader");
    }
}
