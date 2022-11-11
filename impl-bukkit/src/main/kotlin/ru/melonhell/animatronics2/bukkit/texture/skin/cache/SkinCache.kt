package ru.melonhell.animatronics2.bukkit.texture.skin.cache

import ru.melonhell.animatronics2.bukkit.texture.skin.SkinData
import ru.melonhell.animatronics2.bukkit.utils.ImageUtils.rgbHash
import java.awt.image.BufferedImage

abstract class SkinCache {

    abstract fun getSkinData(imageHash: Long): SkinData?
    abstract fun putSkinData(imageHash: Long, skinData: SkinData?)

    fun getSkinData(skinImage: BufferedImage): SkinData? {
        return getSkinData(skinImage.rgbHash())
    }

    fun putSkinData(skinImage: BufferedImage, skinData: SkinData?) {
        putSkinData(skinImage.rgbHash(), skinData)
    }

    operator fun get(skinImage: BufferedImage): SkinData? = getSkinData(skinImage)
    operator fun get(imageHash: Long): SkinData? = getSkinData(imageHash)
    operator fun set(skinImage: BufferedImage, skinData: SkinData?) = putSkinData(skinImage, skinData)
    operator fun set(imageHash: Long, skinData: SkinData?) = putSkinData(imageHash, skinData)
}