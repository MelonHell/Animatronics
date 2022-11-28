package ru.melonhell.animatronics2.core.config.someShit

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.data.main.MainConfig
import java.io.File
import javax.annotation.PostConstruct

@Component
class MainConfigService(
    private val configService: ConfigService
) {
    private val file = File("config.yml")

    @PostConstruct
    private fun init() {
        reload()
    }

    private fun reload() {
        if (configService.exists(file)) data = configService.load(file, MainConfig::class.java)
        save()
    }

    private fun save() {
        configService.save(file, data)
    }

    var data = MainConfig()
}