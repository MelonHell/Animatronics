package ru.melonhell.animatronics2.bukkit.legacy.animation.member

import org.bukkit.Location

interface IAnimationMember {
    fun canStart() = true

    fun onStart(location: Location) = Unit
    fun onStop() = Unit
    val name: String
}