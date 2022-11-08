package ru.melonhell.animatronics2.texture.uv

import org.springframework.stereotype.Component
import java.awt.RenderingHints
import java.awt.geom.AffineTransform
import java.awt.image.AffineTransformOp
import java.awt.image.BufferedImage
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

@Component
class UvConverterImpl : UvConverter {
    override fun convert(source: BufferedImage, data: UvConverterData): BufferedImage {
        val result = BufferedImage(data.resultSizeX, data.resultSizeY, BufferedImage.TYPE_INT_ARGB)
        var scaledSrc = source
        if (source.width != data.sourceSizeX || source.height != data.sourceSizeY) {
            scaledSrc = BufferedImage(data.sourceSizeX, data.sourceSizeY, BufferedImage.TYPE_INT_ARGB)
            val scaledSrcGraphics = scaledSrc.createGraphics()
            if (source.width > data.sourceSizeX) {
                scaledSrcGraphics.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR
                )
            } else {
                scaledSrcGraphics.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
                )
            }
            scaledSrcGraphics.drawImage(
                source,
                0,
                0,
                data.sourceSizeX,
                data.sourceSizeY,
                0,
                0,
                source.width,
                source.height,
                null
            )
            scaledSrcGraphics.dispose()
        }
        val resultGraphics = result.createGraphics()
        resultGraphics.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        )

        for (action in data.actions) {
            var subimage = scaledSrc.getSubimage(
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

}