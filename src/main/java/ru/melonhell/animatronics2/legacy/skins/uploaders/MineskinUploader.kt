package ru.melonhell.animatronics2.legacy.skins.uploaders

import com.mojang.authlib.properties.Property
import org.apache.http.client.methods.HttpPost
import org.apache.http.entity.mime.MultipartEntityBuilder
import org.apache.http.impl.client.HttpClients
import org.apache.http.util.EntityUtils
import org.json.simple.JSONObject
import org.json.simple.parser.JSONParser
import org.springframework.stereotype.Component
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import javax.imageio.ImageIO

@Component
class MineskinUploader : ISkinUploader {
    override fun upload(img: BufferedImage?): Property? {
        for (i in 0..19) {
            try {
                val skinType = guessSkinType(img)
                val url = String.format(url_format, skinType)
                val httpClient = HttpClients.createDefault()
                val uploadFile = HttpPost(url)
                val os = ByteArrayOutputStream()
                ImageIO.write(img, "png", os)
                val builder = MultipartEntityBuilder.create()
                builder.addBinaryBody("file", os.toByteArray())
                uploadFile.entity = builder.build()
                val response = EntityUtils.toString(httpClient.execute(uploadFile).entity)
                val obj = JSONParser().parse(response) as JSONObject
                val data = obj["data"] as JSONObject
                val texture = data["texture"] as JSONObject
                val value = texture["value"] as String
                val signature = texture["signature"] as String
                return Property("textures", value, signature)
            } catch (ignored: Exception) {
            }
            try {
                Thread.sleep(5000)
            } catch (ignored: InterruptedException) {
            }
        }
        return null
    }

    private fun guessSkinType(img: BufferedImage?): String {
        return try {
            val image = img!!.getSubimage(54, 20, 2, 12)
            if (image == null) {
                "steve"
            } else {
                for (y in 0 until image.height) {
                    for (x in 0 until image.width) {
                        val clr = image.getRGB(x, y)
                        val alpha = clr and -16777216 shr 24
                        val red = clr and 16711680 shr 16
                        val green = clr and '\uff00'.code shr 8
                        val blue = clr and 255
                        if (alpha != 0 && (red != 255 && red != 0 || green != 255) && green != 0 || blue != 255 && blue != 0) {
                            return "steve"
                        }
                    }
                }
                "slim"
            }
        } catch (var10: Exception) {
            "steve"
        }
    }

    companion object {
        var url_format = "https://api.mineskin.org/generate/upload?name=&model=%s&visibility=0"
    }
}