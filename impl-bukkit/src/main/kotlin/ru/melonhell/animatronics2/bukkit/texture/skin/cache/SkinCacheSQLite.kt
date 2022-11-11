package ru.melonhell.animatronics2.bukkit.texture.skin.cache

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.texture.skin.SkinData
import ru.spliterash.utils.database.base.definition.Database
import ru.spliterash.utils.database.jdbc.types.sqlite.simple.SimpleSQLiteDatabase
import java.io.File
import javax.annotation.PostConstruct
import javax.annotation.PreDestroy

@Component
class SkinCacheSQLite(
    javaPlugin: JavaPlugin
) : SkinCache() {
    var database: Database = SimpleSQLiteDatabase(File(javaPlugin.dataFolder, "database.sqlite"))

    @PostConstruct
    private fun init() {
        database.update("CREATE TABLE IF NOT EXISTS skins (hash BIGINT(19) PRIMARY KEY, texture VARCHAR(1024), signature VARCHAR(1024))")
    }

    @PreDestroy
    private fun destroy() = database.destroy()

    override fun getSkinData(imageHash: Long): SkinData? {
        val result = database.query("SELECT * FROM skins WHERE hash=?", imageHash).first().orElse(null) ?: return null
        return SkinData(result.getString("texture"), result.getString("signature"))
    }

    override fun putSkinData(imageHash: Long, skinData: SkinData?) {
        if (skinData != null)
            database.update(
                "INSERT OR IGNORE INTO skins (hash, texture, signature) VALUES (?,?,?)",
                imageHash,
                skinData.texture,
                skinData.signature
            )
    }
}