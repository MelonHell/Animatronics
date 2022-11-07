package ru.melonhell.animatronics2.legacy.skins;

import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.animation.member.BotAnimationMember;
import ru.melonhell.animatronics2.legacy.animation.member.IHumanAnimationMember;
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics2.legacy.legacy.ConfigManager;
import ru.melonhell.animatronics2.legacy.models.player.PlayerModel;
import ru.melonhell.animatronics2.legacy.utils.SkinUtils;

@RequiredArgsConstructor
@Component
public class SkinLoader {

    private final ConfigManager configManager;
    private final SkinGenerator skinGenerator;
    private final DataConverter dataConverter;

    public boolean hasSkin(String name) {

        return configManager.has("skins-player", name.toLowerCase()) || configManager.has("skins-custom", name.toLowerCase());
    }

    public void loadSkin(PlayerModel playerModel, IHumanAnimationMember animationMember) {
        if (animationMember instanceof PlayerAnimationMember) {
            PlayerAnimationMember playerAnimationMember = (PlayerAnimationMember) animationMember;
            loadSkin(playerModel, playerAnimationMember.getPlayer(), playerAnimationMember.getAlternativeSkinName());
        }
        if (animationMember instanceof BotAnimationMember) {
            BotAnimationMember botAnimationMember = (BotAnimationMember) animationMember;
            loadSkin(playerModel, botAnimationMember.getSkinName());
        }
    }

    public void loadSkin(PlayerModel playerModel, Player player, String defaultSkin) {
        String texture = SkinUtils.getSkin(player);
        String skinName = "steve"; // Steve skin
        if (texture != null) skinName = dataConverter.minecraftUrlToName(dataConverter.textureToUrl(texture));

        if (hasSkin(skinName)) {
            loadSkin(playerModel, skinName);
        } else {
            String finalSkinName = skinName;
            if (texture != null)
                skinGenerator.generateSkinFromMinecraftUrl(dataConverter.textureToUrl(texture), () -> loadSkin(playerModel, finalSkinName));
            loadSkin(playerModel, defaultSkin, skinName, defaultSkin);
        }
    }

    public void loadSkin(PlayerModel playerModel, String name) {
        loadSkin(playerModel, name, null, "steve");
    }

    public void loadSkin(PlayerModel playerModel, String name, String customHead, String defaultSkin) {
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
        if (original != null) playerModel.getHead().setTexture(dataConverter.nameToTexture(original));
        else {
            String head = fileConfiguration.getString("head");
            if (head != null) playerModel.getHead().setTexture(dataConverter.nameToTexture(head));
        }
        //body
        for (int w = 0; w < 2; w++) {
            for (int h = 0; h < 3; h++) {
                String texture = fileConfiguration.getString(String.format("body.%d.%d.%d", w, h, 0));
                //dummy.getBody().miniSkulls[w][h][0].setTexture(DataConverter.nameToTexture(texture, version));
                playerModel.getBody().setMiniSkullTexture(w, h, dataConverter.nameToTexture(texture));
            }
        }
        //leftLeg
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", 0, h, 0));
            playerModel.getLLeg().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //rightLeg
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", 0, h, 0));
            playerModel.getRLeg().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //leftArm
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", 0, h, 0));
            playerModel.getLArm().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
        //rightArm
        for (int h = 0; h < 3; h++) {
            String texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", 0, h, 0));
            playerModel.getRArm().setMiniSkullTexture(h, dataConverter.nameToTexture(texture));
        }
    }
}
