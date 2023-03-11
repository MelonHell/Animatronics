package ru.melonhell.animatronics2.minestom.utils.wrappers

import net.minestom.server.instance.Instance
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

class MinestomWorldWrapper(override val handle: Instance) : WorldWrapper {
    companion object {
        fun Instance.wrap() = MinestomWorldWrapper(this)

        fun WorldWrapper.unwrap() = handle as Instance
    }
}