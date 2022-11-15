package ru.melonhell.animatronics2.bukkit.utils.data

import org.bukkit.World
import ru.melonhell.animatronics2.core.data.WorldWrapper

class BukkitWorldWrapper(override val handle: World) : WorldWrapper() {
    companion object {
        fun World.wrap(): BukkitWorldWrapper = BukkitWorldWrapper(this)
        fun WorldWrapper.unwrap(): World = (this as BukkitWorldWrapper).handle
    }
}