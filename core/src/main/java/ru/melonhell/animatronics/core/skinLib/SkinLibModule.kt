package ru.melonhell.animatronics.core.skinLib

import com.google.inject.AbstractModule
import com.google.inject.Provides
import jakarta.inject.Singleton
import org.jetbrains.exposed.sql.Database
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

object SkinLibModule : AbstractModule() {

    @Provides
    @Singleton
    fun skinCache(dataLib: DataLib, dataFolderProvider: DataFolderProvider): SkinCache {
        val databaseSettings = dataLib.main.database ?: return SkinCacheRuntime()
        return SkinCacheExposed(Database.connect(databaseSettings, dataFolderProvider.dataFolder))
    }

    @Provides
    @Singleton
    fun skinUploader(dataLib: DataLib): SkinUploader {
        val accounts = (dataLib.main.skinUploader as SkinUploaderSectionMineskin).accounts
        return MineskinUploader(accounts)
    }

    @Provides
    @Singleton
    fun skinService(skinCache: SkinCache, skinUploader: SkinUploader): SkinService {
        return SkinServiceImpl(skinCache, skinUploader)
    }
}