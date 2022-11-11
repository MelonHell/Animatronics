package ru.melonhell.animatronics2.bukkit.events

import org.bukkit.event.Event
import org.bukkit.event.HandlerList

class AnimationStopEvent(
    val animationPlayer: ru.melonhell.animatronics2.bukkit.animation.AnimationPlayer
) : Event() {
    override fun getHandlers(): HandlerList {
        return handlerList
    }

    companion object {
        val handlerList = HandlerList()
    }
}