package ru.melonhell.animatronics2.bukkit.texture.skin.skinImage

import java.awt.image.BufferedImage
import java.net.URL
import javax.imageio.ImageIO

class UrlSkin(override val url: String) : SkinWithUrl {
    override val image: BufferedImage by lazy { ImageIO.read(URL(url)) }
    override val isMinecraftUrl get() = url.startsWith("http://textures.minecraft.net/texture/")

    override fun hashCode(): Int = url.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as UrlSkin

        if (url != other.url) return false

        return true
    }
}