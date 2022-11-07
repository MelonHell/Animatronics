package ru.melonhell.animatronics2.legacy.skins;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.legacy.ConfigManager;
import ru.melonhell.animatronics2.legacy.skins.uploaders.ISkinUploader;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Component
public class SkinGenerator {

    private final ISkinUploader skinUploader;
    private final ConfigManager configManager;
    private final DataConverter dataConverter;
    private final TextureGenerator textureGenerator;

    static List<String> generating = new ArrayList<>();

    public void generateSkinFromMinecraftUrl(String url, Runnable callback) {
        String skinFileName = dataConverter.minecraftUrlToName(url);
        try {
            BufferedImage sourceSkin = ImageIO.read(new URL(url));
            generateSkin(skinFileName, sourceSkin, callback, true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void generateSkinFromUrl(String url, String name, Runnable callback) {
        try {
            BufferedImage sourceSkin = ImageIO.read(new URL(url));
            generateSkin(name, sourceSkin, callback, false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void generateSkin(String skinFileName, BufferedImage sourceSkin, Runnable callback, boolean isMinecraftTexture) {
        if (generating.contains(skinFileName)) {
            Bukkit.getLogger().info("SKIN IS ALREADY GENERATING");
            return;
        }
        new Thread(() -> {
            String folder = isMinecraftTexture ? "skins-player" : "skins-custom";
            FileConfiguration fileConfiguration = configManager.get(folder, skinFileName);
            fileConfiguration.set("format", "1");
            if ((sourceSkin.getWidth() != sourceSkin.getHeight() * 2) && (sourceSkin.getWidth() != sourceSkin.getHeight())) {
                Bukkit.getLogger().info("INVALID SKIN SIZE");
                return;
            }
            if (isMinecraftTexture) {
                fileConfiguration.set("original", skinFileName);
            }

            long timeStarted = System.currentTimeMillis();
            generating.add(skinFileName);
            Bukkit.getLogger().info("SKIN UPLOAD STARTED");

            for (BodyPart bodyPart : new BodyPart[]{BodyPart.BODY, BodyPart.LEFT_LEG, BodyPart.RIGHT_LEG, BodyPart.LEFT_ARM, BodyPart.RIGHT_ARM}) {
                generateBodyPart(sourceSkin, bodyPart, fileConfiguration);
            }

            configManager.save(folder, skinFileName, fileConfiguration);
            generating.remove(skinFileName);
            Bukkit.getLogger().info("SKIN UPLOADED IN " + (System.currentTimeMillis() - timeStarted) + " ms");
            callback.run();
        }).start();
    }

    private void generateBodyPart(BufferedImage sourceSkin, BodyPart bodyPart, FileConfiguration fileConfiguration) {
        for (int w = 0; w < bodyPart.getWidth(); w++) {
            for (int h = 0; h < bodyPart.getHeight(); h++) {
                for (int d = 0; d < bodyPart.getDepth(); d++) {
                    BodyPartTextureMap bodyPartTextureMap = new BodyPartTextureMap(bodyPart, w, h, d);
                    BufferedImage image = textureGenerator.generateSkinPart(sourceSkin, bodyPartTextureMap);
                    String path = bodyPart.getCamelName() + "." + w + "." + h + "." + d;
                    String partTextureName = dataConverter.minecraftUrlToName(dataConverter.textureToUrl(skinUploader.upload(image).getValue()));
                    Bukkit.getLogger().info("Uploaded " + path);
                    fileConfiguration.set(path, partTextureName);
                }
            }
        }
    }
}
