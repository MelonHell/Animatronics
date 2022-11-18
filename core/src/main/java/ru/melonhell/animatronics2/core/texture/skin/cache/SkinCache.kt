package ru.melonhell.animatronics2.core.texture.skin.cache

import ru.melonhell.animatronics2.core.texture.skin.SkinData
import ru.melonhell.animatronics2.core.utils.ImageUtils.rgbHash
import java.awt.image.BufferedImage

abstract class SkinCache {

    abstract suspend fun getSkinData(imageHash: Long): SkinData?
    abstract suspend fun putSkinData(imageHash: Long, skinData: SkinData?)

    suspend fun getSkinData(skinImage: BufferedImage): SkinData? {
        return getSkinData(skinImage.rgbHash())
    }

    suspend fun putSkinData(skinImage: BufferedImage, skinData: SkinData?) {
        putSkinData(skinImage.rgbHash(), skinData)
    }
}