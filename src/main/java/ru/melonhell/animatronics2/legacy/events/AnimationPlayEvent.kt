package ru.melonhell.animatronics2.legacy.events

import org.bukkit.event.Event
import org.bukkit.event.HandlerList
import ru.melonhell.animatronics2.legacy.animation.AnimationPlayer

class AnimationPlayEvent    //</editor-fold>
    ( //<editor-fold defaultstate="collapsed" desc="delombok">
    val animationPlayer: AnimationPlayer
) : Event() {
    override fun getHandlers(): HandlerList {
        return handlerList
    }

    companion object {
        val handlerList = HandlerList()
    }
}