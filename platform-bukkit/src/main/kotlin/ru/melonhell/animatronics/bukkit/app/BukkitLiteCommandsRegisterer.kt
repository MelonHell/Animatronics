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
import ru.melonhell.animatronics.bukkit.utils.wrap
import ru.melonhell.animatronics.core.commands.base.LiteModule
import ru.melonhell.animatronics.core.commands.base.LiteModule.Companion.module
import ru.melonhell.survival.api.commands.SCommandSender

@Singleton
class BukkitLiteCommandsRegisterer @Inject constructor(
    modules: Set<LiteModule>,
) {
    private val liteCommands: LiteCommands<CommandSender>

    init {
        liteCommands = LitePaperAdventureFactory.builder(Bukkit.getServer(), "animatronics")
            .contextualBind(SCommandSender::class.java) { sender, _ ->
                Result.ok<SCommandSender, Any?>(sender.wrap())
            }
            .argument(Player::class.java, BukkitPlayerArgument(Bukkit.getServer(), "&cPlayer not found!"))
            .module(*modules.toTypedArray())
            .register()
    }
}