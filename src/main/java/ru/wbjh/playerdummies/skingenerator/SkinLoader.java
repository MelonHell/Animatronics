package ru.wbjh.playerdummies.skingenerator;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import ru.wbjh.library.utils.SkinUtils;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import static ru.wbjh.playerdummies.Main.configManager;

public class SkinLoader {

	public static boolean hasSkin(String name) {
		return configManager.has("skins-player", name.toLowerCase());
	}

	public static void loadSkin(Dummy dummy, Player player) {
		loadSkin(dummy, player, "steve");
	}

	public static void loadSkin(Dummy dummy, Player player, String defaultSkin) {
		String texture = SkinUtils.getSkin(player);
		if (texture == null) return;
		String skinName = DataConverter.minecraftUrlToName(DataConverter.textureToUrl(texture));

		if (hasSkin(skinName)) {
			loadSkin(dummy, skinName);
		} else {
			SkinGenerator.generateSkinFromMinecraftUrl(DataConverter.textureToUrl(texture), () -> {
				loadSkin(dummy, skinName);
			});
			loadSkin(dummy, defaultSkin, skinName);
		}
	}

	public static void loadSkin(Dummy dummy, String name) {
		loadSkin(dummy, name, null);
	}

	public static void loadSkin(Dummy dummy, String name, String customHead) {
		FileConfiguration fileConfiguration = Main.configManager.get("skins-player", name);
		if (fileConfiguration.get("body") == null) fileConfiguration = Main.configManager.get("skins-custom", name);
		if (fileConfiguration.get("body") == null) return;
		String version = fileConfiguration.getString("version");
		if (version == null) version = "legacy";

		//head
		String original = fileConfiguration.getString("original");
		if (customHead != null) original = customHead;
		if (original != null) dummy.getHead().setTexture(DataConverter.nameToTexture(original, "legacy"));
		else {
			String head = fileConfiguration.getString("head");
			if (head != null) dummy.getHead().setTexture(DataConverter.nameToTexture(head, version));
		}
		//body
		for (int w = 0; w < 2; w++) {
			for (int h = 0; h < 3; h++) {
				String texture = fileConfiguration.getString(String.format("body.%d.%d.%d", w, h, 0));
				//dummy.getBody().miniSkulls[w][h][0].setTexture(DataConverter.nameToTexture(texture, version));
				dummy.getBody().setMiniSkullTexture(w, h, DataConverter.nameToTexture(texture, version));
			}
		}
		//leftLeg
		for (int h = 0; h < 3; h++) {
			String texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", 0, h, 0));
			dummy.getLLeg().setMiniSkullTexture(h, DataConverter.nameToTexture(texture, version));
		}
		//rightLeg
		for (int h = 0; h < 3; h++) {
			String texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", 0, h, 0));
			dummy.getRLeg().setMiniSkullTexture(h, DataConverter.nameToTexture(texture, version));
		}
		//leftArm
		for (int h = 0; h < 3; h++) {
			String texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", 0, h, 0));
			dummy.getLArm().setMiniSkullTexture(h, DataConverter.nameToTexture(texture, version));
		}
		//rightArm
		for (int h = 0; h < 3; h++) {
			String texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", 0, h, 0));
			dummy.getRArm().setMiniSkullTexture(h, DataConverter.nameToTexture(texture, version));
		}
	}
}
