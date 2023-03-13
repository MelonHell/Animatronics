package ru.melonhell.animatronics.core.skinLib.uv

import java.awt.RenderingHints
import java.awt.geom.AffineTransform
import java.awt.image.AffineTransformOp
import java.awt.image.BufferedImage
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

object UvConverter {
    fun convert(source: BufferedImage, data: UvConverterData): BufferedImage {
        var normalizedSrc = source

        if (data.normalizePlayerSkin) normalizedSrc = SkinNormalizer.normalizeSkin(normalizedSrc)

        val result = BufferedImage(data.resultSizeX, data.resultSizeY, BufferedImage.TYPE_INT_ARGB)
        normalizedSrc = normalizedSrc.resize(data.sourceSizeX, data.sourceSizeY)

        val resultGraphics = result.createGraphics()
        resultGraphics.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        )

        for (action in data.actions) {
            var subimage = normalizedSrc.getSubimage(
                action.srcMinX,
                action.srcMinY,
                action.srcMaxX - action.srcMinX,
                action.srcMaxY - action.srcMinY
            )


            if (action.rotate != 0.0) subimage = rotate(subimage, action.rotate)
            if (action.mirror != UvConverterAction.Mirror.NONE) {
                val mirrored = BufferedImage(subimage.width, subimage.height, BufferedImage.TYPE_INT_ARGB)
                val mirrorGraphics = mirrored.createGraphics()
                mirrorGraphics.drawImage(
                    subimage,
                    if (action.mirror == UvConverterAction.Mirror.HORIZONTAL) subimage.width else 0,
                    if (action.mirror == UvConverterAction.Mirror.VERTICAL) subimage.height else 0,
                    if (action.mirror == UvConverterAction.Mirror.HORIZONTAL) 0 else subimage.width,
                    if (action.mirror == UvConverterAction.Mirror.VERTICAL) 0 else subimage.height,
                    0,
                    0,
                    subimage.width,
                    subimage.height,
                    null
                )
                subimage = mirrored
            }


            resultGraphics.drawImage(
                subimage,
                action.resMinX,
                action.resMinY,
                action.resMaxX,
                action.resMaxY,
                0,
                0,
                subimage.width,
                subimage.height,
                null
            )
        }
        resultGraphics.dispose()
        return result
    }

    private fun rotate(image: BufferedImage, rotate: Double): BufferedImage {
        val rads = Math.toRadians(rotate)
        val sin = abs(sin(rads))
        val cos = abs(cos(rads))

        val w = floor(image.width * cos + image.height * sin).toInt()
        val h = floor(image.height * cos + image.width * sin).toInt()
        val rotatedImage = BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB)
        val at = AffineTransform()
        at.translate((w / 2).toDouble(), (h / 2).toDouble())
        at.rotate(rads, 0.0, 0.0)
        at.translate((-image.width / 2).toDouble(), (-image.height / 2).toDouble())
        val rotateOp = AffineTransformOp(at, AffineTransformOp.TYPE_BILINEAR)
        rotateOp.filter(image, rotatedImage)
        return rotatedImage
    }

    private fun BufferedImage.resize(width: Int?, height: Int?): BufferedImage {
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