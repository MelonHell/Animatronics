package ru.melonhell.animatronics2.texture.skin.uploaders

import org.mineskin.MineskinClient
import org.mineskin.SkinOptions
import org.mineskin.Variant
import org.mineskin.Visibility
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.skin.SkinData
import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture

@Component
class MineSkinNewUploader : SkinUploader {
    private val mineskinClient = MineskinClient("Animatronics", "550e647b051076a326080433bc25aae39cd7993096bb88f9338c8837092625cc")

    override fun upload(img: BufferedImage): CompletableFuture<SkinData> {
        val upload = mineskinClient.generateUpload(img, SkinOptions.create("", Variant.AUTO, Visibility.PRIVATE))
        val result = CompletableFuture<SkinData>()
        upload.whenComplete { skin, ex ->
            if (skin != null) result.complete(SkinData(skin.data.texture.value, skin.data.texture.signature))
            else if (ex != null) result.completeExceptionally(ex)
        }
        return result
    }
}