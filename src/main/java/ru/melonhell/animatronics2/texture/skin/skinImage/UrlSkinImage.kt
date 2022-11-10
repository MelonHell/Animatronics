package ru.melonhell.animatronics2.texture.skin.skinImage

import java.awt.image.BufferedImage
import java.net.URL
import javax.imageio.ImageIO

class UrlSkinImage(private val url: String) : SkinImage {
    override val image: BufferedImage
        get() = ImageIO.read(URL(url))
}