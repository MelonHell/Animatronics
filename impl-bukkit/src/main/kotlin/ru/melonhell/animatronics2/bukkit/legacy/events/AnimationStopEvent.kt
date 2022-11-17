package ru.melonhell.animatronics2.bukkit.legacy.events

import org.bukkit.event.Event
import org.bukkit.event.HandlerList
import ru.melonhell.animatronics2.bukkit.legacy.animation.AnimationPlayer

class AnimationStopEvent(
    val animationPlayer: AnimationPlayer
) : Event() {
    override fun getHandlers(): HandlerList {
        return handlerList
    }

    companion object {
        val handlerList = HandlerList()
    }
}