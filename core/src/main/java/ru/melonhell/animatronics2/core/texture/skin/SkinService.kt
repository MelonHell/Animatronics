package ru.melonhell.animatronics2.core.texture.skin

import com.google.common.cache.Cache
import com.google.common.cache.CacheBuilder
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.texture.skin.cache.SkinCache
import ru.melonhell.animatronics2.core.texture.skin.skinImage.ProfileSkin
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin
import ru.melonhell.animatronics2.core.texture.skin.skinImage.SkinWithUrl
import ru.melonhell.animatronics2.core.texture.skin.uploaders.SkinUploader
import ru.melonhell.animatronics2.core.texture.uv.UvConverter
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData
import ru.melonhell.animatronics2.core.utils.ImageUtils.resize
import ru.melonhell.animatronics2.core.utils.ImageUtils.rgbHash
import ru.melonhell.animatronics2.core.utils.SkinDataConverterUtils
import java.util.*

@Component
class SkinService(
    private val skinCache: SkinCache,
    private val uvConverter: UvConverter,
    private val skinUploader: SkinUploader
) {
    private val generatingMap: MutableMap<Long, Deferred<SkinData>> = Collections.synchronizedMap(HashMap())

    private val fastCache: Cache<FastCacheKey, SkinData> = CacheBuilder.newBuilder()
        .maximumSize(1000)
        .build()

    suspend fun getSkinData(skin: Skin, uvConverterData: UvConverterData? = null): SkinData = coroutineScope {
        if (uvConverterData == null && skin is ProfileSkin) return@coroutineScope skin.skinData

        val fastCacheKey = FastCacheKey(skin, uvConverterData)

        // Вернуть, если есть в фастКэше
        fastCache.getIfPresent(fastCacheKey)?.let {
            return@coroutineScope it
        }

        var image = skin.image
        if (uvConverterData != null) image = uvConverter.convert(image, uvConverterData)
        if (image.width > 64 || image.height > 64) image = image.resize(64, null)

        val imageHash = image.rgbHash()

        // Вернуть, если есть в кэше
        skinCache.getSkinData(imageHash)?.let {
            fastCache.put(fastCacheKey, it)
            return@coroutineScope it
        }

        // Получение хуйни из мапы шоб без приколов
        val task: Deferred<SkinData>
        val alreadyGenerating: Boolean
        synchronized(generatingMap) {
            when (val it = generatingMap[imageHash]) {
                null -> {
                    task = async(Dispatchers.IO) { skinUploader.upload(image) }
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
        if (alreadyGenerating) return@coroutineScope task.await()


        // Сгенерить и вернуть
        try {
            val skinData = task.await()
            skinCache.putSkinData(imageHash, skinData)
            fastCache.put(fastCacheKey, skinData)
            return@coroutineScope skinData
        } catch (ex: Throwable) {
            throw ex
        } finally {
            generatingMap.remove(imageHash)
        }
    }

    suspend fun getTexture(skin: Skin, uvConverterData: UvConverterData?): String {
        // если скин - уже ссылка на текстуру, нахуй ебаца если можно не ебаца?
        if (uvConverterData == null && skin is SkinWithUrl && skin.isMinecraftUrl)
            return SkinDataConverterUtils.urlToTexture(skin.url)
        return getSkinData(skin, uvConverterData).texture
    }

    data class FastCacheKey(
        val skin: Skin,
        val uvConverterData: UvConverterData?
    )
}