package ru.melonhell.animatronics.minestom.app

import dev.rollczi.litecommands.LiteCommands
import dev.rollczi.litecommands.minestom.LiteMinestomFactory
import dev.rollczi.litecommands.minestom.tools.MinestomPlayerArgument
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.minestom.server.MinecraftServer
import net.minestom.server.command.CommandSender
import net.minestom.server.entity.Player
import panda.std.Result
import ru.melonhell.animatronics.core.commands.base.LiteModule
import ru.melonhell.animatronics.minestom.utils.wrap
import ru.melonhell.survival.api.commands.SCommandSender

@Singleton
class MinestomLiteCommandsRegisterer @Inject constructor(
    modules: Set<LiteModule>,
) {
    private val liteCommands: LiteCommands<CommandSender>

    init {
        val builder = LiteMinestomFactory.builder(MinecraftServer.getServer(), MinecraftServer.getCommandManager())
        builder.contextualBind(SCommandSender::class.java) { sender, _ ->
            Result.ok<SCommandSender, Any?>(sender.wrap())
        }

        builder.argument(
            Player::class.java,
            MinestomPlayerArgument(MinecraftServer.getConnectionManager(), "&cPlayer not found!")
        )

        modules.forEach {
            it.register(builder)
        }

        liteCommands = builder.register()
    }
}