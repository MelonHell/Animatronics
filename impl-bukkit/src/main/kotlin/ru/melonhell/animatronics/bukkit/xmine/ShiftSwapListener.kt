package ru.melonhell.animatronics.bukkit.xmine

import org.bukkit.Bukkit
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerSwapHandItemsEvent
import ru.melonhell.animatronics.core.config.someShit.MainConfigService
import ru.spliterash.springspigot.listener.SpigotListener

@SpigotListener
class ShiftSwapListener(
    private val mainConfigService: MainConfigService
) : Listener{
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    fun onF(event: PlayerSwapHandItemsEvent) {
        val player = event.player
        if (!player.isSneaking) return
        var shiftSwapCommand = mainConfigService.data.xmine.shiftSwapCommand ?: return
        shiftSwapCommand = shiftSwapCommand.replace("%player%", player.name)
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), shiftSwapCommand)
        event.isCancelled = true
    }

}