package ru.melonhell.animatronics.core.commands.base

import dev.rollczi.litecommands.LiteCommandsBuilder

interface LiteModule {
    fun register(builder: LiteCommandsBuilder<*>)

    companion object {
        fun <T> LiteCommandsBuilder<T>.module(vararg module: LiteModule): LiteCommandsBuilder<T> {
            module.forEach { it.register(this) }
            return this
        }
    }
}

