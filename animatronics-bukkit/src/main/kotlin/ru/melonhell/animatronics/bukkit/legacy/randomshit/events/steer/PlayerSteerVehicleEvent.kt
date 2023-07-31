package ru.melonhell.animatronics.bukkit.legacy.randomshit.events.steer

import org.bukkit.entity.Player
import org.bukkit.event.HandlerList
import org.bukkit.event.player.PlayerEvent

class PlayerSteerVehicleEvent(
    player: Player,
    val input: SteerVehicleInput
) : PlayerEvent(player, true) {
    override fun getHandlers(): HandlerList {
        return handlerList
    }

    companion object {
        @JvmStatic
        val handlerList = HandlerList()
    }
}