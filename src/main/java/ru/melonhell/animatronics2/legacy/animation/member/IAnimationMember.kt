package ru.melonhell.animatronics2.legacy.animation.member

import org.bukkit.Location

interface IAnimationMember {
    fun canStart(): Boolean {
        return true
    }

    fun onStart(location: Location) {}
    fun onStop() {}
    val name: String
}