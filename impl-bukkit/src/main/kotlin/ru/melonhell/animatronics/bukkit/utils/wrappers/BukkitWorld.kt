package ru.melonhell.animatronics.bukkit.utils.wrappers

import org.bukkit.World
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

class BukkitWorld(override val handle: World) : WorldWrapper {
    companion object {
        fun World.wrap() = BukkitWorld(this)
        fun WorldWrapper.unwrap() = handle as World
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}