package ru.melonhell.animatronics2.texture.cache

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.uploaders.SkinUploader
import ru.melonhell.animatronics2.texture.uv.UvConverter
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import java.net.URL
import java.util.concurrent.CompletableFuture
import javax.imageio.ImageIO

@Component
class SkinCacheImpl(
    private val uvConverter: UvConverter,
    private val skinUploader: SkinUploader
) {
    private val map: MutableMap<SkinCacheKey, String> = hashMapOf()

    fun getSkin(sourceSkinUrl: String, uvConverterData: UvConverterData): CompletableFuture<String> {
        return getSkin(SkinCacheKey(sourceSkinUrl, uvConverterData))
    }

    private fun getSkin(skinCacheKey: SkinCacheKey): CompletableFuture<String> {
        val completableFuture = CompletableFuture<String>()
        if (map.containsKey(skinCacheKey)) {
            completableFuture.complete(map[skinCacheKey])
        } else {
            val src = ImageIO.read(URL(skinCacheKey.sourceSkinUrl))
            val result = uvConverter.convert(src, skinCacheKey.uvConverterData)
            skinUploader.upload(result).whenComplete { skin, ex ->
                if (skin != null) {
                    map[skinCacheKey] = skin
                    completableFuture.complete(skin)
                }
                else if (ex != null) completableFuture.completeExceptionally(ex)
            }
        }
        return completableFuture
    }
}