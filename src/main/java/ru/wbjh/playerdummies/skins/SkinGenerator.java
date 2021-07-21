package ru.wbjh.playerdummies.skins;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.skins.uploaders.ISkinUploader;
import ru.wbjh.playerdummies.skins.uploaders.MineskinUploader;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class SkinGenerator {

	static final ISkinUploader skinUploader = new MineskinUploader();

	public static void generateSkinFromMinecraftUrl(String url, Runnable callback) {
		if (!url.startsWith("http://textures.minecraft.net/texture/")) return;
		String skinFileName = DataConverter.minecraftUrlToName(url);
		try {
			BufferedImage sourceSkin = ImageIO.read(new URL(url));
			generateSkin(skinFileName, sourceSkin, callback, true);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void generateSkinFromUrl(String url, String name, Runnable callback) {
		try {
			BufferedImage sourceSkin = ImageIO.read(new URL(url));
			generateSkin(name, sourceSkin, callback, false);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static void generateSkin(String skinFileName, BufferedImage sourceSkin, Runnable callback, boolean isMinecraftTexture) {
		new Thread( ()-> {
			FileConfiguration fileConfiguration = Main.configManager.get("skins-player", skinFileName);
			fileConfiguration.set("format", "1");
			if ((sourceSkin.getWidth() != sourceSkin.getHeight() * 2) && (sourceSkin.getWidth() != sourceSkin.getHeight())) {
				Bukkit.getLogger().info("INVALID SKIN SIZE");
				return;
			}
			if (isMinecraftTexture) {
				fileConfiguration.set("source", skinFileName);
			}

			long timeStarted = System.currentTimeMillis();
            Bukkit.getLogger().info("SKIN UPLOAD STARTED");

			for (BodyPart bodyPart : BodyPart.values()) {
				generateBodyPart(sourceSkin, bodyPart, fileConfiguration);
			}

            callback.run();
            Bukkit.getLogger().info("SKIN UPLOADED IN " + (System.currentTimeMillis() - timeStarted) + " ms");
		});
	}

	private static void generateBodyPart(BufferedImage sourceSkin, BodyPart bodyPart, FileConfiguration fileConfiguration) {
		for (int w = 0; w < bodyPart.getWidth(); w++) {
			for (int h = 0; h < bodyPart.getHeight(); h++) {
				for (int d = 0; d < bodyPart.getDepth(); d++) {
					BodyPartTextureMap bodyPartTextureMap = new BodyPartTextureMap(bodyPart, w, h, d);
					BufferedImage image = TextureGenerator.generateSkinPart(sourceSkin, bodyPartTextureMap);
					String path = bodyPart.getCamelName() + "." + w + "." + h + "." + d;
					String partTextureName = DataConverter.minecraftUrlToName(skinUploader.upload(image).getValue());
					fileConfiguration.set(path, partTextureName);
				}
			}
		}
	}
}
