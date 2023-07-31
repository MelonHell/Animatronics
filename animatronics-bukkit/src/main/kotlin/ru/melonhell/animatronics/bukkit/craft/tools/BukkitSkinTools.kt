package ru.melonhell.animatronics.bukkit.craft.tools

import jakarta.inject.Singleton
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitPlayer.Companion.unwrap
import ru.melonhell.animatronics.bukkit.utils.SkinUtils.getSkinProperty
import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper
import ru.melonhell.skinlib.SkinProperty

@Singleton
class BukkitSkinTools : SkinTools {
    override fun getSkinProperty(player: PlayerWrapper): SkinProperty? {
        return player.unwrap().getSkinProperty()
    }
}