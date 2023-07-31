package ru.melonhell.animatronics.minestom.craft.tools

import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import java.io.File

@Singleton
class MinestomDataFolder : DataFolderProvider {
    override val dataFolder: File = File("animatronics2-conf")
}