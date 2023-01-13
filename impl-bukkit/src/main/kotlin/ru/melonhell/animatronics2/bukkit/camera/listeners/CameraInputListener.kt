package ru.melonhell.animatronics2.bukkit.camera.listeners

import ru.melonhell.randomshitapi.events.steer.SteerVehicleInput

fun interface CameraInputListener {
    fun onInput(input: SteerVehicleInput)
}