package ru.melonhell.animatronics.core.config

import jakarta.inject.Inject
import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.config.data.main.MainConfig
import ru.melonhell.animatronics.core.config.data.requests.RequestMessageConf
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.datalib.config.Config
import ru.melonhell.datalib.config.defaultSettings
import ru.melonhell.datalib.config.yamlConfigServiceOf
import java.io.File

@Singleton
class DataLib @Inject constructor(
    dataFolderProvider: DataFolderProvider,
) {
    private val mainConfig = Config(
        MainConfig::class,
        File(dataFolderProvider.dataFolder, "config.yml"),
        ::MainConfig
    )
    private val requestMessagesConfig = Config(
        RequestMessagesMap::class,
        File(dataFolderProvider.dataFolder, "request_messages.yml"),
        ::RequestMessagesMap
    )

    val configService = yamlConfigServiceOf(listOf(mainConfig, requestMessagesConfig)) {
        defaultSettings()
    }

    fun reload() = configService.reload()

    var main: MainConfig
        get() = configService[mainConfig]
        set(value) {
            configService[mainConfig] = value
        }

    var requestMessages: RequestMessagesMap
        get() = configService[requestMessagesConfig]
        set(value) {
            configService[requestMessagesConfig] = value
        }

    class RequestMessagesMap : HashMap<String, RequestMessageConf>()
}