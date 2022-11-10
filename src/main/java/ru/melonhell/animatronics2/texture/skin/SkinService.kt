package ru.melonhell.animatronics2.texture.skin

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.skin.cache.SkinCache
import ru.melonhell.animatronics2.texture.skin.skinImage.SkinImage
import ru.melonhell.animatronics2.texture.skin.uploaders.SkinUploader
import ru.melonhell.animatronics2.texture.uv.UvConverter
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.spliterash.springspigot.schedule.ScheduleService
import java.util.concurrent.CompletableFuture

@Component
class SkinService(
    private val skinCache: SkinCache,
    private val uvConverter: UvConverter,
    private val skinUploader: SkinUploader,
    private val scheduleService: ScheduleService
) {
    private val generating = ArrayList<Long>()
    private val fastCache = HashMap<FastCacheKey, SkinData>()
    private val skinCacheInProcess = hashMapOf<Long, CompletableFuture<SkinData>>();

    fun getSkin(skin: SkinImage, uvConverterData: UvConverterData): CompletableFuture<SkinData> {
        val result = CompletableFuture<SkinData>()

        Thread() {
            val source = skin.image
            val sourceHash = SkinCache.hash(source)

            val fastCacheKey = FastCacheKey(sourceHash, uvConverterData)
            var skinData = fastCache[fastCacheKey]
            if (skinData != null) return@supplyAsync skinData

            val converted = uvConverter.convert(source, uvConverterData)
            val convertedHash = SkinCache.hash(converted)

            val inProgress = skinCacheInProcess[convertedHash]
            if (inProgress != null) {
                inProgress
            }

            while (convertedHash in generating) {
                Thread.sleep(100)
            }
            skinData = skinCache[convertedHash]
            if (skinData != null) {
                fastCache[fastCacheKey] = skinData
                return@supplyAsync skinData
            }
            generating.add(convertedHash)
            try {
                skinData = skinUploader.upload(converted).get()
            } catch (ex: Throwable) {
                generating.remove(convertedHash)
                throw ex
            }
            generating.remove(convertedHash)
            skinCache[convertedHash] = skinData
            fastCache[fastCacheKey] = skinData
            return@supplyAsync skinData
        }
    }

    data class FastCacheKey(
        val hash: Long,
        val uvConverterData: UvConverterData
    )
}