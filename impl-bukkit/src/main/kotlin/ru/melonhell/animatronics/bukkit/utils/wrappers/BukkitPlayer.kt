package ru.melonhell.animatronics.bukkit.utils.wrappers

import org.bukkit.entity.Player
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.bukkit.utils.stat.SkinUtils.getSkinProperty
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitWorld.Companion.wrap
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.skinlib.SkinProperty

class BukkitPlayer(override val handle: Player) : BukkitCommandSender(handle), PlayerWrapper {
    override val name: String get() = handle.name
    override val skinProperty: SkinProperty? get() = handle.getSkinProperty()
    override val world: WorldWrapper get() = handle.world.wrap()
    override val location: EntityLocation get() = handle.location.wrap()

    companion object {
        fun Player.wrap() = BukkitPlayer(this)
        fun PlayerWrapper.unwrap() = handle as Player
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}