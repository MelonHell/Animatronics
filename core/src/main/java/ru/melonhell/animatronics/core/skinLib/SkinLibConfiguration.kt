package ru.melonhell.animatronics.core.skinLib

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics.core.config.data.main.database.DatabaseSectionMySQL
import ru.melonhell.animatronics.core.config.data.main.database.DatabaseSectionSQLite
import ru.melonhell.animatronics.core.config.data.main.database.DatabaseSectionTest
import ru.melonhell.animatronics.core.config.data.main.skinUploader.SkinUploaderSectionMineskin
import ru.melonhell.animatronics.core.config.someShit.MainConfigService
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.SkinServiceImpl
import ru.melonhell.skinlib.skinCache.SkinCache
import ru.melonhell.skinlib.skinCache.databasedata.DatabaseDataMySQL
import ru.melonhell.skinlib.skinCache.databasedata.DatabaseDataSQLite
import ru.melonhell.skinlib.skinCache.impl.SkinCacheExposed
import ru.melonhell.skinlib.skinCache.impl.SkinCacheRuntime
import ru.melonhell.skinlib.skinUploader.SkinUploader
import ru.melonhell.skinlib.skinUploader.impl.MineskinUploader
import java.io.File

@Configuration
class SkinLibConfiguration {

    @Bean(destroyMethod = "close")
    fun skinCache(mainConfigService: MainConfigService, dataFolderProvider: DataFolderProvider): SkinCache {
        return when (val databaseConf = mainConfigService.data.database) {
            is DatabaseSectionSQLite -> SkinCacheExposed(
                DatabaseDataSQLite(
                    File(dataFolderProvider.dataFolder, databaseConf.file)
                )
            )

            is DatabaseSectionMySQL -> SkinCacheExposed(
                DatabaseDataMySQL(
                    databaseConf.host,
                    databaseConf.port,
                    databaseConf.database,
                    databaseConf.user,
                    databaseConf.password
                )
            )

            is DatabaseSectionTest -> SkinCacheRuntime()

            else -> throw RuntimeException("неизвестный тип базы данных")
        }
    }

    @Bean
    fun skinUploader(mainConfigService: MainConfigService): SkinUploader {
        val accounts = (mainConfigService.data.skinUploader as SkinUploaderSectionMineskin).accounts
        return MineskinUploader(accounts)
    }

    @Bean
    fun skinService(skinCache: SkinCache, skinUploader: SkinUploader): SkinService {
        return SkinServiceImpl(skinCache, skinUploader)
    }
}