package ru.melonhell.animatronics2.core.utils.wrappers

interface CommandSenderWrapper {
    val handle: Any
    fun sendMessage(message: String)
}