package ru.melonhell.animatronics2.texture.uploaders

import com.google.gson.JsonParser
import org.mineskin.MineskinClient
import org.mineskin.SkinOptions
import org.mineskin.Variant
import org.mineskin.Visibility
import org.springframework.stereotype.Component
import java.awt.image.BufferedImage
import java.nio.charset.StandardCharsets
import java.util.*
import java.util.concurrent.CompletableFuture

@Component
class MineSkinNewUploader : SkinUploader {
    private val mineskinClient = MineskinClient("Animatronics", "550e647b051076a326080433bc25aae39cd7993096bb88f9338c8837092625cc")

    override fun upload(img: BufferedImage): CompletableFuture<String> {
        val upload = mineskinClient.generateUpload(img, SkinOptions.create("", Variant.AUTO, Visibility.PRIVATE))
        val result = CompletableFuture<String>()
        upload.whenComplete { skin, ex ->
            if (skin != null) result.complete(textureToUrl(skin.data.texture.value))
            else if (ex != null) result.completeExceptionally(ex)
        }
        return result
    }

    private fun textureToUrl(texture: String): String {
        val decodedValue = Base64.getDecoder().decode(texture)
        val decoded = String(decodedValue, StandardCharsets.UTF_8)
        val rootObj = JsonParser().parse(decoded).asJsonObject
        return rootObj.getAsJsonObject("textures").getAsJsonObject("SKIN")["url"].asString
    }
}