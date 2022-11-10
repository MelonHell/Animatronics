package ru.melonhell.animatronics2.texture.skin.uploaders

import org.mineskin.MineskinClient
import org.mineskin.SkinOptions
import org.mineskin.Variant
import org.mineskin.Visibility
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.skin.SkinData
import ru.melonhell.animatronics2.utils.FutureUtils.whenComplete
import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executors

@Component
class MineskinUploader : SkinUploader {
    private val mineskinClient = MineskinClient(
        Executors.newSingleThreadExecutor(),
        "Animatronics",
        "550e647b051076a326080433bc25aae39cd7993096bb88f9338c8837092625cc"
    )

    override fun upload(img: BufferedImage): CompletableFuture<SkinData> {
        val result = CompletableFuture<SkinData>()
        val upload = mineskinClient.generateUpload(img, SkinOptions.create("", Variant.AUTO, Visibility.PRIVATE))
        upload.whenComplete(result) { SkinData(it.data.texture.value, it.data.texture.signature) }
        return result
    }
}