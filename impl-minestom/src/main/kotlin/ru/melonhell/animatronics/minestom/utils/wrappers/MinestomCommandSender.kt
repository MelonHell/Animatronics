package ru.melonhell.animatronics.minestom.utils.wrappers

import net.minestom.server.command.CommandSender
import net.minestom.server.entity.Player
import ru.melonhell.animatronics.core.craft.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper

open class MinestomCommandSender(override val handle: CommandSender) : CommandSenderWrapper {
    override fun sendMessage(message: String) = handle.sendMessage(message)

    companion object {
        fun CommandSender.wrap(): MinestomCommandSender {
            if (this is Player) return MinestomPlayer(this)
            return MinestomCommandSender(this)
        }
        fun CommandSenderWrapper.unwrap() = handle as CommandSender
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}