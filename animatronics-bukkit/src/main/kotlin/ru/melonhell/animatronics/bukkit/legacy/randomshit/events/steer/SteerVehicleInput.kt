package ru.melonhell.animatronics.bukkit.legacy.randomshit.events.steer

data class SteerVehicleInput(
    val isForward: Boolean = false,
    val isBackward: Boolean = false,
    val isLeft: Boolean = false,
    val isRight: Boolean = false,
    val isJump: Boolean = false,
    val isSneak: Boolean = false
)