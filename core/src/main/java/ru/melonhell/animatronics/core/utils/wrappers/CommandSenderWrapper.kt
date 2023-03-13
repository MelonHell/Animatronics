package ru.melonhell.animatronics.core.utils.wrappers

interface CommandSenderWrapper : BaseWrapper {
    fun sendMessage(message: String)
}