package ru.melonhell.animatronics.minestom.utils.wrappers

import net.minestom.server.instance.Instance
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

class MinestomWorld(override val handle: Instance) : WorldWrapper {
    companion object {
        fun Instance.wrap() = MinestomWorld(this)
        fun WorldWrapper.unwrap() = handle as Instance
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}