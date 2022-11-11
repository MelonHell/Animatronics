package ru.melonhell.animatronics2.bukkit.texture.skin.skinImage

import ru.melonhell.animatronics2.bukkit.texture.skin.SkinData
import java.awt.image.BufferedImage
import java.net.URL
import javax.imageio.ImageIO

class ProfileSkin(val skinData: SkinData) : SkinWithUrl {
    override val isMinecraftUrl = true
    override val url get() = skinData.skinUrl
    override val image: BufferedImage by lazy { ImageIO.read(URL(url)) }

    override fun hashCode(): Int = skinData.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as ProfileSkin

        if (skinData != other.skinData) return false

        return true
    }
}