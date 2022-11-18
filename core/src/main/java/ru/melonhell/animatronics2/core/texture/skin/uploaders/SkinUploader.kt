package ru.melonhell.animatronics2.core.texture.skin.uploaders

import ru.melonhell.animatronics2.core.texture.skin.SkinData
import java.awt.image.BufferedImage

interface SkinUploader {
    suspend fun upload(img: BufferedImage): SkinData
}
