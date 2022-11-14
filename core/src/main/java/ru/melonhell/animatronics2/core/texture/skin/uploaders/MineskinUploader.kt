package ru.melonhell.animatronics2.core.texture.skin.uploaders

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.texture.skin.SkinData
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.MineskinClient
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.SkinOptions
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.Variant
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.Visibility
import ru.melonhell.animatronics2.core.utils.FutureUtils.whenComplete
import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executors

@Component
class MineskinUploader(
    mainConfig: MainConfig
) : SkinUploader {
    private val mineskinClient =
        MineskinClient(
            Executors.newSingleThreadExecutor(),
            "Animatronics",
            mainConfig.data.mineskin.apiKey
        )

    override fun upload(img: BufferedImage): CompletableFuture<SkinData> {
        val result = CompletableFuture<SkinData>()
        val upload = mineskinClient.generateUpload(img, SkinOptions("", Variant.AUTO, Visibility.PRIVATE))
        upload.whenComplete(result) { SkinData(it.data.texture.value, it.data.texture.signature) }
        return result
    }
}