package ru.melonhell.animatronics.core.config.data.main

import ru.melonhell.animatronics.core.config.data.main.skinUploader.SkinUploaderSection
import ru.melonhell.animatronics.core.config.data.main.skinUploader.SkinUploaderSectionMineskin
import ru.melonhell.datalib.sql.config.DatabaseSettings
import ru.melonhell.datalib.sql.config.DatabaseSettingsSQLite

@Suppress("PropertyName")
data class MainConfig(
    val database_: String = "Настройки базы данных\nТипы: MySQL, SQLite, Test",
    var database: DatabaseSettings? = DatabaseSettingsSQLite(),
    val skinUploader_: String = "Настройки загрузчика скинов\nТипы: Mineskin",
    var skinUploader: SkinUploaderSection = SkinUploaderSectionMineskin(),
//    val test_: String = "Тут всякая тестовая хуйня",
//    var test: TestSection = TestSection()
) {
//    data class TestSection()
}