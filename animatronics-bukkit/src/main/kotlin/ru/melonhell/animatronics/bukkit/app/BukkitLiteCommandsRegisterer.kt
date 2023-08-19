package ru.melonhell.animatronics.bukkit.app

import dev.rollczi.litecommands.LiteCommands
import dev.rollczi.litecommands.bukkit.adventure.paper.LitePaperAdventureFactory
import dev.rollczi.litecommands.bukkit.tools.BukkitPlayerArgument
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import panda.std.Result
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitCommandSender.Companion.wrap
import ru.melonhell.animatronics.core.commands.base.LiteModule
import ru.melonhell.animatronics.core.commands.base.LiteModule.Companion.module
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper

@Singleton
class BukkitLiteCommandsRegisterer @Inject constructor(
    modules: Set<LiteModule>,
) {
    private val liteCommands: LiteCommands<CommandSender>

    init {
        liteCommands = LitePaperAdventureFactory.builder(Bukkit.getServer(), "animatronics")
            .contextualBind(CommandSenderWrapper::class.java) { sender, _ ->
                Result.ok<CommandSenderWrapper, Any?>(sender.wrap())
            }
            .argument(Player::class.java, BukkitPlayerArgument(Bukkit.getServer(), "&cPlayer not found!"))
            .module(*modules.toTypedArray())
            .register()
    }
}