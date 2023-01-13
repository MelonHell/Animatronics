package ru.melonhell.animatronics2.bukkit.camera

import org.bukkit.Location

fun interface CameraFocus {
    fun getFocus(): Location
}