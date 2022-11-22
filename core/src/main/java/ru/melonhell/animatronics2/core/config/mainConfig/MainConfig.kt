package ru.melonhell.animatronics2.core.config.mainConfig

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSection
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseSectionTest
import ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.MineskinProxy
import java.io.File
import javax.annotation.PostConstruct

@Component
class MainConfig(
    coreApi: CoreApi,
    private val configService: ConfigService
) {
    private val file = File(coreApi.dataFolder, "config.yml")

    @PostConstruct
    private fun init() {
        reload()
    }

    private fun reload() {
        if (!file.exists()) configService.save(file, data)
        else {
            data = configService.load(file, Data::class.java)
        }
    }

    var data = Data()

    data class Data(
        var resourcePack: ResourcePackSection = ResourcePackSection(),
        var database: DatabaseSection = DatabaseSectionTest(),
        var mineskin: MineskinSection = MineskinSection(),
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
        data class MineskinSection(
            var accounts: List<MineskinAccount> = listOf(MineskinAccount())
        ) {
            data class MineskinAccount(
                var apiKey: String? = null,
                var proxy: MineskinProxy? = null
            )
        }
    }
}