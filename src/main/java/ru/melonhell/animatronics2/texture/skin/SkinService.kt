package ru.melonhell.animatronics2.texture.skin

import com.google.common.cache.Cache
import com.google.common.cache.CacheBuilder
import com.google.common.cache.CacheLoader
import com.google.common.cache.LoadingCache
import org.bukkit.Bukkit
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.skin.cache.SkinCache
import ru.melonhell.animatronics2.texture.skin.skinImage.SkinImage
import ru.melonhell.animatronics2.texture.skin.skinImage.UrlSkinImage
import ru.melonhell.animatronics2.texture.skin.uploaders.SkinUploader
import ru.melonhell.animatronics2.texture.uv.UvConverter
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.melonhell.animatronics2.utils.rgbHash
import ru.melonhell.animatronics2.utils.whenComplete
import java.awt.image.BufferedImage
import java.net.URL
import java.util.concurrent.*
import javax.imageio.ImageIO

@Component
class SkinService(
    private val skinCache: SkinCache,
    private val uvConverter: UvConverter,
    private val skinUploader: SkinUploader
) {
    private val executor: Executor = Executors.newSingleThreadExecutor()
    private val inGenerating = ConcurrentHashMap<Long, CompletableFuture<SkinData>>()

    private val fastCache: Cache<FastCacheKey, SkinData> = CacheBuilder.newBuilder()
        .maximumSize(1000)
        .build()

    fun getSkin(skin: SkinImage, uvConverterData: UvConverterData): CompletableFuture<SkinData> {
        val result = CompletableFuture<SkinData>()
        executor.execute {
            val fastCacheKey = FastCacheKey(skin.hashCode(), uvConverterData)

            // Вернуть, если есть в фастКэше
            fastCache.getIfPresent(fastCacheKey)?.let {
                Bukkit.broadcastMessage("fastCache")
                result.complete(it)
                return@execute
            }

            val converted = uvConverter.convert(skin.image, uvConverterData)
            val convertedHash = converted.rgbHash()

            // Вернуть, если есть в кэше
            skinCache[convertedHash]?.let {
                Bukkit.broadcastMessage("skinCache")
                fastCache.put(fastCacheKey, it)
                result.complete(it)
                return@execute
            }

            // Если уже генерится, вернуть когда догенерится
            inGenerating[convertedHash]?.let {
                Bukkit.broadcastMessage("inGenerating")
                it.whenComplete(result)
                return@execute
            }

            // Сгенерить и вернуть
            inGenerating[convertedHash] = result
            skinUploader.upload(converted).whenComplete { it, ex ->
                Bukkit.broadcastMessage("generated")
                inGenerating.remove(convertedHash)
                if (ex != null) result.completeExceptionally(ex)
                else {
                    skinCache[convertedHash] = it
                    fastCache.put(fastCacheKey, it)
                    result.complete(it)
                }
            }
        }
        return result
    }

    data class FastCacheKey(
        val hash: Int,
        val uvConverterData: UvConverterData
    )
}