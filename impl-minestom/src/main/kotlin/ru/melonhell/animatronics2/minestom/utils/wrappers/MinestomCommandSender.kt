package ru.melonhell.animatronics2.minestom.utils.wrappers

import net.minestom.server.command.CommandSender
import ru.melonhell.animatronics2.core.utils.wrappers.CommandSenderWrapper

class MinestomCommandSender(override val handle: CommandSender) : CommandSenderWrapper {
    override fun sendMessage(message: String) = handle.sendMessage(message)
}