package ru.melonhell.animatronics2.bukkit.texture.skin

import com.google.common.cache.Cache
import com.google.common.cache.CacheBuilder
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.texture.skin.cache.SkinCache
import ru.melonhell.animatronics2.bukkit.texture.skin.skinImage.ProfileSkin
import ru.melonhell.animatronics2.bukkit.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.bukkit.texture.skin.skinImage.SkinWithUrl
import ru.melonhell.animatronics2.bukkit.texture.skin.uploaders.SkinUploader
import ru.melonhell.animatronics2.bukkit.texture.uv.UvConverter
import ru.melonhell.animatronics2.bukkit.texture.uv.UvConverterData
import ru.melonhell.animatronics2.bukkit.utils.DebugUtils
import ru.melonhell.animatronics2.bukkit.utils.ImageUtils.resize
import ru.melonhell.animatronics2.bukkit.utils.ImageUtils.rgbHash
import java.util.*
import java.util.concurrent.CompletableFuture

@Component
class SkinService(
    private val skinCache: SkinCache,
    private val uvConverter: UvConverter,
    private val skinUploader: SkinUploader
) {
    private val generatingMap: MutableMap<Long, CompletableFuture<SkinData>> = Collections.synchronizedMap(HashMap())

    private val fastCache: Cache<FastCacheKey, SkinData> = CacheBuilder.newBuilder()
        .maximumSize(1000)
        .build()

    @JvmOverloads
    fun getSkinData(skin: Skin, uvConverterData: UvConverterData? = null): CompletableFuture<SkinData> {
        return CompletableFuture.supplyAsync { getSkinDataSync(skin, uvConverterData) }
    }

    @JvmOverloads
    fun getTexture(skin: Skin, uvConverterData: UvConverterData? = null): CompletableFuture<String> {
        return CompletableFuture.supplyAsync { getTextureSync(skin, uvConverterData) }
    }

    private fun getSkinDataSync(skin: Skin, uvConverterData: UvConverterData?): SkinData {
        if (uvConverterData == null && skin is ProfileSkin) return skin.skinData

        val fastCacheKey = FastCacheKey(skin, uvConverterData)

        // Вернуть, если есть в фастКэше
        fastCache.getIfPresent(fastCacheKey)?.let {
            DebugUtils.broadcast("fastCache")
            return it
        }

        var image = skin.image
        if (uvConverterData != null) image = uvConverter.convert(image, uvConverterData)
        if (image.width > 64 || image.height > 64) image = image.resize(64, null)

        val imageHash = image.rgbHash()

        // Вернуть, если есть в кэше
        skinCache[imageHash]?.let {
            DebugUtils.broadcast("skinCache")
            fastCache.put(fastCacheKey, it)
            return it
        }

        // Получение хуйни из мапы шоб без приколов
        val task: CompletableFuture<SkinData>
        val alreadyGenerating: Boolean
        synchronized(generatingMap) {
            when (val it = generatingMap[imageHash]) {
                null -> {
                    task = skinUploader.upload(image)
                    generatingMap[imageHash] = task
                    alreadyGenerating = false
                }

                else -> {
                    task = it
                    alreadyGenerating = true
                }
            }
        }

        // Если уже генерится, вернуть когда догенерится
        if (alreadyGenerating) {
            DebugUtils.broadcast("inGenerating")
            return task.get()
        }

        // Сгенерить и вернуть
        try {
            DebugUtils.broadcast("upload started")
            val skinData = task.get()
            synchronized(skinCache) {
                skinCache[imageHash] = skinData
            }
            fastCache.put(fastCacheKey, skinData)
            DebugUtils.broadcast("upload complete")
            return skinData
        } catch (ex: Throwable) {
            throw ex
        } finally {
            generatingMap.remove(imageHash)
        }
    }

    private fun getTextureSync(skin: Skin, uvConverterData: UvConverterData?): String {
        // если скин - уже ссылка на текстуру, нахуй ебаца если можно не ебаца
        if (uvConverterData == null) {
            if (skin is ProfileSkin) return skin.skinData.texture

            if (skin is SkinWithUrl && skin.isMinecraftUrl) {
                return SkinDataConverter.urlToTexture(skin.url)
            }
        }
        return getSkinDataSync(skin, uvConverterData).texture
    }

    data class FastCacheKey(
        val skin: Skin,
        val uvConverterData: UvConverterData?
    )
}