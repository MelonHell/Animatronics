package ru.melonhell.animatronics2.core.config.someShit

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.data.requests.RequestMessageConf
import java.io.File

@Component
class RequestMessagesService(
    coreApi: CoreApi,
    configService: ConfigService
) {
    val requestMessageConfMap =
        configService.load(File(coreApi.dataFolder, "request_messages.yml"), RequestMessagesMap::class.java)

    class RequestMessagesMap : HashMap<String, RequestMessageConf>()
}