package ru.melonhell.animatronics2.core.config.data.main

import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSection
import ru.melonhell.animatronics2.core.config.data.main.database.DatabaseSectionTest
import ru.melonhell.animatronics2.core.config.data.main.skinUploader.SkinUploaderSection
import ru.melonhell.animatronics2.core.config.data.main.skinUploader.SkinUploaderSectionMineskin

@Suppress("PropertyName")
data class MainConfig(
    val resourcePack_: String = "Крч настройки для ресурспачного режима",
    var resourcePack: ResourcePackSection = ResourcePackSection(),
    val database_: String = "Настройки базы данных\nТипы: MySQL, SQLite, Test",
    var database: DatabaseSection = DatabaseSectionTest(),
    val skinUploader_: String = "Настройки загрузчика скинов\nТипы: Mineskin",
    var skinUploader: SkinUploaderSection = SkinUploaderSectionMineskin(),
    val test_: String = "Тут всякая тестовая хуйня",
    var test: TestSection = TestSection()
) {
    data class TestSection(
        var standType: String = "Multi",
        var playerModel: String = "miniSkull",
        var siski: Boolean = false
    )
    data class ResourcePackSection(
        var enabled: Boolean = false,
        var customModelData: CustomModelDataSection = CustomModelDataSection()
    ) {
        data class CustomModelDataSection(
            var headSkull: Int? = null,
            var miniSkull: Int? = null,
            val smallHeadSkull: Int? = null,
            var smallMiniSkull: Int? = null
        )
    }
}