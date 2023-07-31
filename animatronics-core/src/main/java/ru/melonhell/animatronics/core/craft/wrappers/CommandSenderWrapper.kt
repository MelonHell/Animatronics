package ru.melonhell.animatronics.core.craft.wrappers

interface CommandSenderWrapper : BaseWrapper {
    fun sendMessage(message: String)
}