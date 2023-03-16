package ru.melonhell.animatronics.minestom.utils.wrappers

import net.minestom.server.entity.Player
import ru.melonhell.animatronics.core.craft.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.minestom.utils.stat.MinestomConvertUtils.entityLocation
import ru.melonhell.animatronics.minestom.utils.stat.MinestomConvertUtils.skinLib
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomWorld.Companion.wrap
import ru.melonhell.skinlib.SkinProperty

class MinestomPlayer(override val handle: Player) : MinestomCommandSender(handle), PlayerWrapper {
    override val name: String get() = handle.username
    override val skinProperty: SkinProperty? get() = handle.skin?.skinLib()
    override val world: WorldWrapper? get() = handle.instance?.wrap()
    override val location: EntityLocation get() = handle.position.entityLocation()

    companion object {
        fun Player.wrap() = MinestomPlayer(this)
        fun PlayerWrapper.unwrap() = handle as Player
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}