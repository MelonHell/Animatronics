package ru.melonhell.animatronics2.texture.skin.skinImage

import java.awt.image.BufferedImage
import java.net.URL
import javax.imageio.ImageIO

class UrlSkinImage(val url: String) : SkinImage {
    override val image: BufferedImage by lazy { ImageIO.read(URL(url)) }

    override fun hashCode(): Int = url.hashCode()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as UrlSkinImage

        if (url != other.url) return false

        return true
    }
}