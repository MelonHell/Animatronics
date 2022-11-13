package ru.melonhell.animatronics2.core.config.mainConfig

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.mainConfig.database.DatabaseConf
import ru.melonhell.animatronics2.core.config.mainConfig.database.TestConf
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

//    init {
//        configService.load(file, Data::class.java).also { this.data = it }
////        reload()
//    }

    private fun reload() {
        if (!file.exists()) save()
        else {
            data = configService.load(file, Data::class.java)
            save()
        }
    }

    private fun save() {
        configService.save(file, data)
    }

    var data = Data()

    class Data {
        var resourcePackMode = false
        var headSkullCustomModelData = 0
        var miniSkullCustomModelData = 0
        var database: DatabaseConf = TestConf()
    }
}