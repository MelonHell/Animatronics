package ru.melonhell.animatronics2.core.texture.skin.uploaders

import kotlinx.coroutines.delay
import kotlinx.coroutines.future.await
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.data.main.skinUploader.SkinUploaderSectionMineskin
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.texture.skin.SkinData
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.MineskinClient
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.SkinOptions
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.Variant
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.Visibility
import java.awt.image.BufferedImage
import java.util.concurrent.ConcurrentHashMap

@Component
class MineskinUploader(
    mainConfigService: MainConfigService,
    private val coreApi: CoreApi
) : SkinUploader {
    private val mineskinClients: List<MineskinClient>
    init {
        val skinUploaderConf = mainConfigService.data.skinUploader as SkinUploaderSectionMineskin
        val accounts = skinUploaderConf.accounts
        mineskinClients = if (accounts.isEmpty()) {
            listOf(MineskinClient())
        } else {
            accounts.stream().map {
                MineskinClient(apiKey = it.apiKey, proxyConf = it.proxy)
            }.toList()
        }
    }

    private val lockMap = ConcurrentHashMap<MineskinClient, Boolean>()

    private suspend fun getAndLock(): MineskinClient {
        while (true) {
            mineskinClients.shuffled().forEach {
                synchronized(lockMap) {
                    val locked = lockMap[it] ?: false
                    if (!locked) {
                        lockMap[it] = true
                        return it
                    }
                }
            }
            delay(1000)
        }
    }

    private fun unlock(mineskinClient: MineskinClient) {
        lockMap[mineskinClient] = false
    }

    private suspend fun upload(img: BufferedImage, mineskinClient: MineskinClient, attempts: Int = 1): SkinData {
        var throwable: Throwable? = null
        for (i in 1..attempts) {
            try {
                val skin = mineskinClient.generateUpload(img, SkinOptions("", Variant.AUTO, Visibility.PRIVATE)).await()
                return SkinData(skin.data.texture.value, skin.data.texture.signature)
            } catch (ex: Throwable) {
                coreApi.logger.warning("Ошибка при загрузке скина на попытке $i. Ошибка: ${ex.message}")
                throwable = ex
                delay(1000)
            }
        }
        throw throwable!!
    }

    override suspend fun upload(img: BufferedImage): SkinData {
        val mineskinClient = getAndLock()
        try {
            return upload(img, mineskinClient)
        } catch (ex: Throwable) {
            throw ex
        } finally {
            unlock(mineskinClient)
        }
    }
}