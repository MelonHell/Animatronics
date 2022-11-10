package ru.melonhell.animatronics2.texture.skin.skinImage

import ru.melonhell.animatronics2.utils.rgbHash
import java.awt.image.BufferedImage

class DefaultSkinImage(override val image: BufferedImage) : SkinImage {
    override fun hashCode(): Int = image.rgbHash().toInt()
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as DefaultSkinImage

        if (image != other.image) return false

        return true
    }

}