package ru.melonhell.animatronics.minestom.utils.tools

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.utils.tools.DataFolderProvider
import java.io.File

@Component
class MinestomDataFolder : DataFolderProvider {
    override val dataFolder: File = File("animatronics2-conf")
}