package ru.melonhell.animatronics.minestom.craft.wrappers

import net.minestom.server.instance.Instance
import ru.melonhell.animatronics.core.craft.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

class MinestomWorld(override val handle: Instance) : WorldWrapper {
    companion object {
        fun Instance.wrap() = MinestomWorld(this)
        fun WorldWrapper.unwrap() = handle as Instance
    }

    override fun hashCode() = hc()
    override fun equals(other: Any?) = eq(other)
}