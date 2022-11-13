package ru.melonhell.animatronics2.core.texture.skin.cache

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.config.mainConfig.database.MySqlConf
import ru.melonhell.animatronics2.core.config.mainConfig.database.SQLiteConf
import ru.melonhell.animatronics2.core.config.mainConfig.database.TestConf

@Configuration
open class SkinCacheConfiguration {
    @Bean
    open fun skinCache(mainConfig: MainConfig, coreApi: CoreApi): SkinCache {
        return when (val databaseConf = mainConfig.data.database) {
            is SQLiteConf -> SkinCacheSQLite(databaseConf, coreApi)
            is MySqlConf -> SkinCacheMySQL(databaseConf)
            is TestConf -> SkinCacheTest()
            else -> throw RuntimeException("неизвестный тип базы данных")
        }
    }
}