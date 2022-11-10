package ru.melonhell.animatronics2.texture.skin.cache

import ru.melonhell.animatronics2.texture.skin.SkinData
import java.awt.image.BufferedImage

abstract class SkinCache {

    abstract fun getSkinData(imageHash: Long): SkinData?
    abstract fun putSkinData(imageHash: Long, skinData: SkinData?)

    fun getSkinData(skinImage: BufferedImage): SkinData? {
        return getSkinData(hash(skinImage))
    }

    fun putSkinData(skinImage: BufferedImage, skinData: SkinData?) {
        putSkinData(hash(skinImage), skinData)
    }

    operator fun get(skinImage: BufferedImage): SkinData? = getSkinData(skinImage)
    operator fun get(imageHash: Long): SkinData? = getSkinData(imageHash)
    operator fun set(skinImage: BufferedImage, skinData: SkinData?) = putSkinData(skinImage, skinData)
    operator fun set(imageHash: Long, skinData: SkinData?) = putSkinData(imageHash, skinData)

    companion object {
        @JvmStatic
        fun hash(bufferedImage: BufferedImage): Long {
            var hash = 1L
            for (w in 0 until bufferedImage.width) {
                for (h in 0 until bufferedImage.height) {
                    hash = 31 * hash + bufferedImage.getRGB(w, h)
                }
            }
            return hash
        }
    }
}