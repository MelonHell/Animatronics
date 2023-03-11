package ru.melonhell.animatronics2.minestom.utils.tools

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.tools.CoreApi
import java.io.File
import java.util.logging.Logger

@Component
class MineStomApi : CoreApi {
    override val dataFolder: File = File("animatronics2-conf")
    override val logger: Logger = Logger.getLogger("Animatronics2")
}