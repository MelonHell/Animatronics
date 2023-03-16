package ru.melonhell.animatronics.core.config.someShit

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.ConfigService
import ru.melonhell.animatronics.core.config.data.requests.RequestMessageConf
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import java.io.File

@Component
class RequestMessagesService(
    dataFolderProvider: DataFolderProvider,
    configService: ConfigService
) {
    val requestMessageConfMap =
        configService.load(File( "request_messages.yml"), RequestMessagesMap::class.java)

    class RequestMessagesMap : HashMap<String, RequestMessageConf>()
}