package ru.melonhell.animatronics2.legacy.skins

import org.springframework.stereotype.Component
import java.awt.Color
import java.awt.Image
import java.awt.geom.AffineTransform
import java.awt.image.AffineTransformOp
import java.awt.image.BufferedImage

@Component
class TextureGenerator {
    private fun transformArm(sourceSkin: BufferedImage, x: Int, y: Int, scale: Int): BufferedImage {
        val newArm = BufferedImage(16 * scale, 16 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newArm.graphics
        var sub: BufferedImage?
        sub = sourceSkin.getSubimage((x + 12) * scale, (y + 4) * scale, 2 * scale, 12 * scale)
        g.drawImage(sub, 14 * scale, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 5) * scale, (y + 4) * scale, 8 * scale, 12 * scale)
        g.drawImage(sub, 6 * scale, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 8) * scale, y * scale, 2 * scale, 4 * scale)
        g.drawImage(sub, 10 * scale, 0, null)
        sub = sourceSkin.getSubimage((x + 5) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(sub, 6 * scale, 0, null)
        return newArm
    }

    private fun mirrorImage(image: BufferedImage): BufferedImage {
        var image = image
        val tx = AffineTransform.getScaleInstance(-1.0, 1.0)
        tx.translate(-image.getWidth(null).toDouble(), 0.0)
        val op = AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR)
        image = op.filter(image, null)
        return image
    }

    fun mirrorLimb(sourceSkin: BufferedImage, x: Int, y: Int, scale: Int): BufferedImage {
        val newLimb = BufferedImage(16 * scale, 16 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newLimb.graphics
        var sub: BufferedImage
        sub = sourceSkin.getSubimage((x + 4) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(mirrorImage(sub), 4 * scale, 0, null)
        sub = sourceSkin.getSubimage((x + 8) * scale, y * scale, 4 * scale, 4 * scale)
        g.drawImage(mirrorImage(sub), 8 * scale, 0, null)
        sub = sourceSkin.getSubimage(x * scale, (y + 4) * scale, 12 * scale, 12 * scale)
        g.drawImage(mirrorImage(sub), 0, 4 * scale, null)
        sub = sourceSkin.getSubimage((x + 12) * scale, (y + 4) * scale, 4 * scale, 12 * scale)
        g.drawImage(mirrorImage(sub), 12 * scale, 4 * scale, null)
        return newLimb
    }

    fun alexToSteve(sourceSkin: BufferedImage) {
        val scale = sourceSkin.width / 64
        val c = Color(sourceSkin.getRGB(54 * scale, 20 * scale), true)
        if (c.alpha == 0) {
            val g = sourceSkin.graphics
            g.drawImage(transformArm(sourceSkin, 40, 16, scale), 40 * scale, 16 * scale, null)
            g.drawImage(transformArm(sourceSkin, 40, 32, scale), 40 * scale, 32 * scale, null)
            g.drawImage(transformArm(sourceSkin, 32, 48, scale), 32 * scale, 48 * scale, null)
            g.drawImage(transformArm(sourceSkin, 48, 48, scale), 48 * scale, 48 * scale, null)
        }
    }

    fun old32ToNew64(sourceSkin: BufferedImage): BufferedImage {
        val scale = sourceSkin.width / 64
        val newSkin = BufferedImage(64 * scale, 64 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newSkin.graphics
        g.drawImage(sourceSkin, 0, 0, null)
        val newLeg = mirrorLimb(sourceSkin, 0, 16, scale)
        g.drawImage(newLeg, 16 * scale, 48 * scale, null)
        val newArm = mirrorLimb(sourceSkin, 40, 16, scale)
        g.drawImage(newArm, 32 * scale, 48 * scale, null)
        return newSkin
    }

    fun getSubImage(sourceSkin: BufferedImage, x: Int, y: Int): BufferedImage {
        if (x == 0 && y == 0) return BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB)
        val resolution = sourceSkin.width
        val scale = resolution / 64
        return sourceSkin.getSubimage(x * scale, y * scale, 4 * scale, 4 * scale)
    }

    fun generateSkinPart(sourceSkin: BufferedImage, bodyPartTextureMap: BodyPartTextureMap): BufferedImage {

        // Различные фиксы
        var sourceSkin = sourceSkin
        if (sourceSkin.width == sourceSkin.height * 2) sourceSkin = old32ToNew64(sourceSkin)
        alexToSteve(sourceSkin)
        var scale = sourceSkin.width / 64
        if (scale == 1) {
            scale = 2
            val scaled = BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB)
            scaled.graphics.drawImage(sourceSkin.getScaledInstance(128, 128, Image.SCALE_DEFAULT), 0, 0, null)
            sourceSkin = scaled
        }
        val newSkin: BufferedImage
        newSkin = BufferedImage(32 * scale, 32 * scale, BufferedImage.TYPE_INT_ARGB)
        val g = newSkin.graphics
        val head_top = getSubImage(sourceSkin, bodyPartTextureMap.main!!.top.x, bodyPartTextureMap.main!!.top.y)
        val head_bottom =
            getSubImage(sourceSkin, bodyPartTextureMap.main!!.bottom.x, bodyPartTextureMap.main!!.bottom.y)
        val head_right = getSubImage(sourceSkin, bodyPartTextureMap.main!!.right.x, bodyPartTextureMap.main!!.right.y)
        val head_front = getSubImage(sourceSkin, bodyPartTextureMap.main!!.front.x, bodyPartTextureMap.main!!.front.y)
        val head_left = getSubImage(sourceSkin, bodyPartTextureMap.main!!.left.x, bodyPartTextureMap.main!!.left.y)
        val head_back = getSubImage(sourceSkin, bodyPartTextureMap.main!!.back.x, bodyPartTextureMap.main!!.back.y)
        val hat_top = getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.top.x, bodyPartTextureMap.overlay!!.top.y)
        val hat_bottom =
            getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.bottom.x, bodyPartTextureMap.overlay!!.bottom.y)
        val hat_right =
            getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.right.x, bodyPartTextureMap.overlay!!.right.y)
        val hat_front =
            getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.front.x, bodyPartTextureMap.overlay!!.front.y)
        val hat_left = getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.left.x, bodyPartTextureMap.overlay!!.left.y)
        val hat_back = getSubImage(sourceSkin, bodyPartTextureMap.overlay!!.back.x, bodyPartTextureMap.overlay!!.back.y)
        g.drawImage(head_top, 4 * scale, 0, null)
        g.drawImage(head_bottom, 8 * scale, 0, null)
        g.drawImage(head_right, 0, 4 * scale, null)
        g.drawImage(head_front, 4 * scale, 4 * scale, null)
        g.drawImage(head_left, 8 * scale, 4 * scale, null)
        g.drawImage(head_back, 12 * scale, 4 * scale, null)
        g.drawImage(hat_top, 20 * scale, 0, null)
        g.drawImage(hat_bottom, 24 * scale, 0, null)
        g.drawImage(hat_right, 16 * scale, 4 * scale, null)
        g.drawImage(hat_front, 20 * scale, 4 * scale, null)
        g.drawImage(hat_left, 24 * scale, 4 * scale, null)
        g.drawImage(hat_back, 28 * scale, 4 * scale, null)
        return newSkin
    }
}