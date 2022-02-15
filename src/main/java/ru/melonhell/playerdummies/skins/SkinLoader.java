package ru.melonhell.playerdummies.skins;

import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.playerdummies.dummy.Dummy;
import ru.melonhell.playerdummies.legacy.wbjhlib.ConfigManager;
import ru.melonhell.playerdummies.legacy.wbjhlib.SkinUtils;

@RequiredArgsConstructor
@Component
public class SkinLoader {

    private final ConfigManager configManager;
    private final SkinGenerator skinGenerator;
    private final DataConverter dataConverter;

    public boolean hasSkin(String name) {

        return configManager.has("skins-player", name.toLowerCase()) || configManager.has("skins-custom", name.toLowerCase());
    }

    public void loadSkin(Dummy dummy, Player player) {
        loadSkin(dummy, player, "steve");
    }

    public void loadSkin(Dummy dummy, Player player, String defaultSkin) {
        String texture = SkinUtils.getSkin(player);
        String skinName = "steve"; // Steve skin
        if (texture != null) skinName = dataConverter.minecraftUrlToName(dataConverter.textureToUrl(texture));

        if (hasSkin(skinName)) {
            loadSkin(dummy, skinName);
        } else {
            String finalSkinName = skinName;
            if (texture != null)
                skinGenerator.generateSkinFromMinecraftUrl(dataConverter.textureToUrl(texture), () -> loadSkin(dummy, finalSkinName));
            loadSkin(dummy, defaultSkin, skinName, defaultSkin);
        }
    }

    public void loadSkin(Dummy dummy, String name) {
        loadSkin(dummy, name, null, "steve");
    }

    public void loadSkin(Dummy dummy, String name, String customHead, String defaultSkin) {
        FileConfiguration fileConfiguration = configManager.get("skins-player", name);
        if (fileConfiguration.get("body") == null) fileConfiguration = configManager.get("skins-custom", name);
        if (fileConfiguration.get("body") == null) fileConfiguration = configManager.get("skins-player", defaultSkin);
        if (fileConfiguration.get("body") == null) fileConfiguration = configManager.get("skins-custom", defaultSkin);
        if (fileConfiguration.get("body") == null) return;
        String version = fileConfiguration.getString("version");
        if (version == null) version = "legacy";
        if (version.equals("eduheads")) configManager.delete("skins-player", name);

        //head
        String original = fileConfiguration.getString("original");
        if (customHead != null) original = customHead;
        if (original != null) dummy.getHead().setTexture(dataConverter.nameToTexture(original));
        else {
            String head = fileConfiguration.getString("head");
            if (head != null) dummy.getHead().setTexture(dataConverter.nameToTexture(head));
        }
        //body
        for (int w = 0; w < 2; w++) {
            for (int h = 0; h < 3; h++) {
                String texture = fileConfiguration.getString(String.format("body.%d.%d.%d", w, h, 0));
                //dummy.getBody().miniSkulls[w][h][0].setTexture(DataConverter.nameToTexture(texture, version));
                dummy.getBody().setMiniSkullTexture(w, h, dataConverter.nameToTexture(texture));
            }
        }
        //leftLeg
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", 0, h, 0));
            dummy.getLLeg().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //rightLeg
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", 0, h, 0));
            dummy.getRLeg().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //leftArm
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", 0, h, 0));
            dummy.getLArm().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //rightArm
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", 0, h, 0));
            dummy.getRArm().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
    }
}
