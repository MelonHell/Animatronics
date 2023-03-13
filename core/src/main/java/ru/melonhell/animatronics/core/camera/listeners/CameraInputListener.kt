package ru.melonhell.animatronics.core.camera.listeners

fun interface CameraInputListener {
    fun onInput(input: Input)

    data class Input(
        val isForward: Boolean = false,
        val isBackward: Boolean = false,
        val isLeft: Boolean = false,
        val isRight: Boolean = false,
        val isJump: Boolean = false,
        val isSneak: Boolean = false
    )
}