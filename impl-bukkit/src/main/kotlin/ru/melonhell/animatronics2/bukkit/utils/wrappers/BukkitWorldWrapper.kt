package ru.melonhell.animatronics2.bukkit.utils.wrappers

import org.bukkit.World
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

class BukkitWorldWrapper(override val handle: World) : WorldWrapper {
    companion object {
        fun World.wrap(): BukkitWorldWrapper = BukkitWorldWrapper(this)
        fun WorldWrapper.unwrap(): World = handle as World
    }
}