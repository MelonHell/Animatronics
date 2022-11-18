package ru.melonhell.animatronics2.core.texture.skin.cache

import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSectionSQLite
import ru.melonhell.animatronics2.core.texture.skin.SkinData
import ru.spliterash.utils.database.base.definition.Database
import ru.spliterash.utils.database.jdbc.types.sqlite.simple.SimpleSQLiteDatabase
import java.io.File
import javax.annotation.PostConstruct
import javax.annotation.PreDestroy

class SkinCacheSQLite(
    sqLiteConf: DatabaseSectionSQLite,
    coreApi: CoreApi
) : SkinCache() {
    var database: Database = SimpleSQLiteDatabase(File(coreApi.dataFolder, sqLiteConf.file))

    @PostConstruct
    private fun init() {
        database.update("CREATE TABLE IF NOT EXISTS skins (hash BIGINT(19) PRIMARY KEY, texture VARCHAR(1024), signature VARCHAR(1024))")
    }

    @PreDestroy
    private fun destroy() = database.destroy()

    override suspend fun getSkinData(imageHash: Long): SkinData? {
        val result = database.query("SELECT * FROM skins WHERE hash=?", imageHash).first().orElse(null) ?: return null
        return SkinData(result.getString("texture"), result.getString("signature"))
    }

    override suspend fun putSkinData(imageHash: Long, skinData: SkinData?) {
        if (skinData != null)
            database.update(
                "INSERT OR IGNORE INTO skins (hash, texture, signature) VALUES (?,?,?)",
                imageHash,
                skinData.texture,
                skinData.signature
            )
    }
}