package ru.melonhell.animatronics.core.skinLib

import org.jetbrains.exposed.sql.Database
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics.core.config.DataLib
import ru.melonhell.animatronics.core.config.data.main.skinUploader.SkinUploaderSectionMineskin
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.datalib.sql.connect
import ru.melonhell.skinlib.SkinService
import ru.melonhell.skinlib.SkinServiceImpl
import ru.melonhell.skinlib.skinCache.SkinCache
import ru.melonhell.skinlib.skinCache.impl.SkinCacheExposed
import ru.melonhell.skinlib.skinCache.impl.SkinCacheRuntime
import ru.melonhell.skinlib.skinUploader.SkinUploader
import ru.melonhell.skinlib.skinUploader.impl.MineskinUploader

@Configuration
class SkinLibConfiguration {

    @Bean(destroyMethod = "close")
    fun skinCache(dataLib: DataLib, dataFolderProvider: DataFolderProvider): SkinCache {
        val databaseSettings = dataLib.main.database ?: return SkinCacheRuntime()
        return SkinCacheExposed(Database.connect(databaseSettings, dataFolderProvider.dataFolder))
    }

    @Bean
    fun skinUploader(dataLib: DataLib): SkinUploader {
        val accounts = (dataLib.main.skinUploader as SkinUploaderSectionMineskin).accounts
        return MineskinUploader(accounts)
    }

    @Bean
    fun skinService(skinCache: SkinCache, skinUploader: SkinUploader): SkinService {
        return SkinServiceImpl(skinCache, skinUploader)
    }
}