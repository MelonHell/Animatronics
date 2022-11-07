package ru.melonhell.animatronics2.legacy.skins

import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.legacy.legacy.ConfigManager
import ru.melonhell.animatronics2.legacy.models.player.PlayerModel
import ru.melonhell.animatronics2.legacy.utils.SkinUtils
import java.util.*

@Component
class SkinLoader    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (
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

    fun loadSkin(playerModel: PlayerModel, player: Player?, defaultSkin: String?) {
        val texture: String? = SkinUtils.getSkin(player)
        var skinName: String? = "steve" // Steve skin
        if (texture != null) skinName = dataConverter.minecraftUrlToName(dataConverter.textureToUrl(texture))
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
        if (fileConfiguration!!["body"] == null) fileConfiguration = configManager["skins-custom", name]
        if (fileConfiguration!!["body"] == null) fileConfiguration = configManager["skins-player", defaultSkin]
        if (fileConfiguration!!["body"] == null) fileConfiguration = configManager["skins-custom", defaultSkin]
        if (fileConfiguration!!["body"] == null) return
        var version = fileConfiguration.getString("version")
        if (version == null) version = "legacy"
        if (version == "eduheads") configManager.delete("skins-player", name)
        //head
        var original = fileConfiguration.getString("original")
        if (customHead != null) original = customHead
        if (original != null) playerModel.head.setTexture(dataConverter.nameToTexture(original)) else {
            val head = fileConfiguration.getString("head")
            if (head != null) playerModel.head.setTexture(dataConverter.nameToTexture(head))
        }
        //body
        for (w in 0..1) {
            for (h in 0..2) {
                val texture = fileConfiguration.getString(String.format("body.%d.%d.%d", w, h, 0))!!
                //dummy.getBody().miniSkulls[w][h][0].setTexture(DataConverter.nameToTexture(texture, version));
                playerModel.body.setMiniSkullTexture(w, h, dataConverter.nameToTexture(texture))
            }
        }
        //leftLeg
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", 0, h, 0))!!
            playerModel.lLeg.setMiniSkullTexture(h, dataConverter.nameToTexture(texture))
        }
        //rightLeg
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", 0, h, 0))!!
            playerModel.rLeg.setMiniSkullTexture(h, dataConverter.nameToTexture(texture))
        }
        //leftArm
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", 0, h, 0))!!
            playerModel.lArm.setMiniSkullTexture(h, dataConverter.nameToTexture(texture))
        }
        //rightArm
        for (h in 0..2) {
            val texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", 0, h, 0))!!
            playerModel.rArm.setMiniSkullTexture(h, dataConverter.nameToTexture(texture))
        }
    }
}