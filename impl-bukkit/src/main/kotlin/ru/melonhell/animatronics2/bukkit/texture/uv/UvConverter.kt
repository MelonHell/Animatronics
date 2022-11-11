package ru.melonhell.animatronics2.bukkit.texture.uv

import java.awt.image.BufferedImage

interface UvConverter {
    fun convert(source: BufferedImage, data: UvConverterData): BufferedImage
}
