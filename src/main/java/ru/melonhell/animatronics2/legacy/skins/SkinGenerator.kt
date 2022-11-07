package ru.melonhell.animatronics2.legacy.skins

import org.bukkit.Bukkit
import org.bukkit.configuration.file.FileConfiguration
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.legacy.ConfigManager
import ru.melonhell.animatronics2.legacy.skins.uploaders.ISkinUploader
import java.awt.image.BufferedImage
import java.io.IOException
import java.net.URL
import javax.imageio.ImageIO

@Component
class SkinGenerator    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (
    private val skinUploader: ISkinUploader,
    private val configManager: ConfigManager,
    private val dataConverter: DataConverter,
    private val textureGenerator: TextureGenerator
) {
    fun generateSkinFromMinecraftUrl(url: String?, callback: Runnable) {
        val skinFileName = dataConverter.minecraftUrlToName(url)
        try {
            val sourceSkin = ImageIO.read(URL(url))
            generateSkin(skinFileName, sourceSkin, callback, true)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun generateSkinFromUrl(url: String?, name: String?, callback: Runnable) {
        try {
            val sourceSkin = ImageIO.read(URL(url))
            generateSkin(name, sourceSkin, callback, false)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    private fun generateSkin(
        skinFileName: String?,
        sourceSkin: BufferedImage,
        callback: Runnable,
        isMinecraftTexture: Boolean
    ) {
        if (generating.contains(skinFileName)) {
            Bukkit.getLogger().info("SKIN IS ALREADY GENERATING")
            return
        }
        Thread(Runnable {
            val folder = if (isMinecraftTexture) "skins-player" else "skins-custom"
            val fileConfiguration = configManager[folder, skinFileName]
            fileConfiguration!!["format"] = "1"
            if (sourceSkin.width != sourceSkin.height * 2 && sourceSkin.width != sourceSkin.height) {
                Bukkit.getLogger().info("INVALID SKIN SIZE")
                return@Runnable
            }
            if (isMinecraftTexture) {
                fileConfiguration["original"] = skinFileName
            }
            val timeStarted = System.currentTimeMillis()
            generating.add(skinFileName)
            Bukkit.getLogger().info("SKIN UPLOAD STARTED")
            for (bodyPart in arrayOf(
                BodyPart.BODY,
                BodyPart.LEFT_LEG,
                BodyPart.RIGHT_LEG,
                BodyPart.LEFT_ARM,
                BodyPart.RIGHT_ARM
            )) {
                generateBodyPart(sourceSkin, bodyPart, fileConfiguration)
            }
            configManager.save(folder, skinFileName, fileConfiguration)
            generating.remove(skinFileName)
            Bukkit.getLogger().info("SKIN UPLOADED IN " + (System.currentTimeMillis() - timeStarted) + " ms")
            callback.run()
        }).start()
    }

    private fun generateBodyPart(sourceSkin: BufferedImage, bodyPart: BodyPart, fileConfiguration: FileConfiguration?) {
        for (w in 0 until bodyPart.width) {
            for (h in 0 until bodyPart.height) {
                for (d in 0 until bodyPart.depth) {
                    val bodyPartTextureMap = BodyPartTextureMap(bodyPart, w, h, d)
                    val image = textureGenerator.generateSkinPart(sourceSkin, bodyPartTextureMap)
                    val path = bodyPart.camelName + "." + w + "." + h + "." + d
                    val partTextureName = dataConverter.minecraftUrlToName(
                        dataConverter.textureToUrl(
                            skinUploader.upload(image)!!.value
                        )
                    )
                    Bukkit.getLogger().info("Uploaded $path")
                    fileConfiguration!![path] = partTextureName
                }
            }
        }
    }

    companion object {
        var generating: MutableList<String?> = ArrayList()
    }
}