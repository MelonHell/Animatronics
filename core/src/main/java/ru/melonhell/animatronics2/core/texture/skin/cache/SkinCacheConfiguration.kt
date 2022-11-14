package ru.melonhell.animatronics2.core.texture.skin.cache

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSectionMySQL
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSectionSQLite
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSectionTest

@Configuration
open class SkinCacheConfiguration {
    @Bean
    open fun skinCache(mainConfig: MainConfig, coreApi: CoreApi): SkinCache {
        return when (val databaseConf = mainConfig.data.database) {
            is DatabaseSectionSQLite -> SkinCacheSQLite(databaseConf, coreApi)
            is DatabaseSectionMySQL -> SkinCacheMySQL(databaseConf)
            is DatabaseSectionTest -> SkinCacheTest()
            else -> throw RuntimeException("неизвестный тип базы данных")
        }
    }
}