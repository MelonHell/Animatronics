package ru.melonhell.animatronics2.skins

import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.legacy.ConfigManager
import ru.melonhell.animatronics2.models.player.PlayerModel
import ru.melonhell.animatronics2.models.player.parts.Head
import ru.melonhell.animatronics2.models.player.parts.MiniSkullsPart
import ru.melonhell.animatronics2.utils.SkinUtils
import java.util.*

@Component
class SkinLoader(
    private val configManager: ConfigManager,
    private val skinGenerator: SkinGenerator,
    private val dataConverter: DataConverter
) {
    fun hasSkin(name: String?): Boolean {
        return configManager.has(
            "skins-player",
            name!!.lowercase(Locale.getDefault())
        ) || configManager.has("skins-custom", name.lowercase(Locale.getDefault()))
    }

    fun loadSkin(playerModel: PlayerModel, animationMember: IHumanAnimationMember?) {
        if (animationMember is PlayerAnimationMember) {
            loadSkin(playerModel, animationMember.player, animationMember.alternativeSkinName)
        }
        if (animationMember is BotAnimationMember) {
            loadSkin(playerModel, animationMember.name)
        }
    }

    fun loadSkin(playerModel: PlayerModel, player: Player, defaultSkin: String?) {
        val texture: String? = SkinUtils.getSkin(player)
        var skinName: String? = "steve" // Steve skin
        if (texture != null) {
            val skinUrl = dataConverter.textureToUrl(texture)
            playerModel.setSkin(skinUrl)
            skinName = dataConverter.minecraftUrlToName(skinUrl)
        }
        if (hasSkin(skinName)) {
            loadSkin(playerModel, skinName)
        } else {
            val finalSkinName = skinName
            if (texture != null) skinGenerator.generateSkinFromMinecraftUrl(dataConverter.textureToUrl(texture)) {
                loadSkin(
                    playerModel,
                    finalSkinName
                )
            }
            loadSkin(playerModel, defaultSkin, skinName, defaultSkin)
        }
    }

    @JvmOverloads
    fun loadSkin(playerModel: PlayerModel, name: String?, customHead: String? = null, defaultSkin: String? = "steve") {
        var fileConfiguration = configManager["skins-player", name]
        if (fileConfiguration["body"] == null) fileConfiguration = configManager["skins-custom", name]
        if (fileConfiguration["body"] == null) fileConfiguration = configManager["skins-player", defaultSkin]
        if (fileConfiguration["body"] == null) fileConfiguration = configManager["skins-custom", defaultSkin]
        if (fileConfiguration["body"] == null) return
        var version = fileConfiguration.getString("version")
        if (version == null) version = "legacy"
        if (version == "eduheads") configManager.delete("skins-player", name)
        //head
        var original = fileConfiguration.getString("original")
        if (customHead != null) original = customHead
        if (original != null) (playerModel.getPart("head") as Head).setTexture(dataConverter.nameToTexture(original)) else {
            val head = fileConfiguration.getString("head")
            if (head != null) (playerModel.getPart("head") as Head).setTexture(dataConverter.nameToTexture(head))
        }
        //body
        for (w in 0..1) {
            for (h in 0..2) {
                val texture = fileConfiguration.getString(String.format("body.%d.%d.%d", w, h, 0))!!
                //dummy.getBody().miniSkulls[w][h][0].setTexture(DataConverter.nameToTexture(texture, version));
                (playerModel.getPart("bodyBottom") as MiniSkullsPart).setMiniSkullTexture(
                    w,
                    h,
                    0,
                    dataConverter.nameToTexture(texture)
                )
                (playerModel.getPart("bodyTop") as MiniSkullsPart).setMiniSkullTexture(
                    w,
                    h - 1,
                    0,
                    dataConverter.nameToTexture(texture)
                )
            }
        }
        //leftLeg
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", 0, h, 0))!!
            (playerModel.getPart("leftLegBottom") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h,
                0,
                dataConverter.nameToTexture(texture)
            )
            (playerModel.getPart("leftLegTop") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h - 1,
                0,
                dataConverter.nameToTexture(texture)
            )
        }
        //rightLeg
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", 0, h, 0))!!
            (playerModel.getPart("rightLegBottom") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h,
                0,
                dataConverter.nameToTexture(texture)
            )
            (playerModel.getPart("rightLegTop") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h - 1,
                0,
                dataConverter.nameToTexture(texture)
            )
        }
        //leftArm
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", 0, h, 0))!!
//            (playerModel.getPart("leftArmBottom") as MiniSkullsPart).setMiniSkullTexture(
//                0,
//                h,
//                0,
//                dataConverter.nameToTexture(texture)
//            )
            (playerModel.getPart("leftArmTop") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h - 1,
                0,
                dataConverter.nameToTexture(texture)
            )
        }
        //rightArm
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", 0, h, 0))!!
            (playerModel.getPart("rightArmBottom") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h,
                0,
                dataConverter.nameToTexture(texture)
            )
            (playerModel.getPart("rightArmTop") as MiniSkullsPart).setMiniSkullTexture(
                0,
                h - 1,
                0,
                dataConverter.nameToTexture(texture)
            )
        }
    }
}