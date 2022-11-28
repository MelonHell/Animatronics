package ru.melonhell.animatronics2.core.texture.skin.cache

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionMySQL
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionSQLite
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionTest

@Configuration
open class SkinCacheConfiguration {
    @Bean
    open fun skinCache(mainConfigService: MainConfigService, coreApi: CoreApi): SkinCache {
        return when (val databaseConf = mainConfigService.data.database) {
            is DatabaseSectionSQLite -> SkinCacheSQLite(databaseConf, coreApi)
            is DatabaseSectionMySQL -> SkinCacheMySQL(databaseConf)
            is DatabaseSectionTest -> SkinCacheTest()
            else -> throw RuntimeException("неизвестный тип базы данных")
        }
    }
}