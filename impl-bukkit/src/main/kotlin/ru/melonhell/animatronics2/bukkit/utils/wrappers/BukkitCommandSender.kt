package ru.melonhell.animatronics2.bukkit.utils.wrappers

import org.bukkit.command.CommandSender
import ru.melonhell.animatronics2.core.utils.wrappers.CommandSenderWrapper

class BukkitCommandSender(
    override val handle: CommandSender
) : CommandSenderWrapper {
    override fun sendMessage(message: String) = handle.sendMessage(message)
}