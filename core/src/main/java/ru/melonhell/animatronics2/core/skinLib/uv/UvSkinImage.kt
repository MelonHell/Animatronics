package ru.melonhell.animatronics2.core.skinLib.uv

import ru.melonhell.skinlib.skinImage.SkinImage
import java.awt.image.BufferedImage

data class UvSkinImage(
    val skinImage: SkinImage,
    val uvConverterData: UvConverterData?
) : SkinImage {
    override val image: BufferedImage by lazy {
        if (uvConverterData != null)
            UvConverter.convert(skinImage.image, uvConverterData)
        else
            skinImage.image
    }
}