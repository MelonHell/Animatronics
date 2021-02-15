package ru.wbjh.playerdummies.skingenerator;


import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.eduheadsapi.Upload;
import ru.wbjh.playerdummies.Main;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class SkinGenerator {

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
		new Thread(() -> {
			FileConfiguration fileConfiguration = Main.configManager.get("skins-player", skinFileName);
			fileConfiguration.set("version", "eduheads");
			List<BufferedImage> bufferedImageList = new ArrayList<>();

			if ((sourceSkin.getWidth() != sourceSkin.getHeight()*2) && (sourceSkin.getWidth() != sourceSkin.getHeight())) {
				Bukkit.getLogger().info("INVALID SKIN SIZE");
				return;
			}

			if (isMinecraftTexture) {
				fileConfiguration.set("original", skinFileName);
			}
			else {
				BufferedImage headSkin = new BufferedImage(sourceSkin.getWidth(), sourceSkin.getWidth(), BufferedImage.TYPE_INT_ARGB);
				headSkin.getGraphics().drawImage(sourceSkin, 0, 0, null);
				bufferedImageList.add(headSkin);
				String partTextureName = Upload.getName(headSkin);
				fileConfiguration.set("head", partTextureName);
			}

			for (BodyPart bodyPart : new BodyPart[]{BodyPart.BODY, BodyPart.LEFT_LEG, BodyPart.RIGHT_LEG, BodyPart.LEFT_ARM, BodyPart.RIGHT_ARM}) {
				generateBodyPart(sourceSkin, bodyPart, bufferedImageList, fileConfiguration);
			}

			long timeStarted = System.currentTimeMillis();

			Upload upload = new Upload(bufferedImageList.toArray(new BufferedImage[0]));
			upload.setOnSuccess(() -> {
				Main.configManager.save("skins-player", skinFileName, fileConfiguration);
				callback.run();
				Bukkit.getLogger().info("SKIN UPLOADED IN " + (System.currentTimeMillis() - timeStarted) + " ms");
			});
			upload.setOnError(() -> {
				Bukkit.getLogger().warning("SKIN UPLOAD ERROR. SKIN NAME: " + skinFileName);
			});
			Bukkit.getLogger().info("SKIN UPLOAD STARTED");
			upload.run();
		}).start();
	}

	private static void generateBodyPart(BufferedImage sourceSkin, BodyPart bodyPart, List<BufferedImage> bufferedImageList, FileConfiguration fileConfiguration) {
		for (int w = 0; w < bodyPart.getWidth(); w++) {
			for (int h = 0; h < bodyPart.getHeight(); h++) {
				for (int d = 0; d < bodyPart.getDepth(); d++) {
					BodyPartTextureMap bodyPartTextureMap = new BodyPartTextureMap(bodyPart, w, h, d);
					BufferedImage image = TextureGenerator.generateSkinPart(sourceSkin, bodyPartTextureMap);
					String path = bodyPart.getCamelName() + "." + w + "." + h + "." + d;
					String partTextureName = Upload.getName(image);
					bufferedImageList.add(image);
					fileConfiguration.set(path, partTextureName);
				}
			}
		}
	}
}
