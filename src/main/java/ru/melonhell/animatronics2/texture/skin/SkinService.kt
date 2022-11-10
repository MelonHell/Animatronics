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
    private val fastCache = hashMapOf<FastCacheKey, SkinData>()
    private val skinCacheInProcess = hashMapOf<Long, CompletableFuture<SkinData>>();

    fun getSkin(skin: SkinImage, uvConverterData: UvConverterData): CompletableFuture<SkinData> {
        val result = CompletableFuture<SkinData>()

        scheduleService.runAsyncTask {
            val source = skin.image
            val sourceHash = SkinCache.hash(source)

            val fastCacheKey = FastCacheKey(sourceHash, uvConverterData)
            var skinData = fastCache[fastCacheKey]
            if (skinData != null) {
                result.complete(skinData)
                return@runAsyncTask
            }

            val converted = uvConverter.convert(source, uvConverterData)
            val convertedHash = SkinCache.hash(converted)

            val inProgress = skinCacheInProcess[convertedHash]
            if (inProgress != null) {
                inProgress.whenComplete { r, ex ->
                    if (ex != null)
                        result.completeExceptionally(ex);
                    else
                        result.complete(r)
                }
                return@runAsyncTask;
            }

            skinData = skinCache[convertedHash]
            if (skinData != null) {
                fastCache[fastCacheKey] = skinData
                result.complete(skinData)

                return@runAsyncTask
            }
            try {
                skinCacheInProcess[convertedHash] = result
                skinData = skinUploader.upload(converted).get()

                skinCache[convertedHash] = skinData
                fastCache[fastCacheKey] = skinData

                result.complete(skinData)
            } catch (ex: Throwable) {
                result.completeExceptionally(ex)
            } finally {
                skinCacheInProcess.remove(convertedHash)
            }
        }
        return result
    }

    data class FastCacheKey(
        val hash: Long,
        val uvConverterData: UvConverterData
    )
}