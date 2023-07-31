package ru.melonhell.animatronics.bukkit.craft.tools

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.utils.SkinUtils.getSkinProperty
import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitPlayer.Companion.unwrap
import ru.melonhell.uma.common.internal.core.wrappers.UmaPlayer

@Component
class BukkitSkinTools : SkinTools{
    override fun getSkinProperty(player: UmaPlayer): SkinProperty? {
        return player.unwrap().getSkinProperty()
    }
}