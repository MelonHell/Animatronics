package ru.melonhell.animatronics.bukkit.craft

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.bukkit.craft.entity.NelItemDisplayFactory
import ru.melonhell.animatronics.bukkit.craft.tools.BukkitDataFolder
import ru.melonhell.animatronics.bukkit.craft.tools.BukkitLocationUtils
import ru.melonhell.animatronics.bukkit.craft.tools.BukkitSkinTools
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitItemStackFactory
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory

object BukkitCraftModule : AbstractModule() {
    override fun configure() {
        bind(ItemDisplayWrapperFactory::class.java).to(NelItemDisplayFactory::class.java)
        bind(DataFolderProvider::class.java).to(BukkitDataFolder::class.java)
        bind(LocationUtils::class.java).to(BukkitLocationUtils::class.java)
        bind(SkinTools::class.java).to(BukkitSkinTools::class.java)
        bind(ItemStackFactory::class.java).to(BukkitItemStackFactory::class.java)
    }
}