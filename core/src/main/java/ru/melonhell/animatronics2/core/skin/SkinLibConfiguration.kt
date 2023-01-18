package ru.melonhell.animatronics2.core.skin

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionMySQL
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionSQLite
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionTest
import ru.melonhell.animatronics2.core.config.data.main.skinUploader.SkinUploaderSectionMineskin
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.SkinServiceImpl
import ru.melonhell.skinlib.skinCache.SkinCache
import ru.melonhell.skinlib.skinCache.impl.SkinCacheMySQL
import ru.melonhell.skinlib.skinCache.impl.SkinCacheRuntime
import ru.melonhell.skinlib.skinCache.impl.SkinCacheSQLite
import ru.melonhell.skinlib.skinUploader.SkinUploader
import ru.melonhell.skinlib.skinUploader.impl.MineskinUploader
import java.io.File

@Configuration
open class SkinLibConfiguration {

    @Bean(destroyMethod = "close")
    open fun skinCache(mainConfigService: MainConfigService, coreApi: CoreApi): SkinCache {
        return when (val databaseConf = mainConfigService.data.database) {
            is DatabaseSectionSQLite -> SkinCacheSQLite(
                File(coreApi.dataFolder, databaseConf.file)
            )

            is DatabaseSectionMySQL -> SkinCacheMySQL(
                databaseConf.host,
                databaseConf.port,
                databaseConf.user,
                databaseConf.password,
                databaseConf.database
            )

            is DatabaseSectionTest -> SkinCacheRuntime()

            else -> throw RuntimeException("неизвестный тип базы данных")
        }
    }

    @Bean
    open fun skinUploader(mainConfigService: MainConfigService): SkinUploader {
        val accounts = (mainConfigService.data.skinUploader as SkinUploaderSectionMineskin).accounts
        return MineskinUploader(accounts)
    }

    @Bean
    open fun skinService(skinCache: SkinCache, skinUploader: SkinUploader): SkinService {
        return SkinServiceImpl(skinCache, skinUploader)
    }
}