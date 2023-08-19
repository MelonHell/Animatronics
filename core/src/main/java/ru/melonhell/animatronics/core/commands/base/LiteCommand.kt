package ru.melonhell.animatronics.core.commands.base

import dev.rollczi.litecommands.LiteCommandsBuilder

interface LiteCommand : LiteModule {
    override fun register(builder: LiteCommandsBuilder<*>) {
        builder.commandInstance(this)
    }
}
