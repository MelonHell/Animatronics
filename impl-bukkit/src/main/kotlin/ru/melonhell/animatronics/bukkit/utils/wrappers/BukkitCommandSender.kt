package ru.melonhell.animatronics.bukkit.utils.wrappers

import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.CommandSenderWrapper

open class BukkitCommandSender(
    override val handle: CommandSender
) : CommandSenderWrapper {
    override fun sendMessage(message: String) = handle.sendMessage(message)

    companion object {
        fun CommandSender.wrap(): BukkitCommandSender {
            if (this is Player) return BukkitPlayer(this)
            return BukkitCommandSender(this)
        }
        fun CommandSenderWrapper.unwrap() = handle as CommandSender
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}