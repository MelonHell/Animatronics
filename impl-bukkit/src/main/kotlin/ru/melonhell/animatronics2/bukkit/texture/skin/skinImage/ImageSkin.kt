package ru.melonhell.animatronics2.bukkit.texture.skin.skinImage

import ru.melonhell.animatronics2.bukkit.utils.ImageUtils.rgbHash
import java.awt.image.BufferedImage

class ImageSkin(override val image: BufferedImage) : Skin {
    override fun hashCode(): Int = image.rgbHash().toInt()
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as ImageSkin

        if (image != other.image) return false

        return true
    }

}