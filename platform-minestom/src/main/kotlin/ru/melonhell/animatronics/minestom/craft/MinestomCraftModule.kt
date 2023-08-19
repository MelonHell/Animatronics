package ru.melonhell.animatronics.minestom.craft

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.minestom.craft.tools.MinestomDataFolder
import ru.melonhell.animatronics.minestom.craft.tools.MinestomItemStackFactory
import ru.melonhell.animatronics.minestom.craft.tools.MinestomLocationUtils

object MinestomCraftModule : AbstractModule() {
    override fun configure() {
        bind(DataFolderProvider::class.java).to(MinestomDataFolder::class.java)
        bind(ItemStackFactory::class.java).to(MinestomItemStackFactory::class.java)
        bind(LocationUtils::class.java).to(MinestomLocationUtils::class.java)
    }
}