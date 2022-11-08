package ru.melonhell.animatronics2.events

import org.bukkit.event.Event
import org.bukkit.event.HandlerList
import ru.melonhell.animatronics2.animation.AnimationPlayer

class AnimationPlayEvent(
    val animationPlayer: AnimationPlayer
) : Event() {
    override fun getHandlers(): HandlerList {
        return handlerList
    }

    companion object {
        val handlerList = HandlerList()
    }
}