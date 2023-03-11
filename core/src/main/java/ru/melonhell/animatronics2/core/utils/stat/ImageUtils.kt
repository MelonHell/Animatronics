package ru.melonhell.animatronics2.core.utils.stat

import java.awt.RenderingHints
import java.awt.image.BufferedImage

object ImageUtils {
    @JvmStatic
    fun BufferedImage.rgbHash(): Long {
        var hash = 1L
        for (w in 0 until width) {
            for (h in 0 until height) {
                hash = 31 * hash + getRGB(w, h)
            }
        }
        return hash
    }

    @JvmStatic
    fun BufferedImage.resize(width: Int?, height: Int?): BufferedImage {
        if (width == null && height == null) throw RuntimeException("Чел, и куда ты ресайзить собрался?")
        val newWidth = width ?: (this.width * height!! / this.height)
        val newHeight = height ?: (this.height * width!! / this.width)

        // Если не надо ресайзить, ретурним как есть
        if (this.width == newWidth && this.height == newHeight) return this

        val resized = BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_ARGB)
        val resizedGraphics = resized.createGraphics()
        // если сжимаем, то билинейная, если растягиваем, то по пикселям
        if (this.width >= newWidth && this.height >= newHeight) {
            resizedGraphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            )
        } else {
            resizedGraphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
            )
        }
        resizedGraphics.drawImage(this, 0, 0, newWidth, newHeight, 0, 0, this.width, this.height, null)
        resizedGraphics.dispose()
        return resized
    }
}

