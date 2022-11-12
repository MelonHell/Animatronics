package ru.melonhell.animatronics2.core.texture.uv

import java.awt.Color
import java.awt.geom.AffineTransform
import java.awt.image.AffineTransformOp
import java.awt.image.BufferedImage


object SkinNormalizer {

    fun normalizeSkin(sourceSkin: BufferedImage): BufferedImage {
        var newSkin = sourceSkin
        if (sourceSkin.width == sourceSkin.height * 2) newSkin = old32ToNew64(sourceSkin)
        if (isAlex(newSkin)) newSkin = alexToSteve(newSkin)
        return newSkin
    }

    private fun isAlex(sourceSkin: BufferedImage): Boolean {
        val scale = sourceSkin.width / 64
        val c = Color(sourceSkin.getRGB(54 * scale, 20 * scale), true)
        return c.alpha == 0
    }

    private fun alexToSteve(sourceSkin: BufferedImage): BufferedImage {
        val scale = sourceSkin.width / 64
        val newSkin = BufferedImage(sourceSkin.width, sourceSkin.height, BufferedImage.TYPE_INT_ARGB)
        val g = newSkin.graphics
        g.drawImage(sourceSkin, 0, 0, null)
        g.drawImage(transformArm(sourceSkin, 40, 16, scale), 40 * scale, 16 * scale, null)
        g.drawImage(transformArm(sourceSkin, 40, 32, scale), 40 * scale, 32 * scale, null)
        g.drawImage(transformArm(sourceSkin, 32, 48, scale), 32 * scale, 48 * scale, null)
        g.drawImage(transformArm(sourceSkin, 48, 48, scale), 48 * scale, 48 * scale, null)
        return newSkin
    }

    private fun old32ToNew64(sourceSkin: BufferedImage): BufferedImage {
        val scale = sourceSkin.width / 64
        val newSkin = BufferedImage(64 * scale, 64 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newSkin.graphics
        g.drawImage(sourceSkin, 0, 0, null)
        val newLeg: BufferedImage = mirrorLimb(sourceSkin, 0, 16, scale)
        g.drawImage(newLeg, 16 * scale, 48 * scale, null)
        val newArm: BufferedImage = mirrorLimb(sourceSkin, 40, 16, scale)
        g.drawImage(newArm, 32 * scale, 48 * scale, null)
        return newSkin
    }

    private fun mirrorLimb(sourceSkin: BufferedImage, x: Int, y: Int, scale: Int): BufferedImage {
        val newLimb = BufferedImage(16 * scale, 16 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newLimb.graphics
        var sub: BufferedImage = sourceSkin.getSubimage((x + 4) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(mirrorImage(sub), 4 * scale, 0, null)
        sub = sourceSkin.getSubimage((x + 8) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(mirrorImage(sub), 8 * scale, 0, null)
        sub = sourceSkin.getSubimage(x * scale, (y + 4) * scale, 12 * scale, 12 * scale)
        g.drawImage(mirrorImage(sub), 0, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 12) * scale, (y + 4) * scale, 4 * scale, 12 * scale)
        g.drawImage(mirrorImage(sub), 12 * scale, 4 * scale, null)
        return newLimb
    }

    private fun mirrorImage(image: BufferedImage): BufferedImage {
        val tx = AffineTransform.getScaleInstance(-1.0, 1.0)
        tx.translate(-image.getWidth(null).toDouble(), 0.0)
        val op = AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR)
        return op.filter(image, null)
    }


    private fun transformArm(sourceSkin: BufferedImage, x: Int, y: Int, scale: Int): BufferedImage {
        val newArm = BufferedImage(16 * scale, 16 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newArm.graphics
        var sub: BufferedImage = sourceSkin.getSubimage((x + 12) * scale, (y + 4) * scale, 2 * scale, 12 * scale)
        g.drawImage(sub, 14 * scale, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 5) * scale, (y + 4) * scale, 8 * scale, 12 * scale)
        g.drawImage(sub, 6 * scale, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 8) * scale, y * scale, 2 * scale, 4 * scale)
        g.drawImage(sub, 10 * scale, 0, null)
        sub = sourceSkin.getSubimage((x + 5) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(sub, 6 * scale, 0, null)
        return newArm
    }
}